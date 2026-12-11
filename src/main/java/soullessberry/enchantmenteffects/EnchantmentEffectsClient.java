package soullessberry.enchantmenteffects;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import soullessberry.enchantmenteffects.particles.*;

@Mod.EventBusSubscriber(modid = EnchantmentEffects.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class EnchantmentEffectsClient {
    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(EnchantmentEffects.BANE_PARTICLE.get(), BaneParticle.Provider::new);
        event.registerSpriteSet(EnchantmentEffects.BEAM_PARTICLE.get(), BeamParticle.Provider::new);
        event.registerSpriteSet(EnchantmentEffects.BEAM_IMPACT_PARTICLE.get(), BeamImpactParticle.Provider::new);
        event.registerSpriteSet(EnchantmentEffects.SLASH_PARTICLE.get(), SlashParticle.Provider::new);
        event.registerSpriteSet(EnchantmentEffects.THORNS_PARTICLE.get(), ThornsParticle.Provider::new);
        event.registerSpriteSet(EnchantmentEffects.THORN_RING_PARTICLE.get(), ThornRingParticle.Provider::new);
    }
}
