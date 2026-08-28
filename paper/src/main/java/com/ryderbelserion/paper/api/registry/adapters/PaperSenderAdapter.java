package com.ryderbelserion.paper.api.registry.adapters;

import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.common.CoreCraftPlugin;
import com.ryderbelserion.common.api.adapters.sender.ISenderAdapter;
import com.ryderbelserion.common.configs.ConfigManager;
import com.ryderbelserion.common.configs.types.BasicConfig;
import com.ryderbelserion.paper.api.CoreCraftPaper;
import com.ryderbelserion.paper.api.registry.PaperUserRegistry;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@NullMarked
public final class PaperSenderAdapter extends ISenderAdapter<Component, CommandSender> {

    private final MessageRegistry messageRegistry;
    private final PaperUserRegistry userRegistry;
    private final ConfigManager configManager;
    private final FusionPaper fusion;

    public PaperSenderAdapter(final CoreCraftPaper platform) {
        super();

        this.configManager = platform.getConfigManager();
        this.userRegistry = platform.getUserRegistry();

        this.fusion = platform.getFusion();
        this.messageRegistry = this.fusion.getMessageRegistry();
    }

    @Override
    public UUID getUniqueId(final CommandSender sender) {
        if (sender instanceof Player player) {
            return player.getUniqueId();
        }

        return CoreCraftPlugin.CONSOLE_UUID;
    }

    @Override
    public String getName(final CommandSender sender) {
        if (sender instanceof Player player) {
            return player.getName();
        }

        return CoreCraftPlugin.CONSOLE_NAME;
    }

    @Override
    public void sendMessage(final CommandSender sender, final FusionKey id, final Map<String, String> placeholders) {
        final Component component = getComponent(sender, id, placeholders);

        if (component.equals(Component.empty())) {
            return;
        }

        sender.sendMessage(component);
    }

    @Override
    public Component getComponent(final CommandSender sender, final FusionKey id, final Map<String, String> placeholders) {
        final Map<String, String> map = new HashMap<>(placeholders);

        final BasicConfig configuration = this.configManager.getConfig();

        final String prefix = configuration.getPrefix();

        if (!prefix.isEmpty()) {
            map.putIfAbsent("{prefix}", prefix);
        }

        final AtomicReference<String> reference = new AtomicReference<>("");

        if (!(sender instanceof Player player)) {
            this.messageRegistry.getMessage(id).ifPresent(value -> reference.set(value.getValue()));

            return this.fusion.asComponent(sender, reference.get(), map, List.of());
        }

        final Optional<PaperUserAdapter> optional = this.userRegistry.getUser(player.getUniqueId());

        if (optional.isEmpty()) {
            this.messageRegistry.getMessage(id).ifPresent(value -> reference.set(value.getValue()));

            return this.fusion.asComponent(player, reference.get(), map, List.of());
        }

        final PaperUserAdapter user = optional.get();

        this.messageRegistry.getMessageByLocale(user.getLocaleKey(), id).ifPresent(value -> reference.set(value.getValue()));

        return this.fusion.asComponent(player, reference.get(), map, List.of());
    }

    @Override
    public boolean isConsole(final CommandSender sender) {
        return sender instanceof ConsoleCommandSender;
    }
}