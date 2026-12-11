package soullessberry.enchantmenteffects.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;

public class ThornsParticle extends AbstractBillboardParticle {

    public <T extends ScalableParticleOptions> ThornsParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            T params,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xa, ya, za, params, sprites);
        this.lifetime = 7;
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<ScalableParticleOptions> {
        @Override
        public Particle createParticle(
                ScalableParticleOptions options,
                ClientLevel level,
                double x, double y, double z,
                double xAux, double yAux, double zAux
        ) {
            return new ThornsParticle(level, x, y, z, xAux, yAux, zAux, options, this.sprites);
        }
    }
}
