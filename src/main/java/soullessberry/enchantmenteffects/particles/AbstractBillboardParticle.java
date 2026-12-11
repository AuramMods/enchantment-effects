package soullessberry.enchantmenteffects.particles;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SpriteSet;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import soullessberry.enchantmenteffects.api.ScaleProvider;

public class AbstractBillboardParticle extends AbstractScalableParticle {

    protected float dist;

    public <T extends ScaleProvider> AbstractBillboardParticle(
            ClientLevel level,
            double x, double y, double z,
            double xa, double ya, double za,
            T params,
            SpriteSet sprites) {
        super(level, x, y, z, xa, ya, za, params, sprites);
        this.dist = .5f;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTick) {
        Vec3 center = new Vec3(Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z));
        Vec3 relative = center.subtract(camera.getPosition());
        Vec3 offset = relative.subtract(relative.normalize().scale(dist));
        renderQuad(buffer, camera.rotation(), (float) offset.x, (float) offset.y, (float) offset.z, partialTick);
    }
}
