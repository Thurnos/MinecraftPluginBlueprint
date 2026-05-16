package me.subzerofrezer.blueprint.listener;

import me.subzerofrezer.blueprint.config.MessageService;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.Map;

public final class PlayerJoinListener implements Listener {

    private final MessageService messages;

    public PlayerJoinListener(MessageService messages) {
        this.messages = messages;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        messages.send(event.getPlayer(), "join-example", Map.of("player", event.getPlayer().getName()));
    }
}
