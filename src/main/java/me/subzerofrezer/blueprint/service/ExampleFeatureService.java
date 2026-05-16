package me.subzerofrezer.blueprint.service;

import me.subzerofrezer.blueprint.BlueprintPlugin;
import me.subzerofrezer.blueprint.config.MessageService;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

public final class ExampleFeatureService {

    private final BlueprintPlugin plugin;
    private final MessageService messages;
    private BukkitTask broadcastTask;

    public ExampleFeatureService(BlueprintPlugin plugin, MessageService messages) {
        this.plugin = plugin;
        this.messages = messages;
    }

    public void start() {
        stop();

        int intervalSeconds = plugin.configManager().getBroadcastIntervalSeconds();
        long intervalTicks = intervalSeconds * 20L;

        broadcastTask = Bukkit.getScheduler().runTaskTimer(plugin, () ->
                Bukkit.getOnlinePlayers().forEach(player -> messages.send(player, "broadcast-example")),
                intervalTicks,
                intervalTicks
        );
    }

    public void restart() {
        stop();
        if (plugin.configManager().isExampleFeatureEnabled()) {
            start();
        }
    }

    public void stop() {
        if (broadcastTask != null) {
            broadcastTask.cancel();
            broadcastTask = null;
        }
    }
}
