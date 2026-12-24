package fi.dy.masa.tweakeroo.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import fi.dy.masa.malilib.config.ConfigType;
import fi.dy.masa.malilib.config.options.IConfigBoolean;
import fi.dy.masa.malilib.config.options.IConfigNotifiable;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.hotkeys.IHotkey;
import fi.dy.masa.malilib.hotkeys.IKeybind;
import fi.dy.masa.malilib.hotkeys.KeyCallbackToggleBooleanConfigWithMessage;
import fi.dy.masa.malilib.hotkeys.KeybindMulti;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;
import fi.dy.masa.malilib.interfaces.IValueChangeCallback;
import fi.dy.masa.malilib.util.StringUtils;
import fi.dy.masa.tweakeroo.Tweakeroo;

public enum FeatureToggle implements IConfigBoolean, IHotkey, IConfigNotifiable<IConfigBoolean>
{
    CARPET_ACCURATE_PLACEMENT_PROTOCOL ("carpetAccuratePlacementProtocol",  false, ""),
    FAST_PLACEMENT_REMEMBER_ALWAYS  ("fastPlacementRememberOrientation",    true, ""),
    REMEMBER_FLEXIBLE               ("rememberFlexibleFromClick",           true, ""),
    TWEAK_ACCURATE_BLOCK_PLACEMENT  ("tweakAccurateBlockPlacement",         false, ""),
    TWEAK_AFTER_CLICKER             ("tweakAfterClicker",                   false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_AIM_LOCK                  ("tweakAimLock",                        false, ""),
    TWEAK_ANGEL_BLOCK               ("tweakAngelBlock",                     false, ""),
    TWEAK_BLOCK_REACH_OVERRIDE      ("tweakBlockReachOverride",             false, ""),
    TWEAK_BREAKING_GRID             ("tweakBreakingGrid",                   false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_BREAKING_RESTRICTION      ("tweakBreakingRestriction",            false, ""),
    TWEAK_CHAT_BACKGROUND_COLOR     ("tweakChatBackgroundColor",            false, ""),
    TWEAK_CHAT_PERSISTENT_TEXT      ("tweakChatPersistentText",             false, ""),
    TWEAK_CHAT_TIMESTAMP            ("tweakChatTimestamp",                  false, ""),
    TWEAK_CLOUD_HEIGHT_OVERRIDE     ("tweakCloudHeightOverride",            false, ""),
    TWEAK_COMMAND_BLOCK_EXTRA_FIELDS("tweakCommandBlockExtraFields",        false, ""),
    TWEAK_CUSTOM_FLAT_PRESETS       ("tweakCustomFlatPresets",              false, ""),
    TWEAK_ELYTRA_CAMERA             ("tweakElytraCamera",                   false, ""),
    TWEAK_SHULKERBOX_STACKING       ("tweakEmptyShulkerBoxesStack",         false, true, ""),
    TWEAK_SHULKERBOX_STACK_GROUND   ("tweakEmptyShulkerBoxesStackOnGround", false, true, ""),
    TWEAK_EXPLOSION_REDUCED_PARTICLES ("tweakExplosionReducedParticles",    false, ""),
    TWEAK_F3_CURSOR                 ("tweakF3Cursor",                       false, ""),
    TWEAK_FAKE_SNEAKING             ("tweakFakeSneaking",                   false, ""),
    TWEAK_FAST_BLOCK_PLACEMENT      ("tweakFastBlockPlacement",             false, ""),
    TWEAK_FAST_LEFT_CLICK           ("tweakFastLeftClick",                  false, ""),
    TWEAK_FAST_RIGHT_CLICK          ("tweakFastRightClick",                 false, ""),
    TWEAK_FILL_CLONE_LIMIT          ("tweakFillCloneLimit",                 false, true, ""),
    TWEAK_FLY_SPEED                 ("tweakFlySpeed",                       false, ""),
    TWEAK_FLEXIBLE_BLOCK_PLACEMENT  ("tweakFlexibleBlockPlacement",         false, ""),
    TWEAK_FREE_CAMERA               ("tweakFreeCamera",                     false, ""),
    TWEAK_FREE_CAMERA_MOTION        ("tweakFreeCameraMotion",               false, ""),
    TWEAK_GAMMA_OVERRIDE            ("tweakGammaOverride",                  false, ""),
    TWEAK_HAND_RESTOCK              ("tweakHandRestock",                    false, ""),
    TWEAK_HOLD_ATTACK               ("tweakHoldAttack",                     false, ""),
    TWEAK_HOLD_USE                  ("tweakHoldUse",                        false, ""),
    TWEAK_HOTBAR_SCROLL             ("tweakHotbarScroll",                   false, ""),
    TWEAK_HOTBAR_SLOT_CYCLE         ("tweakHotbarSlotCycle",                false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_HOTBAR_SLOT_RANDOMIZER    ("tweakHotbarSlotRandomizer",           false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_HOTBAR_SWAP               ("tweakHotbarSwap",                     false, ""),
    TWEAK_INVENTORY_PREVIEW         ("tweakInventoryPreview",               false, true, ""),
    TWEAK_ITEM_UNSTACKING_PROTECTION("tweakItemUnstackingProtection",       false, ""),
    TWEAK_LAVA_VISIBILITY           ("tweakLavaVisibility",                 false, ""),
    TWEAK_MAP_PREVIEW               ("tweakMapPreview",                     false, ""),
    TWEAK_MOVEMENT_KEYS             ("tweakMovementKeysLast",               false, ""),
    TWEAK_PERIODIC_ATTACK           ("tweakPeriodicAttack",                 false, ""),
    TWEAK_PERIODIC_USE              ("tweakPeriodicUse",                    false, ""),
    TWEAK_PERMANENT_SNEAK           ("tweakPermanentSneak",                 false, ""),
    TWEAK_PERMANENT_SPRINT          ("tweakPermanentSprint",                false, ""),
    TWEAK_PICK_BEFORE_PLACE         ("tweakPickBeforePlace",                false, ""),
    TWEAK_PLACEMENT_GRID            ("tweakPlacementGrid",                  false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_PLACEMENT_LIMIT           ("tweakPlacementLimit",                 false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_PLACEMENT_RESTRICTION     ("tweakPlacementRestriction",           false, ""),
    TWEAK_PLACEMENT_REST_FIRST      ("tweakPlacementRestrictionFirst",      false, ""),
    TWEAK_PLACEMENT_REST_HAND       ("tweakPlacementRestrictionHand",       false, ""),
    TWEAK_PLAYER_INVENTORY_PEEK     ("tweakPlayerInventoryPeek",            false, ""),
    TWEAK_PLAYER_LIST_ALWAYS_ON     ("tweakPlayerListAlwaysVisible",        false, ""),
    TWEAK_PLAYER_ON_FIRE_SCALE      ("tweakPlayerOnFireScale",              false, ""),
    TWEAK_POTION_WARNING            ("tweakPotionWarning",                  false, ""),
    TWEAK_PRINT_DEATH_COORDINATES   ("tweakPrintDeathCoordinates",          false, ""),
    TWEAK_RELAXED_BLOCK_PLACEMENT   ("tweakRelaxedBlockPlacement",          false, true, ""),
    TWEAK_REMOVE_OWN_POTION_EFFECTS ("tweakRemoveOwnPotionEffects",         false, ""),
    TWEAK_RENDER_INVISIBLE_ENTITIES ("tweakRenderInvisibleEntities",        false, ""),
    TWEAK_RENDER_LIMIT_ENTITIES     ("tweakRenderLimitEntities",            false, ""),
    TWEAK_REPAIR_MODE               ("tweakRepairMode",                     false, ""),
    TWEAK_SHULKERBOX_DISPLAY        ("tweakShulkerBoxDisplay",              false, ""),
    TWEAK_SIGN_COPY                 ("tweakSignCopy",                       false, ""),
    TWEAK_SNAP_AIM                  ("tweakSnapAim",                        false, "",    KeybindSettings.INGAME_BOTH),
    TWEAK_SNAP_AIM_LOCK             ("tweakSnapAimLock",                    false, ""),
    TWEAK_SPECTATOR_TELEPORT        ("tweakSpectatorTeleport",              false, ""),
    TWEAK_STATIC_FOV                ("tweakStaticFov",                      false, ""),
    TWEAK_STRUCTURE_BLOCK_LIMIT     ("tweakStructureBlockLimit",            false, true, ""),
    TWEAK_SWAP_ALMOST_BROKEN_TOOLS  ("tweakSwapAlmostBrokenTools",          false, ""),
    TWEAK_TAB_COMPLETE_COORDINATE   ("tweakTabCompleteCoordinate",          false, ""),
    TWEAK_TILE_RENDER_DISTANCE      ("tweakTileEntityRenderDistance",       false, ""),
    TWEAK_TOOL_SWITCH               ("tweakToolSwitch",                     false, ""),
    TWEAK_Y_MIRROR                  ("tweakYMirror",                        false, ""),
    TWEAK_BLOCK_BREAKING_PARTICLES  ("tweakBlockBreakingParticleTweaks", false, ""),
    TWEAK_BLOCK_MODEL_OVERRIDE      ("tweakBlockModelOverride", false, ""),
    TWEAK_BLOCK_RENDER_TYPE_OVERRIDE("tweakBlockRenderTypeOverride", false, ""),
    TWEAK_CHUNK_RENDER_MAIN_THREAD  ("tweakChunkRenderOnMainThread", false, ""),
    TWEAK_CHUNK_RENDER_TIMEOUT      ("tweakChunkRenderTimeoutOverride", false, ""),
    TWEAK_DEBUG_PIE_CHART_SCALE     ("tweakDebugPieChartScale", false, ""),
    TWEAK_HANGABLE_ENTITY_BYPASS    ("tweakHangableEntityBypass", false, ""),
    TWEAK_LLAMA_STEERING            ("tweakLlamaSteering", false, ""),
    TWEAK_MATCHING_SKY_FOG          ("tweakMatchingSkyFog", false, ""),
    TWEAK_RENDER_EDGE_CHUNKS        ("tweakRenderEdgeChunks", false, ""),
    TWEAK_WORLD_LIST_DATE_FORMAT    ("tweakWorldListDateFormat", false, ""),
    TWEAK_ZOOM                      ("tweakZoom",                           false, "",    KeybindSettings.INGAME_BOTH);

    private final String name;
    private final String comment;
    private final String prettyName;
    private final IKeybind keybind;
    private final boolean defaultValueBoolean;
    private final boolean singlePlayer;
    private String modName;
    private boolean valueBoolean;
    private boolean lastSavedValueBoolean;
    private IValueChangeCallback<IConfigBoolean> callback;

    FeatureToggle(String name, boolean value, String key)
    {
        this(name, value, false, key, KeybindSettings.DEFAULT);
    }

    FeatureToggle(String name, boolean value, boolean singlePlayer, String key)
    {
        this(name, value, singlePlayer, key, KeybindSettings.DEFAULT);
    }

    FeatureToggle(String name, boolean value, String key, KeybindSettings settings)
    {
        this(name, value, false, key, settings);
    }

    FeatureToggle(String name, boolean defaultValue, boolean singlePlayer, String defaultHotkey, KeybindSettings settings)
    {
        this.name = name;
        this.valueBoolean = defaultValue;
        this.defaultValueBoolean = defaultValue;
        this.singlePlayer = singlePlayer;
        this.comment = "tweakeroo.comment." + name;
        this.prettyName = "tweakeroo.name." + name;
        this.keybind = KeybindMulti.fromStorageString(name, defaultHotkey, settings);
        this.keybind.setCallback(new KeyCallbackToggleBooleanConfigWithMessage(this));

        this.cacheSavedValue();
    }

    @Override
    public ConfigType getType()
    {
        return ConfigType.HOTKEY;
    }

    @Override
    public String getName()
    {
        return this.name;
    }

    @Override
    public String getConfigGuiDisplayName()
    {
        if (this.singlePlayer)
        {
            return GuiBase.TXT_GOLD + this.getPrettyName() + GuiBase.TXT_RST;
        }

        return this.getPrettyName();
    }

    @Override
    public String getPrettyName()
    {
        return StringUtils.translate(this.prettyName);
    }

    @Override
    public String getModName()
    {
        return this.modName;
    }

    @Override
    public void setModName(String modName)
    {
        this.modName = modName;
        this.keybind.setModName(modName);
    }

    @Override
    public String getStringValue()
    {
        return String.valueOf(this.valueBoolean);
    }

    @Override
    public String getDefaultStringValue()
    {
        return String.valueOf(this.defaultValueBoolean);
    }

    @Override
    public void setValueFromString(String value)
    {
    }

    @Override
    public void onValueChanged()
    {
        if (this.callback != null)
        {
            this.callback.onValueChanged(this);
        }
    }

    @Override
    public void setValueChangeCallback(IValueChangeCallback<IConfigBoolean> callback)
    {
        this.callback = callback;
    }

    @Override
    public String getComment()
    {
        if (this.comment == null)
        {
            return "";
        }

        if (this.singlePlayer)
        {
            return StringUtils.translate(this.comment) + "\n" + StringUtils.translate("tweakeroo.label.config_comment.single_player_only");
        }
        else
        {
            return StringUtils.translate(this.comment);
        }
    }

    @Override
    public IKeybind getKeybind()
    {
        return this.keybind;
    }

    @Override
    public boolean getBooleanValue()
    {
        return this.valueBoolean;
    }

    @Override
    public boolean getDefaultBooleanValue()
    {
        return this.defaultValueBoolean;
    }

    @Override
    public void setBooleanValue(boolean value)
    {
        boolean oldValue = this.valueBoolean;
        this.valueBoolean = value;

        if (oldValue != this.valueBoolean)
        {
            this.onValueChanged();
        }
    }

    @Override
    public boolean isModified()
    {
        return this.valueBoolean != this.defaultValueBoolean;
    }

    @Override
    public boolean isModified(String newValue)
    {
        return Boolean.parseBoolean(newValue) != this.defaultValueBoolean;
    }

    @Override
    public boolean isDirty()
    {
        return this.lastSavedValueBoolean != this.valueBoolean || this.keybind.isDirty();
    }

    @Override
    public void cacheSavedValue()
    {
        this.lastSavedValueBoolean = this.valueBoolean;
        this.keybind.cacheSavedValue();
    }

    @Override
    public void resetToDefault()
    {
        this.valueBoolean = this.defaultValueBoolean;
    }

    @Override
    public void setValueFromJsonElement(JsonElement element, String configName)
    {
        try
        {
            if (element.isJsonPrimitive())
            {
                this.valueBoolean = element.getAsBoolean();
            }
            else
            {
                Tweakeroo.logger.warn("Failed to set config value for '{}' from the JSON element '{}'", configName, element);
            }
        }
        catch (Exception e)
        {
            Tweakeroo.logger.warn("Failed to set config value for '{}' from the JSON element '{}'", configName, element, e);
        }

        this.cacheSavedValue();
    }

    @Override
    public JsonElement getAsJsonElement()
    {
        return new JsonPrimitive(this.valueBoolean);
    }
}
