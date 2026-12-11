package soullessberry.enchantmenteffects.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import soullessberry.enchantmenteffects.EffectHandler;

@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {

    @Inject(method = "handleDamageEvent", at = @At("RETURN"))
    private void enchantmenteffects$handleDamageEvent(ClientboundDamageEventPacket packet, CallbackInfo ci) {
        var client = Minecraft.getInstance();
        Entity target = client.level.getEntity(packet.entityId());
        if (target == null) return;

        DamageSource source = packet.getSource(client.level);
        if (source.is(DamageTypes.THORNS)) {
            EffectHandler.applyThornsEffect(target, source.getEntity());
        } else if (source.getEntity() instanceof LivingEntity attacker && source.getDirectEntity() == attacker
                && attacker != client.player && (source.is(DamageTypes.PLAYER_ATTACK)
                || source.is(DamageTypes.MOB_ATTACK) || source.is(DamageTypes.MOB_ATTACK_NO_AGGRO))) {
            EffectHandler.applyWeaponEffects(attacker.getMainHandItem(), target);
        }
    }
}
