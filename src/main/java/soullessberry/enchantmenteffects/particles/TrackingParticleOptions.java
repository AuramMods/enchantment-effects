package soullessberry.enchantmenteffects.particles;

import com.mojang.serialization.Codec;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import soullessberry.enchantmenteffects.api.EntityIdProvider;
import soullessberry.enchantmenteffects.api.ScaleProvider;

public class TrackingParticleOptions implements ParticleOptions, ScaleProvider, EntityIdProvider {
    private final ParticleType<TrackingParticleOptions> type;
    private final float scale;
    private final int entityId;

    public static Codec<TrackingParticleOptions> codec(final ParticleType<TrackingParticleOptions> type) {
        return RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.FLOAT.fieldOf("scale").forGetter(TrackingParticleOptions::getScale),
                        Codec.INT.fieldOf("entityId").forGetter(TrackingParticleOptions::getEntityId)
                ).apply(instance, (scale, entityId) -> new TrackingParticleOptions(type, scale, entityId))
        );
    }

    public static final Deserializer<TrackingParticleOptions> DESERIALIZER = new Deserializer<>() {
        @Override
        public TrackingParticleOptions fromCommand(ParticleType<TrackingParticleOptions> type, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            float scale = reader.readFloat();
            reader.expect(' ');
            return new TrackingParticleOptions(type, scale, reader.readInt());
        }

        @Override
        public TrackingParticleOptions fromNetwork(ParticleType<TrackingParticleOptions> type, FriendlyByteBuf buffer) {
            return new TrackingParticleOptions(type, buffer.readFloat(), buffer.readInt());
        }
    };

    @Override
    public void writeToNetwork(FriendlyByteBuf buffer) {
        buffer.writeFloat(scale);
        buffer.writeInt(entityId);
    }

    @Override
    public String writeToString() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(type) + " " + scale + " " + entityId;
    }

    public TrackingParticleOptions(ParticleType<TrackingParticleOptions> type, float scale, int entityId) {
        this.type = type;
        this.scale = scale;
        this.entityId = entityId;
    }

    @Override
    public int getEntityId() {
        return entityId;
    }

    @Override
    public float getScale() {
        return scale;
    }

    @Override
    public ParticleType<?> getType() {
        return type;
    }
}
