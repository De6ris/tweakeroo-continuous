package fi.dy.masa.tweakeroo.mixin;

import java.text.DateFormat;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.client.gui.GuiListWorldSelectionEntry;

import fi.dy.masa.tweakeroo.config.Configs;
import fi.dy.masa.tweakeroo.config.FeatureToggle;


@Mixin(GuiListWorldSelectionEntry.class)
public abstract class MixinGuiListWorldSelectionEntry
{
    @Shadow @Final private static DateFormat DATE_FORMAT;

    @Redirect(method = "drawEntry", at = @At(value = "FIELD",
              target = "Lnet/minecraft/client/gui/GuiListWorldSelectionEntry;DATE_FORMAT:Ljava/text/DateFormat;"))
    private DateFormat overrideModificationDateFormat()
    {
        if (FeatureToggle.TWEAK_WORLD_LIST_DATE_FORMAT.getBooleanValue())
        {
            try
            {
                return new java.text.SimpleDateFormat(Configs.Generic.WORLD_LIST_DATE_FORMAT.getStringValue());
            }
            catch (IllegalArgumentException ignored)
            {
                return DATE_FORMAT;
            }
        }

        return DATE_FORMAT;
    }
}
