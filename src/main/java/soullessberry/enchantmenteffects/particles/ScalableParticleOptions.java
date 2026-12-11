package soullessberry.enchantmenteffects.particles;

import com.mojang.serialization.Codec;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import soullessberry.enchantmenteffects.api.ScaleProvider;

public class ScalableParticleOptions implements ParticleOptions, ScaleProvider {
    private final ParticleType<ScalableParticleOptions> type;
    private final float scale;

    public static Codec<ScalableParticleOptions> codec(final ParticleType<ScalableParticleOptions> type) {
        return Codec.FLOAT.xmap(scale -> new ScalableParticleOptions(type, scale), o -> o.scale).fieldOf("scale").codec();
    }

    public static final Deserializer<ScalableParticleOptions> DESERIALIZER = new Deserializer<>() {
        @Override
        public ScalableParticleOptions fromCommand(ParticleType<ScalableParticleOptions> type, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            float scale = reader.readFloat();
            return new ScalableParticleOptions(type, scale);
        }

        @Override
        public ScalableParticleOptions fromNetwork(ParticleType<ScalableParticleOptions> type, FriendlyByteBuf buffer) {
            return new ScalableParticleOptions(type, buffer.readFloat());
        }
    };

    @Override
    public void writeToNetwork(FriendlyByteBuf buffer) {
        buffer.writeFloat(scale);
    }

    @Override
    public String writeToString() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(type) + " " + scale;
    }

    public ScalableParticleOptions(final ParticleType<ScalableParticleOptions> type, final float scale) {
        this.type = type;
        this.scale = scale;
    }

    @Override
    public ParticleType<ScalableParticleOptions> getType() {
        return this.type;
    }

    @Override
    public float getScale() {
        return this.scale;
    }
}
