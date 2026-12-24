package fi.dy.masa.tweakeroo.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import fi.dy.masa.tweakeroo.config.Configs;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.BlockPos;

@Mixin(RenderGlobal.class)
public abstract class MixinRenderGlobal
{
    @Inject(method = "notifyLightSet", at = @At("HEAD"), cancellable = true)
    public void notifyLightSet(BlockPos pos, CallbackInfo ci)
    {
        if (Configs.Disable.DISABLE_LIGHT_UPDATES.getBooleanValue())
        {
            ci.cancel();
        }
    }
}

