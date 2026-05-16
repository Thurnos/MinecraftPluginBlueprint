package me.subzerofrezer.blueprint.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class ConfigManager {

    private final JavaPlugin plugin;
    private FileConfiguration config;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        this.config = plugin.getConfig();
    }

    public boolean isDebugEnabled() {
        return config.getBoolean("settings.debug", false);
    }

    public boolean isExampleFeatureEnabled() {
        return config.getBoolean("settings.example-feature-enabled", true);
    }

    public int getBroadcastIntervalSeconds() {
        return Math.max(30, config.getInt("settings.example-broadcast-interval-seconds", 300));
    }

    public String getStorageType() {
        return config.getString("storage.type", "YAML");
    }
}
