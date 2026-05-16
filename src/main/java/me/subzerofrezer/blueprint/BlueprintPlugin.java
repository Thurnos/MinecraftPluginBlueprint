package me.subzerofrezer.blueprint;

import me.subzerofrezer.blueprint.command.BlueprintCommand;
import me.subzerofrezer.blueprint.config.ConfigManager;
import me.subzerofrezer.blueprint.config.MessageService;
import me.subzerofrezer.blueprint.listener.PlayerJoinListener;
import me.subzerofrezer.blueprint.service.ExampleFeatureService;
import me.subzerofrezer.blueprint.storage.YamlStorage;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class BlueprintPlugin extends JavaPlugin {

    private ConfigManager configManager;
    private MessageService messageService;
    private YamlStorage yamlStorage;
    private ExampleFeatureService exampleFeatureService;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.configManager = new ConfigManager(this);
        this.messageService = new MessageService(this);
        this.yamlStorage = new YamlStorage(this, "data.yml");
        this.exampleFeatureService = new ExampleFeatureService(this, messageService);

        registerCommands();
        registerListeners();
        startServices();

        getLogger().info("MinecraftPluginBlueprint enabled successfully.");
    }

    @Override
    public void onDisable() {
        if (exampleFeatureService != null) {
            exampleFeatureService.stop();
        }

        if (yamlStorage != null) {
            yamlStorage.save();
        }

        getLogger().info("MinecraftPluginBlueprint disabled successfully.");
    }

    public void reloadPlugin() {
        reloadConfig();
        configManager.reload();
        messageService.reload();
        yamlStorage.reload();

        if (exampleFeatureService != null) {
            exampleFeatureService.restart();
        }
    }

    private void registerCommands() {
        PluginCommand command = getCommand("blueprint");
        if (command == null) {
            getLogger().severe("Command 'blueprint' is missing from plugin.yml.");
            return;
        }

        BlueprintCommand blueprintCommand = new BlueprintCommand(this, messageService);
        command.setExecutor(blueprintCommand);
        command.setTabCompleter(blueprintCommand);
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(messageService), this);
    }

    private void startServices() {
        if (configManager.isExampleFeatureEnabled()) {
            exampleFeatureService.start();
        }
    }

    public ConfigManager configManager() {
        return configManager;
    }

    public MessageService messages() {
        return messageService;
    }

    public YamlStorage storage() {
        return yamlStorage;
    }
}
