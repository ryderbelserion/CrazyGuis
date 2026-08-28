package com.ryderbelserion.paper;

import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.paper.api.CoreCraftPaper;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;

public class CrazyGuis extends JavaPlugin {

    public static CrazyGuis getPlugin() {
        return JavaPlugin.getPlugin(CrazyGuis.class);
    }

    private CoreCraftPaper platform;

    @Override
    public void onEnable() {
        this.platform = new CoreCraftPaper(this);
        this.platform.init();
    }

    @Override
    public void onDisable() {
        if (this.platform != null) {
            this.platform.shutdown();
        }
    }

    public @NonNull final CoreCraftPaper getPlatform() {
        return this.platform;
    }

    public @NonNull final FusionPaper getFusion() {
        return this.platform.getFusion();
    }
}