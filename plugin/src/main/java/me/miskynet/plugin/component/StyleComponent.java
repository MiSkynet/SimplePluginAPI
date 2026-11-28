package me.miskynet.plugin.component;

import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class StyleComponent {

    /**
     * Creates a {@link net.kyori.adventure.text.TextComponent} that includes legacy text styling.
     *
     * @param text The message
     * */
    public StyleComponent(String text) {
        LegacyComponentSerializer.legacyAmpersand().deserialize(text);
    }

    /**
     * Creates a {@link net.kyori.adventure.text.TextComponent} that includes legacy text styling.
     *
     * @param italic Whether the message should be italic, this is useful where the text would be italic by default
     * @param text the message
     * */
    public StyleComponent(boolean italic, String text) {
        LegacyComponentSerializer.legacyAmpersand().deserialize(text).decoration(TextDecoration.ITALIC, italic);
    }
}
