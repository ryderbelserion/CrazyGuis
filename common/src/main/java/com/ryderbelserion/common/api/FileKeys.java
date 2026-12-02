package com.ryderbelserion.common.api;

import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.enums.FileAction;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@NullMarked
public enum FileKeys {

    messages("messages.yml", FileType.YAML),
    config("config.yml", FileType.YAML);

    private final FusionKyori fusion = (FusionKyori) FusionProvider.api();

    private final Path dataPath = this.fusion.getDataPath();

    private final FileManager fileManager = this.fusion.getFileManager();

    private final FileType fileType;
    private final String name;
    private final Path path;

    FileKeys(final String path, final FileType fileType) {
        this.path = this.dataPath.resolve(this.name = path);
        this.fileType = fileType;
    }

    FileKeys(final String path, final String folder, final FileType fileType) {
        this.path = this.dataPath.resolve(folder).resolve(this.name = path);
        this.fileType = fileType;
    }

    public final com.ryderbelserion.fusion.files.types.YamlCustomFile getYamlCustomFile() {
        final Optional<com.ryderbelserion.fusion.files.types.YamlCustomFile> customFile = this.fileManager.getYamlFile(this.path);

        if (customFile.isEmpty()) {
            throw new FusionException("Could not find custom file for " + this.path);
        }

        return customFile.get();
    }

    public final CommentedConfigurationNode getConfig() {
        return getYamlCustomFile().getConfig();
    }

    public void saveFile() {
        this.fileManager.saveFile(this.path);
    }

    public void addFile(final List<FileAction> actions) {
        this.fileManager.addFile(this.path, this.fileType, event -> actions.forEach(event::addAction));
    }

    public void addFile() {
        this.fileManager.addFile(this.path, this.fileType);
    }

    public final FileType getFileType() {
        return this.fileType;
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        return this.path;
    }
}