package soullessberry.enchantmenteffects;

import com.mojang.serialization.Codec;
import java.util.function.Function;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import soullessberry.enchantmenteffects.particles.ScalableParticleOptions;
import soullessberry.enchantmenteffects.particles.TrackingParticleOptions;

@Mod(EnchantmentEffects.MOD_ID)
public class EnchantmentEffects {
    public static final String MOD_ID = "enchantment_effects";
    private static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MOD_ID);
    private static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, MOD_ID);

    public static final RegistryObject<SoundEvent> BANE_SOUND = registerSound("bane");
    public static final RegistryObject<SoundEvent> SLASH_SOUND = registerSound("slash");
    public static final RegistryObject<SoundEvent> SMITE_SOUND = registerSound("smite");

    public static final RegistryObject<ParticleType<ScalableParticleOptions>> BANE_PARTICLE = registerScalableParticle("bane");
    public static final RegistryObject<ParticleType<ScalableParticleOptions>> BEAM_PARTICLE = registerScalableParticle("beam");
    public static final RegistryObject<ParticleType<ScalableParticleOptions>> BEAM_IMPACT_PARTICLE = registerScalableParticle("beam_impact");
    public static final RegistryObject<ParticleType<ScalableParticleOptions>> SLASH_PARTICLE = registerScalableParticle("slash");
    public static final RegistryObject<ParticleType<ScalableParticleOptions>> THORNS_PARTICLE = registerScalableParticle("thorns");
    public static final RegistryObject<ParticleType<TrackingParticleOptions>> THORN_RING_PARTICLE = registerParticle("thorn_ring", TrackingParticleOptions.DESERIALIZER, TrackingParticleOptions::codec);

    public EnchantmentEffects() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        SOUNDS.register(bus);
        PARTICLES.register(bus);
    }

    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(MOD_ID, name)));
    }

    private static RegistryObject<ParticleType<ScalableParticleOptions>> registerScalableParticle(String name) {
        return registerParticle(name, ScalableParticleOptions.DESERIALIZER, ScalableParticleOptions::codec);
    }

    private static <T extends ParticleOptions> RegistryObject<ParticleType<T>> registerParticle(
            String name, ParticleOptions.Deserializer<T> deserializer, Function<ParticleType<T>, Codec<T>> codec) {
        return PARTICLES.register(name, () -> new ParticleType<T>(true, deserializer) {
            @Override
            public Codec<T> codec() {
                return codec.apply(this);
            }
        });
    }
}
