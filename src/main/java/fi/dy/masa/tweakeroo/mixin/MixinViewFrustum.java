package fi.dy.masa.tweakeroo.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ViewFrustum;
import fi.dy.masa.tweakeroo.util.CameraEntity;

// Keep vanilla render chunks centered on the player. Celeritas replaces setupTerrain
// and owns its chunk positions, so it never needs a redirect into its renderer.
@Mixin(ViewFrustum.class)
public abstract class MixinViewFrustum
{
    @ModifyVariable(method = "updateChunkPositions", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private double tweakerooChunkCenterX(double x)
    {
        Minecraft mc = Minecraft.getMinecraft();
        return mc.player != null && mc.getRenderViewEntity() instanceof CameraEntity ? mc.player.posX : x;
    }

    @ModifyVariable(method = "updateChunkPositions", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private double tweakerooChunkCenterZ(double z)
    {
        Minecraft mc = Minecraft.getMinecraft();
        return mc.player != null && mc.getRenderViewEntity() instanceof CameraEntity ? mc.player.posZ : z;
    }
}
