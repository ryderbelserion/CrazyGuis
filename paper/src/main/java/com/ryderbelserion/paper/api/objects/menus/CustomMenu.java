package com.ryderbelserion.paper.api.objects.menus;

import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.builders.folia.FoliaScheduler;
import com.ryderbelserion.fusion.paper.builders.folia.Scheduler;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiBorder;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiState;
import com.ryderbelserion.fusion.paper.builders.gui.types.simple.SimpleGui;
import com.ryderbelserion.fusion.paper.builders.items.ItemBuilder;
import com.ryderbelserion.common.configs.ConfigManager;
import com.ryderbelserion.common.configs.types.BasicConfig;
import com.ryderbelserion.paper.api.CoreCraftPaper;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.enums.ItemKeys;
import com.ryderbelserion.paper.api.utils.ItemUtils;
import org.bukkit.Server;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("FieldCanBeLocal")
@NullMarked
public final class CustomMenu {

    private final CrazyGuis plugin = JavaPlugin.getPlugin(CrazyGuis.class);

    private final CoreCraftPaper platform = this.plugin.getPlatform();

    private final ConfigManager configManager = this.platform.getConfigManager();

    private final FusionPaper fusion = this.platform.getFusion();

    private final Server server = this.plugin.getServer();

    private final String fileName;

    private final String title;
    private final int rows;

    private final boolean isFillerEnabled;
    private final ItemBuilder fillerItem;

    private final List<CustomButton> buttons = new ArrayList<>();

    private final SimpleGui gui;

    public CustomMenu(final CommentedConfigurationNode configuration, final String fileName) {
        this.fileName = fileName;

        this.title = configuration.node("title").getString("");
        this.rows = configuration.node("rows").getInt(6);

        this.isFillerEnabled = configuration.node("filler", "toggle").getBoolean(false);
        this.fillerItem = ItemUtils.getBuilder(configuration.node("filler"));

        configuration.node("buttons").childrenMap().forEach((_, child) -> this.buttons.add(new CustomButton(child)));

        this.gui = SimpleGui.gui(this.plugin, this.title, this.rows).addState(GuiState.block_all_interactions);
    }

    public void build(final Player player) {
        final BasicConfig config = this.configManager.getConfig();

        final String prefix = config.getPrefix();

        if (this.isFillerEnabled) {
            this.gui.getFiller().fill(GuiBorder.REMAINING_SLOTS, this.fillerItem.asItemStack(player));
        }

        final Map<String, String> placeholders = new HashMap<>();

        final String name = player.getName();

        placeholders.putIfAbsent("{player}", name);

        this.gui.setTitle(player, this.gui.getTitle(), placeholders);

        placeholders.putIfAbsent("{prefix}", prefix);

        this.buttons.forEach(button -> {
            final ItemBuilder itemBuilder = button.getItemBuilder();

            itemBuilder.addPlaceholder("{player}", name);

            placeholders.forEach(itemBuilder::addPlaceholder);

            if (itemBuilder.hasKey(ItemKeys.player_item.getNamespacedKey())) {
                itemBuilder.asSkullBuilder().withName(name).build();

                itemBuilder.removePersistentKey(ItemKeys.player_item.getNamespacedKey());
            }

            this.gui.addSlotAction(button.getSlot(), itemBuilder.asItemStack(player), event -> {
                if (!(event.getWhoClicked() instanceof Player)) return;

                new FoliaScheduler(this.plugin, Scheduler.global_scheduler) {
                    @Override
                    public void run() {
                        final CommandSender sender = server.getConsoleSender();

                        button.getCommands().forEach(command -> server.dispatchCommand(sender, fusion.replacePlaceholders(command, placeholders)));
                    }
                }.runNow();

                button.getMessages().forEach(message -> player.sendMessage(this.fusion.asComponent(player, message, placeholders, List.of())));

                button.executeSound(player);

                button.sendServer(player);
            });
        });

        this.gui.open(player);
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getTitle() {
        return this.title;
    }
}