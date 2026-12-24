package fi.dy.masa.tweakeroo.config;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.ConfigType;
import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.IConfigHandler;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.config.options.ConfigColor;
import fi.dy.masa.malilib.config.options.ConfigDouble;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import fi.dy.masa.malilib.config.options.ConfigOptionList;
import fi.dy.masa.malilib.config.options.ConfigString;
import fi.dy.masa.malilib.config.options.ConfigStringList;
import fi.dy.masa.malilib.config.options.IConfigBase;
import fi.dy.masa.malilib.config.values.ActiveMode;
import fi.dy.masa.malilib.config.values.HudAlignment;
import fi.dy.masa.malilib.util.restrictions.UsageRestriction.ListType;
import fi.dy.masa.tweakeroo.Reference;
import fi.dy.masa.tweakeroo.tweaks.MiscTweaks;
import fi.dy.masa.tweakeroo.tweaks.PlacementTweaks;
import fi.dy.masa.tweakeroo.util.InventoryUtils;
import fi.dy.masa.tweakeroo.util.PlacementRestrictionMode;
import fi.dy.masa.tweakeroo.util.SnapAimMode;

public class Configs implements IConfigHandler
{
    public static class Generic
    {
        public static final ConfigInteger       AFTER_CLICKER_CLICK_COUNT           = new Localized.IntegerOption("afterClickerClickCount",  1, 1, 32);
        public static final ConfigDouble        BLOCK_REACH_DISTANCE                = new Localized.DoubleOption("blockReachDistance", 4.5, 0, 8);
        public static final ConfigInteger       BREAKING_GRID_SIZE                  = new Localized.IntegerOption("breakingGridSize", 3, 1, 1000);
        public static final ConfigOptionList    BREAKING_RESTRICTION_MODE           = new Localized.OptionListOption("breakingRestrictionMode", PlacementRestrictionMode.LINE);
        public static final ConfigColor         CHAT_BACKGROUND_COLOR               = new Localized.ColorOption("chatBackgroundColor", "#80000000");
        public static final ConfigString        CHAT_TIME_FORMAT                    = new Localized.StringOption("chatTimeFormat", "[HH:mm:ss]");
        public static final ConfigBoolean       CLIENT_PLACEMENT_ROTATION           = new Localized.BooleanOption("clientPlacementRotation", true);
        public static final ConfigDouble        CLOUD_HEIGHT_OVERRIDE               = new Localized.DoubleOption("cloudHeightOverride", 128, -1024, 1024);
        public static final ConfigOptionList    ELYTRA_CAMERA_INDICATOR             = new Localized.OptionListOption("elytraCameraIndicator", ActiveMode.WITH_KEY);
        public static final ConfigInteger       FAST_BLOCK_PLACEMENT_COUNT          = new Localized.IntegerOption("fastBlockPlacementCount", 2, 1, 16);
        public static final ConfigInteger       FAST_LEFT_CLICK_COUNT               = new Localized.IntegerOption("fastLeftClickCount",  10, 1, 64);
        public static final ConfigInteger       FAST_RIGHT_CLICK_COUNT              = new Localized.IntegerOption("fastRightClickCount", 10, 1, 64);
        public static final ConfigInteger       FILL_CLONE_LIMIT                    = new Localized.IntegerOption("fillCloneLimit", 10000000, 1, 1000000000);
        public static final ConfigColor         FLEXIBLE_PLACEMENT_OVERLAY_COLOR    = new Localized.ColorOption("flexibleBlockPlacementOverlayColor", "#C03030F0");
        public static final ConfigDouble        FLY_SPEED_PRESET_1                  = new Localized.DoubleOption("flySpeedPreset1", 0.01, 0, 4);
        public static final ConfigDouble        FLY_SPEED_PRESET_2                  = new Localized.DoubleOption("flySpeedPreset2", 0.064, 0, 4);
        public static final ConfigDouble        FLY_SPEED_PRESET_3                  = new Localized.DoubleOption("flySpeedPreset3", 0.128, 0, 4);
        public static final ConfigDouble        FLY_SPEED_PRESET_4                  = new Localized.DoubleOption("flySpeedPreset4", 0.32, 0, 4);
        public static final ConfigBoolean       FREE_CAMERA_MOTION_TOGGLE           = new Localized.BooleanOption("freeCameraMotionToggle", true);
        public static final ConfigDouble       GAMMA_OVERRIDE_VALUE                = new Localized.DoubleOption("gammaOverrideValue", 16, 0, 1000);
        public static final ConfigBoolean       HAND_RESTOCK_PRE                    = new Localized.BooleanOption("handRestockPre", true);
        public static final ConfigInteger       HOTBAR_SLOT_CYCLE_MAX               = new Localized.IntegerOption("hotbarSlotCycleMax", 2, 1, 9);
        public static final ConfigInteger       HOTBAR_SLOT_RANDOMIZER_MAX          = new Localized.IntegerOption("hotbarSlotRandomizerMax", 5, 1, 9);
        public static final ConfigOptionList    HOTBAR_SWAP_OVERLAY_ALIGNMENT       = new Localized.OptionListOption("hotbarSwapOverlayAlignment", HudAlignment.BOTTOM_RIGHT);
        public static final ConfigInteger       HOTBAR_SWAP_OVERLAY_OFFSET_X        = new Localized.IntegerOption("hotbarSwapOverlayOffsetX", 4);
        public static final ConfigInteger       HOTBAR_SWAP_OVERLAY_OFFSET_Y        = new Localized.IntegerOption("hotbarSwapOverlayOffsetY", 4);
        public static final ConfigInteger       ITEM_SWAP_DURABILITY_THRESHOLD      = new Localized.IntegerOption("itemSwapDurabilityThreshold", 20, 0, 10000);
        public static final ConfigBoolean       LAVA_VISIBILITY_OPTIFINE            = new Localized.BooleanOption("lavaVisibilityOptifineCompat", true);
        public static final ConfigInteger       MAP_PREVIEW_SIZE                    = new Localized.IntegerOption("mapPreviewSize", 160, 16, 512);
        public static final ConfigInteger       PERIODIC_ATTACK_INTERVAL            = new Localized.IntegerOption("periodicAttackInterval", 20, 0, Integer.MAX_VALUE);
        public static final ConfigInteger       PERIODIC_USE_INTERVAL               = new Localized.IntegerOption("periodicUseInterval", 20, 0, Integer.MAX_VALUE);
        public static final ConfigBoolean       PERMANENT_SNEAK_ALLOW_IN_GUIS       = new Localized.BooleanOption("permanentSneakAllowInGUIs", false);
        public static final ConfigInteger       PLACEMENT_GRID_SIZE                 = new Localized.IntegerOption("placementGridSize", 3, 1, 1000);
        public static final ConfigInteger       PLACEMENT_LIMIT                     = new Localized.IntegerOption("placementLimit", 3, 1, 10000);
        public static final ConfigOptionList    PLACEMENT_RESTRICTION_MODE          = new Localized.OptionListOption("placementRestrictionMode", PlacementRestrictionMode.FACE);
        public static final ConfigBoolean       PLACEMENT_RESTRICTION_TIED_TO_FAST  = new Localized.BooleanOption("placementRestrictionTiedToFast", true);
        public static final ConfigDouble        PLAYER_ON_FIRE_SCALE                = new Localized.DoubleOption("playerOnFireScale", 1, 0, 10);
        public static final ConfigBoolean       POTION_WARNING_BENEFICIAL_ONLY      = new Localized.BooleanOption("potionWarningBeneficialOnly", true);
        public static final ConfigInteger       POTION_WARNING_THRESHOLD            = new Localized.IntegerOption("potionWarningThreshold", 600, 1, 1000000);
        public static final ConfigInteger       RENDER_LIMIT_ITEM                   = new Localized.IntegerOption("renderLimitItem", -1, -1, 10000);
        public static final ConfigInteger       RENDER_LIMIT_XP_ORB                 = new Localized.IntegerOption("renderLimitXPOrb", -1, -1, 10000);
        public static final ConfigBoolean       SHULKER_DISPLAY_BACKGROUND_COLOR    = new Localized.BooleanOption("shulkerDisplayBgColor", true);
        public static final ConfigBoolean       SHULKER_DISPLAY_REQUIRE_SHIFT       = new Localized.BooleanOption("shulkerDisplayRequireShift", true);
        public static final ConfigBoolean       SLOT_SYNC_WORKAROUND                = new Localized.BooleanOption("slotSyncWorkaround", true);
        public static final ConfigBoolean       SNAP_AIM_INDICATOR                  = new Localized.BooleanOption("snapAimIndicator", true);
        public static final ConfigColor         SNAP_AIM_INDICATOR_COLOR            = new Localized.ColorOption("snapAimIndicatorColor", "#603030FF");
        public static final ConfigOptionList    SNAP_AIM_MODE                       = new Localized.OptionListOption("snapAimMode", SnapAimMode.YAW);
        public static final ConfigBoolean       SNAP_AIM_ONLY_CLOSE_TO_ANGLE        = new Localized.BooleanOption("snapAimOnlyCloseToAngle", true);
        public static final ConfigBoolean       SNAP_AIM_PITCH_OVERSHOOT            = new Localized.BooleanOption("snapAimPitchOvershoot", false);
        public static final ConfigDouble        SNAP_AIM_PITCH_STEP                 = new Localized.DoubleOption("snapAimPitchStep", 12.5, 0, 90);
        public static final ConfigDouble        SNAP_AIM_THRESHOLD_PITCH            = new Localized.DoubleOption("snapAimThresholdPitch", 1.5);
        public static final ConfigDouble        SNAP_AIM_THRESHOLD_YAW              = new Localized.DoubleOption("snapAimThresholdYaw", 5.0);
        public static final ConfigDouble        SNAP_AIM_YAW_STEP                   = new Localized.DoubleOption("snapAimYawStep", 45, 0, 360);
        public static final ConfigInteger       STRUCTURE_BLOCK_MAX_SIZE            = new Localized.IntegerOption("structureBlockMaxSize", 128, 1, 256);
        public static final ConfigDouble        ZOOM_FOV                            = new Localized.DoubleOption("zoomFov", 30, 0, 600);

        public static final ConfigInteger BLOCK_BREAKING_PARTICLE_LIMIT = new Localized.IntegerOption("blockBreakingParticleLimit", 8, 1, 1024);
        public static final ConfigDouble BLOCK_BREAKING_PARTICLE_SCALE = new Localized.DoubleOption("blockBreakingParticleScale", 1.0, 0, 10D);
        public static final ConfigDouble BLOCK_BREAKING_PARTICLE_SPEED = new Localized.DoubleOption("blockBreakingParticleSpeedMultiplier", 1.0, 0, 20D);
        public static final ConfigInteger CHUNK_RENDER_TIMEOUT = new Localized.IntegerOption("chunkRenderTimeout", 50000000, 1, Integer.MAX_VALUE);
        public static final ConfigDouble DEBUG_PIE_CHART_SCALE = new Localized.DoubleOption("debugPieChartScale", 1, 0, 10);
        public static final ConfigBoolean HANGABLE_ENTITY_BYPASS_INVERSE = new Localized.BooleanOption("hangableEntityBypassInverse", false);
        public static final ConfigDouble STATIC_FOV = new Localized.DoubleOption("staticFov", 70, 0.01, 359.99);
        public static final ConfigString WORLD_LIST_DATE_FORMAT = new Localized.StringOption("worldListDateFormat", "yyyy-MM-dd HH:mm:ss");
        public static final ConfigBoolean SOUND_NAME_OUTPUT = new Localized.BooleanOption("soundNameOutput", false);
        public static final ConfigDouble FLY_SPEED_PRESET_5 = new Localized.DoubleOption("flySpeedPreset5", 0.64, 0.0, 4.0);
        public static final ConfigDouble FLY_SPEED_PRESET_6 = new Localized.DoubleOption("flySpeedPreset6", 0.96, 0.0, 4.0);
        public static final ConfigInteger HAND_RESTOCK_PRE_THRESHOLD = new Localized.IntegerOption("handRestockPreThreshold", 6, 1, 64);
        public static final ConfigBoolean MAP_PREVIEW_REQUIRE_SHIFT = new Localized.BooleanOption("mapPreviewRequireShift", true);
        public static final ConfigBoolean ZOOM_ADJUST_MOUSE_SENSITIVITY = new Localized.BooleanOption("zoomAdjustMouseSensitivity", true);
        public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(
            ZOOM_ADJUST_MOUSE_SENSITIVITY,
            MAP_PREVIEW_REQUIRE_SHIFT,
            HAND_RESTOCK_PRE_THRESHOLD,
            FLY_SPEED_PRESET_6,
            FLY_SPEED_PRESET_5,
            SOUND_NAME_OUTPUT,
            WORLD_LIST_DATE_FORMAT,
            STATIC_FOV,
            HANGABLE_ENTITY_BYPASS_INVERSE,
            DEBUG_PIE_CHART_SCALE,
            CHUNK_RENDER_TIMEOUT,
            BLOCK_BREAKING_PARTICLE_SPEED,
            BLOCK_BREAKING_PARTICLE_SCALE,
            BLOCK_BREAKING_PARTICLE_LIMIT,
                CLIENT_PLACEMENT_ROTATION,
                FREE_CAMERA_MOTION_TOGGLE,
                LAVA_VISIBILITY_OPTIFINE,
                HAND_RESTOCK_PRE,
                PERMANENT_SNEAK_ALLOW_IN_GUIS,
                PLACEMENT_RESTRICTION_TIED_TO_FAST,
                POTION_WARNING_BENEFICIAL_ONLY,
                SHULKER_DISPLAY_BACKGROUND_COLOR,
                SHULKER_DISPLAY_REQUIRE_SHIFT,
                SLOT_SYNC_WORKAROUND,
                SNAP_AIM_INDICATOR,
                SNAP_AIM_ONLY_CLOSE_TO_ANGLE,
                SNAP_AIM_PITCH_OVERSHOOT,

                BREAKING_RESTRICTION_MODE,
                ELYTRA_CAMERA_INDICATOR,
                PLACEMENT_RESTRICTION_MODE,
                HOTBAR_SWAP_OVERLAY_ALIGNMENT,
                SNAP_AIM_MODE,

                CHAT_TIME_FORMAT,
                CHAT_BACKGROUND_COLOR,
                FLEXIBLE_PLACEMENT_OVERLAY_COLOR,
                SNAP_AIM_INDICATOR_COLOR,

                AFTER_CLICKER_CLICK_COUNT,
                BLOCK_REACH_DISTANCE,
                BREAKING_GRID_SIZE,
                CLOUD_HEIGHT_OVERRIDE,
                FAST_BLOCK_PLACEMENT_COUNT,
                FAST_LEFT_CLICK_COUNT,
                FAST_RIGHT_CLICK_COUNT,
                FILL_CLONE_LIMIT,
                FLY_SPEED_PRESET_1,
                FLY_SPEED_PRESET_2,
                FLY_SPEED_PRESET_3,
                FLY_SPEED_PRESET_4,
                GAMMA_OVERRIDE_VALUE,
                HOTBAR_SLOT_CYCLE_MAX,
                HOTBAR_SLOT_RANDOMIZER_MAX,
                HOTBAR_SWAP_OVERLAY_OFFSET_X,
                HOTBAR_SWAP_OVERLAY_OFFSET_Y,
                ITEM_SWAP_DURABILITY_THRESHOLD,
                MAP_PREVIEW_SIZE,
                PERIODIC_ATTACK_INTERVAL,
                PERIODIC_USE_INTERVAL,
                PLACEMENT_GRID_SIZE,
                PLACEMENT_LIMIT,
                PLAYER_ON_FIRE_SCALE,
                POTION_WARNING_THRESHOLD,
                RENDER_LIMIT_ITEM,
                RENDER_LIMIT_XP_ORB,
                SNAP_AIM_PITCH_STEP,
                SNAP_AIM_THRESHOLD_PITCH,
                SNAP_AIM_THRESHOLD_YAW,
                SNAP_AIM_YAW_STEP,
                STRUCTURE_BLOCK_MAX_SIZE,
                ZOOM_FOV
        );
    }

    public static class Fixes
    {
        public static final ConfigBoolean ELYTRA_FIX                = new Localized.BooleanOption("elytraFix", false);
        public static final ConfigBoolean TILE_UNLOAD_OPTIMIZATION  = new Localized.BooleanOption("tileEntityUnloadOptimization", false);

        public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(
                ELYTRA_FIX,
                TILE_UNLOAD_OPTIMIZATION
        );
    }

    public static class Lists
    {
        public static final ConfigOptionList FAST_PLACEMENT_ITEM_LIST_TYPE      = new Localized.OptionListOption("fastPlacementItemListType", ListType.BLACKLIST);
        public static final ConfigStringList FAST_PLACEMENT_ITEM_BLACKLIST      = new Localized.StringListOption("fastPlacementItemBlackList", ImmutableList.of("minecraft:ender_chest", "minecraft:white_shulker_box"));
        public static final ConfigStringList FAST_PLACEMENT_ITEM_WHITELIST      = new Localized.StringListOption("fastPlacementItemWhiteList", ImmutableList.of());
        public static final ConfigOptionList FAST_RIGHT_CLICK_BLOCK_LIST_TYPE   = new Localized.OptionListOption("fastRightClickBlockListType", ListType.BLACKLIST);
        public static final ConfigStringList FAST_RIGHT_CLICK_BLOCK_BLACKLIST   = new Localized.StringListOption("fastRightClickBlockBlackList", ImmutableList.of("minecraft:chest", "minecraft:ender_chest", "minecraft:trapped_chest", "minecraft:white_shulker_box"));
        public static final ConfigStringList FAST_RIGHT_CLICK_BLOCK_WHITELIST   = new Localized.StringListOption("fastRightClickBlockWhiteList", ImmutableList.of());
        public static final ConfigOptionList FAST_RIGHT_CLICK_ITEM_LIST_TYPE    = new Localized.OptionListOption("fastRightClickItemListType", ListType.BLACKLIST);
        public static final ConfigStringList FAST_RIGHT_CLICK_ITEM_BLACKLIST    = new Localized.StringListOption("fastRightClickItemBlackList", ImmutableList.of("minecraft:fireworks"));
        public static final ConfigStringList FAST_RIGHT_CLICK_ITEM_WHITELIST    = new Localized.StringListOption("fastRightClickItemWhiteList", ImmutableList.of("minecraft:bucket", "minecraft:water_bucket", "minecraft:lava_bucket", "minecraft:glass_bottle"));
        public static final ConfigStringList FLAT_WORLD_PRESETS                 = new Localized.StringListOption("flatWorldPresets", ImmutableList.of("White Glass;1*minecraft:stained_glass;minecraft:plains;;minecraft:stained_glass", "Glass;1*minecraft:glass;minecraft:plains;;minecraft:glass"));
        public static final ConfigOptionList ITEM_GLINT_LIST_TYPE               = new Localized.OptionListOption("itemGlintListType", ListType.BLACKLIST);
        public static final ConfigStringList ITEM_GLINT_BLACKLIST               = new Localized.StringListOption("itemGlintBlackList", ImmutableList.of("minecraft:potion"));
        public static final ConfigStringList ITEM_GLINT_WHITELIST               = new Localized.StringListOption("itemGlintWhiteList", ImmutableList.of());
        public static final ConfigOptionList POTION_WARNING_LIST_TYPE           = new Localized.OptionListOption("potionWarningListType", ListType.NONE);
        public static final ConfigStringList POTION_WARNING_BLACKLIST           = new Localized.StringListOption("potionWarningBlackList", ImmutableList.of("minecraft:hunger", "minecraft:mining_fatigue", "minecraft:nausea", "minecraft:poison", "minecraft:slowness", "minecraft:weakness"));
        public static final ConfigStringList POTION_WARNING_WHITELIST           = new Localized.StringListOption("potionWarningWhiteList", ImmutableList.of("minecraft:fire_resistance", "minecraft:invisibility", "minecraft:water_breathing"));
        public static final ConfigStringList REPAIR_MODE_SLOTS                  = new Localized.StringListOption("repairModeSlots", ImmutableList.of("mainhand", "offhand"));
        public static final ConfigStringList UNSTACKING_ITEMS                   = new Localized.StringListOption("unstackingItems", ImmutableList.of("minecraft:bucket", "minecraft:glass_bottle"));

        public static final ConfigStringList SOUND_DISABLE_LIST = new Localized.StringListOption("soundDisableList", ImmutableList.of());
        public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(
            SOUND_DISABLE_LIST,
                FAST_PLACEMENT_ITEM_LIST_TYPE,
                FAST_PLACEMENT_ITEM_BLACKLIST,
                FAST_PLACEMENT_ITEM_WHITELIST,
                FAST_RIGHT_CLICK_BLOCK_LIST_TYPE,
                FAST_RIGHT_CLICK_BLOCK_BLACKLIST,
                FAST_RIGHT_CLICK_BLOCK_WHITELIST,
                FAST_RIGHT_CLICK_ITEM_LIST_TYPE,
                FAST_RIGHT_CLICK_ITEM_BLACKLIST,
                FAST_RIGHT_CLICK_ITEM_WHITELIST,
                FLAT_WORLD_PRESETS,
                ITEM_GLINT_LIST_TYPE,
                ITEM_GLINT_BLACKLIST,
                ITEM_GLINT_WHITELIST,
                POTION_WARNING_LIST_TYPE,
                POTION_WARNING_BLACKLIST,
                POTION_WARNING_WHITELIST,
                REPAIR_MODE_SLOTS,
                UNSTACKING_ITEMS
        );
    }

    public static class Disable
    {
        public static final ConfigBooleanHotkeyed       DISABLE_BLOCK_BREAK_PARTICLES   = new Localized.BooleanHotkeyedOption("disableBlockBreakingParticles",        false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_DOUBLE_TAP_SPRINT       = new Localized.BooleanHotkeyedOption("disableDoubleTapSprint",               false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_BOSS_FOG                = new Localized.BooleanHotkeyedOption("disableBossFog",                       false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_CLIENT_ENTITY_UPDATES   = new Localized.BooleanHotkeyedOption("disableClientEntityUpdates",           false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_DEAD_MOB_RENDERING      = new Localized.BooleanHotkeyedOption("disableDeadMobRendering",              false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_DEAD_MOB_TARGETING      = new Localized.BooleanHotkeyedOption("disableDeadMobTargeting",              false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_ENTITY_RENDERING        = new Localized.BooleanHotkeyedOption("disableEntityRendering",               false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_ENTITY_TICKING          = new ConfigBooleanClient  ("disableEntityTicking",                 false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_FALLING_BLOCK_RENDER    = new Localized.BooleanHotkeyedOption("disableFallingBlockEntityRendering",   false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_INVENTORY_EFFECTS       = new Localized.BooleanHotkeyedOption("disableInventoryEffectRendering",      false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_ITEM_GLINT              = new Localized.BooleanHotkeyedOption("disableItemGlint",                     false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_ITEM_SWITCH_COOLDOWN    = new Localized.BooleanHotkeyedOption("disableItemSwitchRenderCooldown",      false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_LIGHT_UPDATES           = new Localized.BooleanHotkeyedOption("disableLightUpdates",                  false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_LIGHT_UPDATES_ALL       = new Localized.BooleanHotkeyedOption("disableLightUpdatesAll",               false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_MOB_SPAWNER_MOB_RENDER  = new Localized.BooleanHotkeyedOption("disableMobSpawnerMobRendering",        false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_NETHER_FOG              = new Localized.BooleanHotkeyedOption("disableNetherFog",                     false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_OBSERVER                = new ConfigBooleanClient  ("disableObserver",                      false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_OBSERVER_PLACE_UPDATE   = new ConfigBooleanClient  ("disableObserverPlaceUpdate",           false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_OFFHAND_RENDERING       = new Localized.BooleanHotkeyedOption("disableOffhandRendering",              false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_PARTICLES               = new Localized.BooleanHotkeyedOption("disableParticles",                     false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_PORTAL_GUI_CLOSING      = new Localized.BooleanHotkeyedOption("disablePortalGuiClosing",              false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_RAIN_EFFECTS            = new Localized.BooleanHotkeyedOption("disableRainEffects",                   false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_SIGN_GUI                = new Localized.BooleanHotkeyedOption("disableSignGui",                       false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_SLIME_BLOCK_SLOWDOWN    = new Localized.BooleanHotkeyedOption("disableSlimeBlockSlowdown",            false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_TILE_ENTITY_RENDERING   = new Localized.BooleanHotkeyedOption("disableTileEntityRendering",           false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_TILE_ENTITY_TICKING     = new ConfigBooleanClient  ("disableTileEntityTicking",             false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_VILLAGER_TRADE_LOCKING  = new ConfigBooleanClient  ("disableVillagerTradeLocking",          false, "");
        public static final ConfigBooleanHotkeyed       DISABLE_WALL_UNSPRINT           = new Localized.BooleanHotkeyedOption("disableWallUnsprint",                  false, "");

        public static final ConfigBooleanHotkeyed DISABLE_SHULKER_BOX_TOOLTIP = new Localized.BooleanHotkeyedOption("disableShulkerBoxTooltip", false, "");
        public static final ConfigBooleanHotkeyed DISABLE_CHRISTMAS_CHESTS = new Localized.BooleanHotkeyedOption("disableChristmasChests", false, "");
        public static final ConfigBooleanHotkeyed DISABLE_SCOREBOARD_RENDERING = new Localized.BooleanHotkeyedOption("disableScoreboardRendering", false, "");
        public static final ConfigBooleanHotkeyed DISABLE_RENDER_DISTANCE_FOG = new Localized.BooleanHotkeyedOption("disableRenderDistanceFog", false, "");
        public static final ConfigBooleanHotkeyed DISABLE_SOUNDS_ALL = new Localized.BooleanHotkeyedOption("disableSoundsAll", false, "");
        public static final ConfigBooleanHotkeyed DISABLE_SOUNDS_LIST = new Localized.BooleanHotkeyedOption("disableSoundsList", false, "");
        public static final ImmutableList<ConfigBooleanHotkeyed> OPTIONS = ImmutableList.of(
            DISABLE_SOUNDS_LIST,
            DISABLE_SOUNDS_ALL,
            DISABLE_RENDER_DISTANCE_FOG,
            DISABLE_SCOREBOARD_RENDERING,
            DISABLE_CHRISTMAS_CHESTS,
            DISABLE_SHULKER_BOX_TOOLTIP,
                DISABLE_BLOCK_BREAK_PARTICLES,
                DISABLE_DOUBLE_TAP_SPRINT,
                DISABLE_BOSS_FOG,
                DISABLE_CLIENT_ENTITY_UPDATES,
                DISABLE_DEAD_MOB_RENDERING,
                DISABLE_DEAD_MOB_TARGETING,
                DISABLE_ENTITY_RENDERING,
                DISABLE_ENTITY_TICKING,
                DISABLE_FALLING_BLOCK_RENDER,
                DISABLE_INVENTORY_EFFECTS,
                DISABLE_ITEM_GLINT,
                DISABLE_ITEM_SWITCH_COOLDOWN,
                DISABLE_LIGHT_UPDATES,
                DISABLE_LIGHT_UPDATES_ALL,
                DISABLE_MOB_SPAWNER_MOB_RENDER,
                DISABLE_NETHER_FOG,
                DISABLE_OBSERVER,
                DISABLE_OBSERVER_PLACE_UPDATE,
                DISABLE_OFFHAND_RENDERING,
                DISABLE_PARTICLES,
                DISABLE_PORTAL_GUI_CLOSING,
                DISABLE_RAIN_EFFECTS,
                DISABLE_SIGN_GUI,
                DISABLE_SLIME_BLOCK_SLOWDOWN,
                DISABLE_TILE_ENTITY_RENDERING,
                DISABLE_TILE_ENTITY_TICKING,
                DISABLE_VILLAGER_TRADE_LOCKING,
                DISABLE_WALL_UNSPRINT
        );
    }

    public static class Internal
    {
        public static final ConfigInteger       FLY_SPEED_PRESET                    = new Localized.IntegerOption("flySpeedPreset", 0, 0, 5);
        public static final ConfigInteger       HOTBAR_SCROLL_CURRENT_ROW           = new Localized.IntegerOption("hotbarScrollCurrentRow", 3, 0, 3);
        public static final ConfigDouble        SLIME_BLOCK_SLIPPERINESS_ORIGINAL   = new Localized.DoubleOption("slimeBlockSlipperinessOriginal", 0.8, 0, 1);
        public static final ConfigDouble        SNAP_AIM_LAST_PITCH                 = new Localized.DoubleOption("snapAimLastPitch", 0, -135, 135);
        public static final ConfigDouble        SNAP_AIM_LAST_YAW                   = new Localized.DoubleOption("snapAimLastYaw", 0, 0, 360);

        public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(
                FLY_SPEED_PRESET,
                HOTBAR_SCROLL_CURRENT_ROW,
                SLIME_BLOCK_SLIPPERINESS_ORIGINAL,
                SNAP_AIM_LAST_YAW
        );
    }

    @Override
    public String getModName()
    {
        return Reference.MOD_NAME;
    }

    @Override
    public String getConfigFileName()
    {
        return Reference.MOD_ID + ".json";
    }

    @Override
    public Map<String, List<? extends IConfigBase>> getConfigsPerCategories()
    {
        Map<String, List<? extends IConfigBase>> map = new LinkedHashMap<>();

        map.put("Generic",          Generic.OPTIONS);
        map.put("Fixes",            Fixes.OPTIONS);
        map.put("Lists",            Lists.OPTIONS);
        map.put("TweakToggles",     ConfigUtils.createConfigWrapperForType(ConfigType.BOOLEAN, ImmutableList.copyOf(FeatureToggle.values())));
        map.put("TweakHotkeys",     ConfigUtils.createConfigWrapperForType(ConfigType.HOTKEY, ImmutableList.copyOf(FeatureToggle.values())));
        map.put("GenericHotkeys",   Hotkeys.HOTKEY_LIST);
        map.put("DisableToggles",   ConfigUtils.createConfigWrapperForType(ConfigType.BOOLEAN, Disable.OPTIONS));
        map.put("DisableHotkeys",   ConfigUtils.createConfigWrapperForType(ConfigType.HOTKEY, Disable.OPTIONS));
        map.put("Internal",         Internal.OPTIONS);

        return map;
    }

    @Override
    public boolean shouldShowCategoryOnConfigGuis(String category)
    {
        return category.equals("Internal") == false;
    }

    @Override
    public void onPostLoad()
    {
        InventoryUtils.setRepairModeSlots(Lists.REPAIR_MODE_SLOTS.getStrings());
        InventoryUtils.setUnstackingItems(Lists.UNSTACKING_ITEMS.getStrings());

        PlacementTweaks.updateFastRightClickBlockRestriction();
        PlacementTweaks.updateFastRightClickItemRestriction();
        PlacementTweaks.updateFastPlacementItemRestriction();

        MiscTweaks.updateItemGlintRestriction();
        MiscTweaks.updatePotionRestrictionLists();
    }

    public static ConfigDouble getActiveFlySpeedConfig()
    {
        return getFlySpeedConfig(Configs.Internal.FLY_SPEED_PRESET.getIntegerValue());
    }

    public static ConfigDouble getFlySpeedConfig(int preset)
    {
        switch (preset)
        {
            case 0:  return Configs.Generic.FLY_SPEED_PRESET_1;
            case 1:  return Configs.Generic.FLY_SPEED_PRESET_2;
            case 2:  return Configs.Generic.FLY_SPEED_PRESET_3;
            case 3:  return Configs.Generic.FLY_SPEED_PRESET_4;
            case 4:  return Configs.Generic.FLY_SPEED_PRESET_5;
            case 5:  return Configs.Generic.FLY_SPEED_PRESET_6;
            default: return Configs.Generic.FLY_SPEED_PRESET_1;
        }
    }

    public static ConfigHotkey getFlySpeedHotkey(int preset)
    {
        switch (preset)
        {
            case 0:  return Hotkeys.FLY_PRESET_1;
            case 1:  return Hotkeys.FLY_PRESET_2;
            case 2:  return Hotkeys.FLY_PRESET_3;
            case 3:  return Hotkeys.FLY_PRESET_4;
            case 4:  return Hotkeys.FLY_PRESET_5;
            case 5:  return Hotkeys.FLY_PRESET_6;
            default: return Hotkeys.FLY_PRESET_1;
        }
    }
}
