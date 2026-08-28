package com.ryderbelserion.common;

import com.ryderbelserion.fusion.api.enums.files.enums.FileType;
import com.ryderbelserion.fusion.core.files.FileManager;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.common.api.adapters.sender.ISenderAdapter;
import com.ryderbelserion.common.api.registry.MessageImpl;
import com.ryderbelserion.common.api.registry.interfaces.IContextRegistry;
import com.ryderbelserion.common.api.registry.interfaces.IUserRegistry;
import com.ryderbelserion.common.configs.ConfigManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class CoreCraftPlugin {

    public static final UUID CONSOLE_UUID = new UUID(0, 0);
    public static final String CONSOLE_NAME = "Console";
    public static final String namespace = "crazyguis";

    private final FileManager fileManager;
    private final FusionKyori fusion;
    private final Path dataPath;

    private ConfigManager configManager;

    public CoreCraftPlugin(final FusionKyori fusion) {
        this.fileManager = fusion.getFileManager();
        this.dataPath = fusion.getDataPath();
        this.fusion = fusion;
    }

    public abstract IContextRegistry getContextRegistry();

    public abstract IUserRegistry getUserRegistry();

    public abstract ISenderAdapter getSenderAdapter();

    public abstract FusionKyori getFusion();

    protected MessageImpl messageImpl;

    public void init() {
        this.fusion.init();

        try {
            Files.createDirectories(this.dataPath);
        } catch (final IOException ignored) {}

        this.fileManager.addFolder(this.dataPath.resolve("locale"), FileType.YAML)
                .addFolder(this.dataPath.resolve("items"), FileType.YAML)
                .addFolder(this.dataPath.resolve("menus"), FileType.YAML);

        final List<String> files = new ArrayList<>(List.of(
                "messages.yml",
                "config.yml"
        ));

        files.forEach(file -> this.fileManager.addFile(this.dataPath.resolve(file), FileType.YAML));

        this.messageImpl = new MessageImpl(this);
        this.messageImpl.init();

        this.configManager = new ConfigManager();
        this.configManager.init();
    }

    public void post() {

    }

    public void reload() {
        this.fileManager.refresh(false).addFolder(this.dataPath.resolve("items"), FileType.YAML)
                .addFolder(this.dataPath.resolve("menus"), FileType.YAML)
                .addFolder(this.dataPath.resolve("locale"), FileType.YAML);

        this.fusion.reload();

        this.messageImpl.reload();

        this.configManager.init();
    }

    public void shutdown() {

    }

    public final ConfigManager getConfigManager() {
        return this.configManager;
    }
}