package me.subzerofrezer.blueprint.storage;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;

public final class YamlStorage {

    private final JavaPlugin plugin;
    private final File file;
    private FileConfiguration data;

    public YamlStorage(JavaPlugin plugin, String fileName) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), fileName);
        reload();
    }

    public void reload() {
        if (!plugin.getDataFolder().exists() && !plugin.getDataFolder().mkdirs()) {
            plugin.getLogger().warning("Could not create plugin data folder.");
        }

        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    plugin.getLogger().warning("Could not create " + file.getName());
                }
            } catch (IOException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not create storage file.", exception);
            }
        }

        this.data = YamlConfiguration.loadConfiguration(file);
    }

    public FileConfiguration data() {
        return data;
    }

    public void save() {
        try {
            data.save(file);
        } catch (IOException exception) {
            plugin.getLogger().log(Level.SEVERE, "Could not save storage file.", exception);
        }
    }
}
