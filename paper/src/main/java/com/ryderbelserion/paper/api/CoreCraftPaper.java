package com.ryderbelserion.paper.api;

import com.ryderbelserion.common.CoreCraftPlugin;
import com.ryderbelserion.common.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.common.api.registry.AbstractUserRegistry;
import com.ryderbelserion.common.configs.ConfigManager;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import java.nio.file.Path;
import java.util.UUID;

public final class CoreCraftPaper extends CoreCraftPlugin {


    public CoreCraftPaper(Path path) {
        super(path);
    }

    @Override
    public AbstractUserRegistry getUserRegistry() {
        return null;
    }

    @Override
    public ConfigManager getConfigManager() {
        return null;
    }

    @Override
    public AbstractSenderAdapter getSenderAdapter(UUID uuid) {
        return null;
    }

    @Override
    public AbstractSenderAdapter getConsoleAdapter() {
        return null;
    }

    @Override
    public boolean hasPermission(String permission, Object sender) {
        return false;
    }

    @Override
    public FusionKyori getFusion() {
        return null;
    }

    @Override
    public void loadMessages() {

    }

    @Override
    public void init() {

    }

    @Override
    public void reload() {

    }

    @Override
    public void post() {

    }

    @Override
    public void shutdown() {

    }
}