package soullessberry.enchantmenteffects.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.util.RandomSource;

public class SlashParticle extends AbstractScalableParticle {
    private static final RandomSource random = RandomSource.create();
    private static final float HUNDRED_EIGHTY_DEGREES = (float) Math.toRadians(180f);


    public <T extends ScalableParticleOptions> SlashParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            T params,
            SpriteSet sprites) {
        super(level, x, y, z, xa, ya, za, params, sprites);
        this.lifetime = 5;
        this.oRoll = this.roll = random.nextFloat() * HUNDRED_EIGHTY_DEGREES;
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<ScalableParticleOptions> {
        @Override
        public Particle createParticle(
                ScalableParticleOptions options,
                ClientLevel level,
                double x, double y, double z,
                double xAux, double yAux, double zAux
        ) {
            return new SlashParticle(level, x, y, z, xAux, yAux, zAux, options, this.sprites);
        }
    }
}
