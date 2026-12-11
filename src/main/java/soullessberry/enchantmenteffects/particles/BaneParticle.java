package soullessberry.enchantmenteffects.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;

public class BaneParticle extends AbstractBillboardParticle {

    private final float baseScale;

    public <T extends ScalableParticleOptions> BaneParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            T params,
            SpriteSet sprites) {
        super(level, x, y, z, xa, ya, za, params, sprites);
        baseScale = params.getScale();
        this.lifetime = 7;
    }

    @Override
    public void tick() {
        super.tick();
        this.quadSize = (float) (baseScale * Math.log(age) / 4 + baseScale);
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<ScalableParticleOptions> {
        @Override
        public Particle createParticle(
                ScalableParticleOptions options,
                ClientLevel level,
                double x, double y, double z,
                double xAux, double yAux, double zAux
        ) {
            return new BaneParticle(level, x, y, z, xAux, yAux, zAux, options, this.sprites);
        }
    }
}
