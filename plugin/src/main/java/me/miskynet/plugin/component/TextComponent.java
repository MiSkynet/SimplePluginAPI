package me.miskynet.plugin.component;

import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class TextComponent implements me.miskynet.api.component.TextComponent {

    /**
     * Creates a {@link net.kyori.adventure.text.TextComponent} that includes legacy text styling.
     *
     * @param text The message
     * */
    @Override
    public net.kyori.adventure.text.TextComponent component(String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text);
    }

    /**
     * Creates a {@link net.kyori.adventure.text.TextComponent} that includes legacy text styling.
     *
     * @param italic Whether the message should be italic, this is useful where the text would be italic by default
     * @param text the message
     * */
    @Override
    public net.kyori.adventure.text.TextComponent component(boolean italic, String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text).decoration(TextDecoration.ITALIC, italic);
    }
}
