package me.miskynet.api.component;

public interface TextComponent {

    net.kyori.adventure.text.TextComponent component(String text);

    net.kyori.adventure.text.TextComponent component(boolean italic, String text);

}
