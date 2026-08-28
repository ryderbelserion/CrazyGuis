package com.ryderbelserion.common.configs.types;

import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

@NullMarked
public final class BasicConfig {

    private final String prefix;

    public BasicConfig(final CommentedConfigurationNode configuration) {
        final CommentedConfigurationNode root = configuration.node("root");

        this.prefix = root.node("prefix").getString("<dark_gray>[<red>Simple<white>Guis<dark_gray>] <reset>");
    }

    public String getPrefix() {
        return this.prefix;
    }
}