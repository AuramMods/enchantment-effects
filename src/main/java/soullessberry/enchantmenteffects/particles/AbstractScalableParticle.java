package soullessberry.enchantmenteffects.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;
import soullessberry.enchantmenteffects.api.ScaleProvider;

public class AbstractScalableParticle extends SimpleAnimatedParticle {
    public <T extends ScaleProvider> AbstractScalableParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            T params,
            SpriteSet sprites
    ) {
        super(level, x, y, z, sprites, 0);
        this.setSpriteFromAge(sprites);
        this.setParticleSpeed(xa, ya, za);
        this.quadSize = params.getScale();
    }

    protected void renderQuad(VertexConsumer buffer, Camera camera, Quaternionf rotation, float partialTick) {
        var pos = camera.getPosition();
        renderQuad(buffer, rotation, (float) (Mth.lerp(partialTick, xo, x) - pos.x),
                (float) (Mth.lerp(partialTick, yo, y) - pos.y),
                (float) (Mth.lerp(partialTick, zo, z) - pos.z), partialTick);
    }

    protected void renderQuad(VertexConsumer buffer, Quaternionf rotation, float x, float y, float z, float partialTick) {
        float size = getQuadSize(partialTick);
        int light = getLightColor(partialTick);
        for (int i = 0; i < 4; i++) {
            boolean left = i < 2;
            boolean top = i == 1 || i == 2;
            Vector3f corner = new Vector3f(left ? -size : size, top ? size : -size, 0).rotate(rotation);
            buffer.vertex(x + corner.x, y + corner.y, z + corner.z)
                    .uv(left ? getU1() : getU0(), top ? getV0() : getV1())
                    .color(rCol, gCol, bCol, alpha).uv2(light).endVertex();
        }
    }
}
