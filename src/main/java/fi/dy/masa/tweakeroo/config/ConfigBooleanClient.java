package fi.dy.masa.tweakeroo.config;

import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.util.StringUtils;

public class ConfigBooleanClient extends ConfigBooleanHotkeyed
{
    public ConfigBooleanClient(String name, boolean defaultValue, String defaultHotkey)
    {
        super(name, defaultValue, defaultHotkey, "tweakeroo.comment." + name, "tweakeroo.name." + name);
    }

    @Override
    public String getComment()
    {
        String comment = super.getComment();

        if (comment == null)
        {
            return "";
        }

        return comment + "\n" + StringUtils.translate("tweakeroo.label.config_comment.single_player_only");
    }

    @Override
    public String getConfigGuiDisplayName()
    {
        return GuiBase.TXT_GOLD + this.getPrettyName() + GuiBase.TXT_RST;
    }
}
