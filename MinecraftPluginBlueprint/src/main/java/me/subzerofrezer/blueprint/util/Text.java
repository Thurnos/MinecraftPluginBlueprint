package me.subzerofrezer.blueprint.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public final class Text {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private Text() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Component mm(String message) {
        return MINI_MESSAGE.deserialize(message);
    }
}
