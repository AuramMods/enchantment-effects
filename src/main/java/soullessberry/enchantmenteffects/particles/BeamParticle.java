package soullessberry.enchantmenteffects.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import org.joml.Quaternionf;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;

public class BeamParticle extends AbstractScalableParticle {
    public BeamParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            ScalableParticleOptions params,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xa, ya, za, params, sprites);
        this.lifetime = 7;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTick) {
        renderQuad(buffer, camera, new Quaternionf().rotationY((float) Math.toRadians(-camera.getYRot())), partialTick);
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<ScalableParticleOptions> {
        @Override
        public Particle createParticle(
                ScalableParticleOptions options,
                ClientLevel level,
                double x, double y, double z,
                double xAux, double yAux, double zAux
        ) {
            return new BeamParticle(level, x, y, z, xAux, yAux, zAux, options, this.sprites);
        }
    }
}
