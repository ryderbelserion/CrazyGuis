package com.ryderbelserion.common.api;

import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.enums.files.enums.FileAction;
import com.ryderbelserion.fusion.api.enums.files.enums.FileType;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.ryderbelserion.fusion.core.files.FileManager;
import com.ryderbelserion.fusion.core.files.types.configurate.JsonCustomFile;
import com.ryderbelserion.fusion.core.files.types.configurate.YamlCustomFile;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.spongepowered.configurate.BasicConfigurationNode;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;
import java.util.Optional;

@NullMarked
public enum FileKeys {

    messages("messages.yml"),
    config("config.yml");

    private final FusionKyori fusion = (FusionKyori) FusionProvider.api();
    private final FileManager fileManager = this.fusion.getFileManager();

    private final Path path = this.fusion.getDataPath();

    private final Path location;

    FileKeys(final String fileName, final String module, final String folder) {
        this.location = this.path.resolve(module).resolve(folder).resolve(fileName);
    }

    FileKeys(final String name) {
        this.location = this.path.resolve(name);
    }

    public final BasicConfigurationNode getJsonConfig() {
        return getJsonCustomFile().getConfiguration();
    }

    public JsonCustomFile getJsonCustomFile() {
        final Optional<JsonCustomFile> customFile = this.fileManager.getJsonFile(this.location);

        if (customFile.isEmpty()) {
            throw new FusionException("Could not find custom file for " + this.location);
        }

        return customFile.get();
    }

    public final CommentedConfigurationNode getYamlConfig() {
        return getYamlCustomFile().getConfiguration();
    }

    public final YamlCustomFile getYamlCustomFile() {
        final Optional<YamlCustomFile> customFile = this.fileManager.getYamlFile(this.location);

        if (customFile.isEmpty()) {
            throw new FusionException("Could not find custom file for " + this.location);
        }

        return customFile.get();
    }

    public void addFile() {
        this.fileManager.addFile(this.location, FileType.YAML, action -> action.addAction(FileAction.ALREADY_EXTRACTED));
    }

    public final Path getPath() {
        return this.location;
    }
}