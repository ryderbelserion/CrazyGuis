package com.ryderbelserion.common.api.registry;

import com.ryderbelserion.common.CoreCraftPlugin;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class MessageImpl {

    private final CoreCraftPlugin plugin;

    public MessageImpl(final CoreCraftPlugin plugin) {
        this.plugin = plugin;
        //this.fusion = this.plugin.getFusion();
    }

    //private final FileManager fileManager = this.plugin.getFileManager();

    //private final Path path = this.plugin.getDataPath();
    
    //private final MessageRegistry registry = this.fusion.getMessageRegistry();

    public void reload() {
        init();
    }

    public void init() {
        /*final List<Path> paths = this.fileManager.getFilesByPath(this.path.resolve("locale"), ".yml", 1);

        paths.add(this.path.resolve("messages.yml")); // add to list
        
        this.registry.init(action -> {
            for (final Path path : paths) {
                this.fileManager.getYamlFile(path).ifPresentOrElse(file -> {
                    final String fileName = file.getFileName();

                    final FusionKey key = FusionKey.key(CoreCraft.namespace, fileName.equalsIgnoreCase("messages.yml") ? "default" : fileName.toLowerCase());

                    final CommentedConfigurationNode configuration = file.getConfiguration();

                    action.addKey(key, Messages.reload_plugin, new YamlMessageAdapter(configuration, "{prefix}<yellow>You have reloaded the plugin!", "messages", "reload-plugin"));

                    action.addKey(key, Messages.no_permission, new YamlMessageAdapter(configuration, "{prefix}<red>You do not have permission to use that command!", "messages", "player", "no-permission"));

                    action.addKey(key, Messages.must_be_player, new YamlMessageAdapter(configuration, "{prefix}<red>You must be a player to use this command.", "messages", "player", "requirements", "must-be-player"));

                    action.addKey(key, Messages.must_be_console_sender, new YamlMessageAdapter(configuration, "{prefix}<red>You must be using console to use this command.", "messages", "player", "requirements", "must-be-console-sender"));

                    action.addKey(key, Messages.target_not_online, new YamlMessageAdapter(configuration, "{prefix}<red>{player} <gray>is not online.", "messages", "player", "target-not-online"));

                    action.addKey(key, Messages.target_same_player, new YamlMessageAdapter(configuration, "{prefix}<red>You cannot use this command on yourself.", "messages", "player", "target-same-player"));

                    action.addKey(key, Messages.button_cooldown, new YamlMessageAdapter(configuration, "{prefix}<red>You cannot click this button for another</red> <green>{time_left}</green> <red>seconds.</red>", "messages", "player", "gui", "button", "cooldown"));

                    action.addKey(key, Messages.menu_not_found, new YamlMessageAdapter(configuration, "{prefix}<red>The menu {name} was not found, so the action will not be completed!", "messages", "player", "gui", "not-found"));
                }, () -> this.fusion.log(Level.INFO, "Path %s not found in cache.".formatted(path)));
            }
        });*/
    }
}