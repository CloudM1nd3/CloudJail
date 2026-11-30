package org.cloudplugins.cloudJail.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

import java.util.regex.Pattern;

public final class ColorService {
    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacyAmpersand();
    private static final MiniMessage MINI = MiniMessage.miniMessage();

    public static Component process(String message) {
        if (message == null || message.isEmpty()) {
            return Component.empty();
        }

        Component fromLegacy = LEGACY.deserialize(message);
        String mini = MINI.serialize(fromLegacy)
                .replace("\\<", "<")
                .replace("\\>", ">");

        return MINI.deserialize(mini);
    }
}
