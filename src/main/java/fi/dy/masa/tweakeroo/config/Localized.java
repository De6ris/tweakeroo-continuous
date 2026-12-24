package fi.dy.masa.tweakeroo.config;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.IConfigOptionListEntry;
import fi.dy.masa.malilib.config.options.*;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;
import fi.dy.masa.malilib.util.StringUtils;

// MaLiLib 0.10 uses getName() for both JSON and the default GUI label.
// Translate at draw time so resource reloads never change the storage keys.
interface Localized extends IConfigBase
{
    @Override
    default String getConfigGuiDisplayName()
    {
        return StringUtils.translate("tweakeroo.name." + getName());
    }

    class IntegerOption extends ConfigInteger implements Localized
    {
        IntegerOption(String name, int value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        IntegerOption(String name, int value, int min, int max)
        {
            super(name, value, min, max, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class DoubleOption extends ConfigDouble implements Localized
    {
        DoubleOption(String name, double value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        DoubleOption(String name, double value, double min, double max)
        {
            super(name, value, min, max, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class BooleanOption extends ConfigBoolean implements Localized
    {
        BooleanOption(String name, boolean value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class ColorOption extends ConfigColor implements Localized
    {
        ColorOption(String name, String value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class StringOption extends ConfigString implements Localized
    {
        StringOption(String name, String value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class StringListOption extends ConfigStringList implements Localized
    {
        StringListOption(String name, ImmutableList<String> value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class OptionListOption extends ConfigOptionList implements Localized
    {
        OptionListOption(String name, IConfigOptionListEntry value)
        {
            super(name, value, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class BooleanHotkeyedOption extends ConfigBooleanHotkeyed implements Localized
    {
        BooleanHotkeyedOption(String name, boolean value, String hotkey)
        {
            super(name, value, hotkey, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }

    class HotkeyOption extends ConfigHotkey implements Localized
    {
        HotkeyOption(String name, String hotkey)
        {
            super(name, hotkey, "tweakeroo.comment." + name);
        }
        HotkeyOption(String name, String hotkey, KeybindSettings settings)
        {
            super(name, hotkey, settings, "tweakeroo.comment." + name);
        }
        @Override
        public String getPrettyName()
        {
            return getConfigGuiDisplayName();
        }
    }
}
