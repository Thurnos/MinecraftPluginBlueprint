package me.subzerofrezer.blueprint.command;

import me.subzerofrezer.blueprint.BlueprintPlugin;
import me.subzerofrezer.blueprint.Permissions;
import me.subzerofrezer.blueprint.config.MessageService;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class BlueprintCommand implements CommandExecutor, TabCompleter {

    private static final List<String> SUBCOMMANDS = List.of("help", "reload", "version");

    private final BlueprintPlugin plugin;
    private final MessageService messages;

    public BlueprintCommand(BlueprintPlugin plugin, MessageService messages) {
        this.plugin = plugin;
        this.messages = messages;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender,
                             @NotNull Command command,
                             @NotNull String label,
                             @NotNull String[] args) {
        if (!sender.hasPermission(Permissions.USE)) {
            messages.send(sender, "no-permission");
            return true;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            messages.send(sender, "help");
            return true;
        }

        String subCommand = args[0].toLowerCase(Locale.ROOT);
        switch (subCommand) {
            case "reload" -> handleReload(sender);
            case "version" -> messages.send(sender, "version", Map.of("version", plugin.getPluginMeta().getVersion()));
            default -> messages.send(sender, "unknown-command");
        }

        return true;
    }

    private void handleReload(CommandSender sender) {
        if (!sender.hasPermission(Permissions.RELOAD)) {
            messages.send(sender, "no-permission");
            return;
        }

        plugin.reloadPlugin();
        messages.send(sender, "reload-success");
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender,
                                                @NotNull Command command,
                                                @NotNull String alias,
                                                @NotNull String[] args) {
        if (args.length != 1 || !sender.hasPermission(Permissions.USE)) {
            return List.of();
        }

        String input = args[0].toLowerCase(Locale.ROOT);
        List<String> matches = new ArrayList<>();
        for (String subCommand : SUBCOMMANDS) {
            if (subCommand.startsWith(input)) {
                matches.add(subCommand);
            }
        }
        return matches;
    }
}
