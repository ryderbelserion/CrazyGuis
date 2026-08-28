package com.ryderbelserion.paper.api.registry.items;

import com.ryderbelserion.fusion.core.files.FileManager;
import com.ryderbelserion.fusion.core.files.types.configurate.YamlCustomFile;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.objects.menus.CustomMenu;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;
import java.util.*;

@NullMarked
public final class MenuRegistry {

    private final CrazyGuis plugin = CrazyGuis.getPlugin();

    private final FusionPaper fusion = this.plugin.getFusion();

    private final FileManager fileManager = this.fusion.getFileManager();

    private final Path path = this.plugin.getDataPath();

    private final Map<String, CustomMenu> customMenus = new HashMap<>();

    public void load() {
        this.customMenus.clear();

        final List<Path> files = this.fusion.getFilesByPath(this.path.resolve("menus"), List.of(".yml"));

        for (final Path path : files) {
            final Optional<YamlCustomFile> optional = this.fileManager.getYamlFile(path);

            if (optional.isEmpty()) continue;

            final String fileName = path.getFileName().toString();

            final CustomMenu menu = new CustomMenu(optional.get().getConfiguration(), fileName);

            this.customMenus.put(fileName, menu);
        }
    }

    public Optional<CustomMenu> getCustomMenu(final String name) {
        return Optional.ofNullable(this.customMenus.get(name));
    }

    public CustomMenu getCustomMenuDirectly(final String name) {
        return getCustomMenu(name).orElseThrow();
    }

    public Map<String, CustomMenu> getCustomMenus() {
        return Collections.unmodifiableMap(this.customMenus);
    }
}