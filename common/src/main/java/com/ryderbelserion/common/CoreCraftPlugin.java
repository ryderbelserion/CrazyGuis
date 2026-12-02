package com.ryderbelserion.common;

import com.ryderbelserion.common.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.common.api.registry.AbstractUserRegistry;
import com.ryderbelserion.common.configs.ConfigManager;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.kyori.api.mods.ModRegistry;
import org.jetbrains.annotations.ApiStatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class CoreCraftPlugin<C, S, A extends AbstractSenderAdapter<C, S>, F extends FusionKyori<S>> {

    public static final UUID CONSOLE_UUID = new UUID(0, 0);
    public static final String CONSOLE_NAME = "Console";
    public static final String namespace = "crazyguis";

    public static final FusionKey default_locale = FusionKey.key(namespace, "default");

    protected final ModRegistry modRegistry;
    protected final FileManager fileManager;
    protected final Path path;
    protected final F fusion;

    public CoreCraftPlugin(final F fusion) {
        this.path = fusion.getDataPath();
        this.fileManager = fusion.getFileManager();
        this.modRegistry = fusion.getModRegistry();
        this.fusion = fusion;
    }

    public abstract AbstractUserRegistry<C, S, A, F> getUserRegistry();

    public abstract ConfigManager getConfigManager();

    public abstract A getSenderAdapter(final UUID uuid);

    public abstract A getConsoleAdapter();

    public abstract boolean hasPermission(final String permission, final S sender);

    public abstract void loadMessages();

    @ApiStatus.Internal
    public abstract F getFusion();

    public void init() {
        try {
            Files.createDirectories(this.path);
        } catch (final IOException ignored) {}

        this.fileManager.addFolder(this.path.resolve("locale"), FileType.YAML)
                .addFolder(this.path.resolve("items"), FileType.YAML)
                .addFolder(this.path.resolve("menus"), FileType.YAML);

        final List<String> files = new ArrayList<>(List.of(
                "messages.yml",
                "config.yml"
        ));

        files.forEach(file -> this.fileManager.addFile(this.path.resolve(file), FileType.YAML));
    }

    public abstract void reload();

    public abstract void post();

    public abstract void shutdown();

    public Path getDataPath() {
        return this.path;
    }
}