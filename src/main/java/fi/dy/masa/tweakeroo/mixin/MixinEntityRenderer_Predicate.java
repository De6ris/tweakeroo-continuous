package fi.dy.masa.tweakeroo.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import fi.dy.masa.tweakeroo.config.Configs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

@Mixin(targets = "net/minecraft/client/renderer/EntityRenderer$1")
public abstract class MixinEntityRenderer_Predicate
{
    @Inject(method = "apply(Lnet/minecraft/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void ignoreDeadEntities(Entity entity, CallbackInfoReturnable<Boolean> cir)
    {
        if (entity instanceof net.minecraft.entity.EntityHanging &&
            fi.dy.masa.tweakeroo.config.FeatureToggle.TWEAK_HANGABLE_ENTITY_BYPASS.getBooleanValue() &&
            net.minecraft.client.Minecraft.getMinecraft().player.isSneaking() == Configs.Generic.HANGABLE_ENTITY_BYPASS_INVERSE.getBooleanValue())
        {
            cir.setReturnValue(false);
        }
        else if (Configs.Disable.DISABLE_DEAD_MOB_TARGETING.getBooleanValue() &&
            entity instanceof EntityLivingBase &&
            ((EntityLivingBase) entity).getHealth() <= 0f)
        {
            cir.setReturnValue(false);
        }
    }
}
