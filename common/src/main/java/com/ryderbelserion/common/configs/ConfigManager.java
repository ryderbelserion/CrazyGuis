package com.ryderbelserion.common.configs;

import com.ryderbelserion.common.api.FileKeys;
import com.ryderbelserion.common.configs.types.BasicConfig;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ConfigManager {

    private BasicConfig config;

    public void init() {
        final CommentedConfigurationNode configuration = FileKeys.config.getYamlConfig();

        this.config = new BasicConfig(configuration);
    }

    public final BasicConfig getConfig() {
        return this.config;
    }
}