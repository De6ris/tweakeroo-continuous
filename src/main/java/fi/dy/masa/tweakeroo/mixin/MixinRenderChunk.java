package fi.dy.masa.tweakeroo.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.renderer.chunk.RenderChunk;
import fi.dy.masa.tweakeroo.config.FeatureToggle;

@Mixin(RenderChunk.class)
public abstract class MixinRenderChunk
{
    @Inject(method = "needsImmediateUpdate", at = @At("HEAD"), cancellable = true)
    private void tweakerooImmediateUpdate(CallbackInfoReturnable<Boolean> cir)
    {
        if (FeatureToggle.TWEAK_CHUNK_RENDER_MAIN_THREAD.getBooleanValue())
        {
            cir.setReturnValue(true);
        }
    }
}
