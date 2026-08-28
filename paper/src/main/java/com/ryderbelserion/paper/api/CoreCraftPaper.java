package com.ryderbelserion.paper.api;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.builders.gui.GuiManager;
import com.ryderbelserion.paper.commands.admin.OpenCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import com.ryderbelserion.common.CoreCraftPlugin;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.registry.PaperContextRegistry;
import com.ryderbelserion.paper.api.registry.PaperUserRegistry;
import com.ryderbelserion.paper.api.registry.adapters.PaperSenderAdapter;
import com.ryderbelserion.paper.api.registry.items.MenuRegistry;
import com.ryderbelserion.paper.commands.BaseCommand;
import com.ryderbelserion.paper.commands.admin.ReloadCommand;
import com.ryderbelserion.paper.api.objects.menus.fillers.ChristmasFiller;
import com.ryderbelserion.paper.api.objects.menus.fillers.HalloweenFilter;
import com.ryderbelserion.paper.listeners.CacheListener;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import java.util.ArrayList;
import java.util.List;

public final class CoreCraftPaper extends CoreCraftPlugin {

    private final CrazyGuis plugin = CrazyGuis.getPlugin();
    private final Server server = this.plugin.getServer();
    private final FusionPaper fusion;

    private PaperContextRegistry contextRegistry;
    private PaperSenderAdapter userAdapter;
    private PaperUserRegistry userRegistry;

    private MenuRegistry menuRegistry;
    private GuiManager guiManager;

    public CoreCraftPaper(final CrazyGuis plugin) {
        super(this.fusion = new FusionPaper(plugin));
    }

    @Override
    public void init() {
        super.init();

        this.contextRegistry = new PaperContextRegistry();

        this.userRegistry = new PaperUserRegistry();
        this.userRegistry.init();

        this.userAdapter = new PaperSenderAdapter(this);

        this.guiManager = this.fusion.getGuiManager();

        this.guiManager.addCustomFiller("christmas", new ChristmasFiller());
        this.guiManager.addCustomFiller("halloween", new HalloweenFilter());

        post();
    }

    @Override
    public void post() {
        super.post();

        this.server.getMessenger().registerOutgoingPluginChannel(this.plugin, "BungeeCord");

        final PluginManager pluginManager = this.server.getPluginManager();

        final LifecycleEventManager<Plugin> eventManager = this.plugin.getLifecycleManager();

        // Register commands.
        eventManager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            LiteralArgumentBuilder<CommandSourceStack> root = new BaseCommand().registerPermissions().literal().createBuilder();

            List.of(
                    new ReloadCommand(),
                    new OpenCommand()
            ).forEach(command -> root.then(command.registerPermissions().literal()));

            event.registrar().register(root.build(), "The base command for CoreCraft");
        });

        this.menuRegistry = new MenuRegistry();
        this.menuRegistry.load();

        final List<Listener> events = new ArrayList<>(List.of(
                new CacheListener()
        ));

        events.forEach(listener -> pluginManager.registerEvents(listener, this.plugin));
    }

    @Override
    public void reload() {
        super.reload();

        this.menuRegistry.load();
    }

    @Override
    public void shutdown() {
        this.server.getGlobalRegionScheduler().cancelTasks(this.plugin);
        this.server.getAsyncScheduler().cancelTasks(this.plugin);
    }

    @Override
    public PaperContextRegistry getContextRegistry() {
        return this.contextRegistry;
    }

    @Override
    public PaperSenderAdapter getSenderAdapter() {
        return this.userAdapter;
    }

    @Override
    public PaperUserRegistry getUserRegistry() {
        return this.userRegistry;
    }

    @Override
    public FusionPaper getFusion() {
        return this.fusion;
    }

    public MenuRegistry getMenuRegistry() {
        return this.menuRegistry;
    }

    public GuiManager getGuiManager() {
        return this.guiManager;
    }
}