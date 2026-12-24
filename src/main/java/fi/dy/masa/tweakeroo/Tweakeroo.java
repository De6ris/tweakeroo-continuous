package fi.dy.masa.tweakeroo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import fi.dy.masa.malilib.event.InitializationHandler;
import fi.dy.masa.tweakeroo.tweaks.PlacementTweaks;

@Mod(modid = Reference.MOD_ID, name = Reference.MOD_NAME, version = Reference.MOD_VERSION,
    guiFactory = "fi.dy.masa.tweakeroo.config.gui.TweakerooGuiFactory",
    clientSideOnly = true, acceptedMinecraftVersions = "1.12.2", dependencies = "required-after:malilib;")
public class Tweakeroo
{
    @Mod.Instance(Reference.MOD_ID)
    public static Tweakeroo instance;

    public static final Logger logger = LogManager.getLogger(Reference.MOD_ID);

    public static int renderCountItems;
    public static int renderCountXPOrbs;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        InitializationHandler.getInstance().registerInitializationHandler(new InitHandler());
    }

    @Mod.EventHandler
    public void onFingerPrintViolation(FMLFingerprintViolationEvent event)
    {
        logger.warn("Unexpected fingerprint for {}", event.getSource());
    }

    public static void onGameLoop(Minecraft mc)
    {
        PlacementTweaks.onTick(mc);

        // Reset the counters after rendering each frame
        renderCountItems = 0;
        renderCountXPOrbs = 0;
    }
}

