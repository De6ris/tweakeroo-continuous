package fi.dy.masa.tweakeroo.config;

import java.util.List;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;

public class Hotkeys
{
    public static final ConfigHotkey ACCURATE_BLOCK_PLACEMENT_IN        = new Localized.HotkeyOption("accurateBlockPlacementInto",        "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey ACCURATE_BLOCK_PLACEMENT_REVERSE   = new Localized.HotkeyOption("accurateBlockPlacementReverse",     "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_COLUMN   = new Localized.HotkeyOption("breakingRestrictionModeColumn",     "");
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_DIAGONAL = new Localized.HotkeyOption("breakingRestrictionModeDiagonal",   "");
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_FACE     = new Localized.HotkeyOption("breakingRestrictionModeFace",       "");
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_LAYER    = new Localized.HotkeyOption("breakingRestrictionModeLayer",      "");
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_LINE     = new Localized.HotkeyOption("breakingRestrictionModeLine",       "");
    public static final ConfigHotkey BREAKING_RESTRICTION_MODE_PLANE    = new Localized.HotkeyOption("breakingRestrictionModePlane",      "");
    public static final ConfigHotkey COPY_SIGN_TEXT                     = new Localized.HotkeyOption("copySignText",                      "");
    public static final ConfigHotkey ELYTRA_CAMERA                      = new Localized.HotkeyOption("elytraCamera",                      "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey FLEXIBLE_BLOCK_PLACEMENT_ADJACENT  = new Localized.HotkeyOption("flexibleBlockPlacementAdjacent",    "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey FLEXIBLE_BLOCK_PLACEMENT_OFFSET    = new Localized.HotkeyOption("flexibleBlockPlacementOffset",      "LCONTROL", KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey FLEXIBLE_BLOCK_PLACEMENT_ROTATION  = new Localized.HotkeyOption("flexibleBlockPlacementRotation",    "LMENU", KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey FLY_PRESET_1                       = new Localized.HotkeyOption("flyPreset1",                        "",     KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey FLY_PRESET_2                       = new Localized.HotkeyOption("flyPreset2",                        "",     KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey FLY_PRESET_3                       = new Localized.HotkeyOption("flyPreset3",                        "",     KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey FLY_PRESET_4                       = new Localized.HotkeyOption("flyPreset4",                        "",     KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey HOTBAR_SCROLL                      = new Localized.HotkeyOption("hotbarScroll",                      "",     KeybindSettings.RELEASE_ALLOW_EXTRA);
    public static final ConfigHotkey HOTBAR_SWAP_BASE                   = new Localized.HotkeyOption("hotbarSwapBase",                    "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey HOTBAR_SWAP_1                      = new Localized.HotkeyOption("hotbarSwap1",                       "");
    public static final ConfigHotkey HOTBAR_SWAP_2                      = new Localized.HotkeyOption("hotbarSwap2",                       "");
    public static final ConfigHotkey HOTBAR_SWAP_3                      = new Localized.HotkeyOption("hotbarSwap3",                       "");
    public static final ConfigHotkey INVENTORY_PREVIEW                  = new Localized.HotkeyOption("inventoryPreview",                  "LMENU", KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey OPEN_CONFIG_GUI                    = new Localized.HotkeyOption("openConfigGui",                     "X,C");
    public static final ConfigHotkey PLACEMENT_Y_MIRROR                 = new Localized.HotkeyOption("placementYMirror",                  "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey PLAYER_INVENTORY_PEEK              = new Localized.HotkeyOption("playerInventoryPeek",               "",     KeybindSettings.PRESS_ALLOWEXTRA);
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_COLUMN  = new Localized.HotkeyOption("placementRestrictionModeColumn",    "Z,3");
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_DIAGONAL= new Localized.HotkeyOption("placementRestrictionModeDiagonal",  "Z,5");
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_FACE    = new Localized.HotkeyOption("placementRestrictionModeFace",      "Z,2");
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_LAYER   = new Localized.HotkeyOption("placementRestrictionModeLayer",     "Z,6");
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_LINE    = new Localized.HotkeyOption("placementRestrictionModeLine",      "Z,4");
    public static final ConfigHotkey PLACEMENT_RESTRICTION_MODE_PLANE   = new Localized.HotkeyOption("placementRestrictionModePlane",     "Z,1");
    public static final ConfigHotkey SKIP_ALL_RENDERING                 = new Localized.HotkeyOption("skipAllRendering",                  "");
    public static final ConfigHotkey SKIP_WORLD_RENDERING               = new Localized.HotkeyOption("skipWorldRendering",                "");
    public static final ConfigHotkey TOOL_PICK                          = new Localized.HotkeyOption("toolPick",                          "");
    public static final ConfigHotkey ZOOM_ACTIVATE                      = new Localized.HotkeyOption("zoomActivate",                      "",     KeybindSettings.PRESS_ALLOWEXTRA);

    public static final ConfigHotkey FLY_PRESET_5 = new Localized.HotkeyOption("flySpeedPreset5", "", KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey FLY_PRESET_6 = new Localized.HotkeyOption("flySpeedPreset6", "", KeybindSettings.INGAME_BOTH);
    public static final ConfigHotkey BLINK_DRIVE = new Localized.HotkeyOption("blinkDrive", "");
    public static final ConfigHotkey BLINK_DRIVE_Y_LEVEL = new Localized.HotkeyOption("blinkDriveYLevel", "");
    public static final ConfigHotkey GHOST_BLOCK_REMOVER = new Localized.HotkeyOption("ghostBlockRemover", "");
    public static final ConfigHotkey RELOAD_LANGUAGE_PACKS = new Localized.HotkeyOption("reloadLanguagePacks", "");
    public static final ConfigHotkey TOGGLE_GRAB_CURSOR = new Localized.HotkeyOption("toggleGrabCursor", "");
    public static final List<ConfigHotkey> HOTKEY_LIST = ImmutableList.of(
        TOGGLE_GRAB_CURSOR,
        RELOAD_LANGUAGE_PACKS,
        GHOST_BLOCK_REMOVER,
        BLINK_DRIVE_Y_LEVEL,
        BLINK_DRIVE,
        FLY_PRESET_6,
        FLY_PRESET_5,
            ACCURATE_BLOCK_PLACEMENT_IN,
            ACCURATE_BLOCK_PLACEMENT_REVERSE,
            BREAKING_RESTRICTION_MODE_COLUMN,
            BREAKING_RESTRICTION_MODE_DIAGONAL,
            BREAKING_RESTRICTION_MODE_FACE,
            BREAKING_RESTRICTION_MODE_LAYER,
            BREAKING_RESTRICTION_MODE_LINE,
            BREAKING_RESTRICTION_MODE_PLANE,
            COPY_SIGN_TEXT,
            ELYTRA_CAMERA,
            FLEXIBLE_BLOCK_PLACEMENT_ADJACENT,
            FLEXIBLE_BLOCK_PLACEMENT_OFFSET,
            FLEXIBLE_BLOCK_PLACEMENT_ROTATION,
            FLY_PRESET_1,
            FLY_PRESET_2,
            FLY_PRESET_3,
            FLY_PRESET_4,
            HOTBAR_SCROLL,
            HOTBAR_SWAP_BASE,
            HOTBAR_SWAP_1,
            HOTBAR_SWAP_2,
            HOTBAR_SWAP_3,
            INVENTORY_PREVIEW,
            OPEN_CONFIG_GUI,
            PLACEMENT_Y_MIRROR,
            PLAYER_INVENTORY_PEEK,
            PLACEMENT_RESTRICTION_MODE_COLUMN,
            PLACEMENT_RESTRICTION_MODE_DIAGONAL,
            PLACEMENT_RESTRICTION_MODE_FACE,
            PLACEMENT_RESTRICTION_MODE_LAYER,
            PLACEMENT_RESTRICTION_MODE_LINE,
            PLACEMENT_RESTRICTION_MODE_PLANE,
            SKIP_ALL_RENDERING,
            SKIP_WORLD_RENDERING,
            TOOL_PICK,
            ZOOM_ACTIVATE
    );
}
