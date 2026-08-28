package com.ryderbelserion.paper.api.enums;

import com.ryderbelserion.paper.CrazyGuis;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

public enum ItemKeys {

    basic_item("basic_item", PersistentDataType.STRING),
    player_item("player_item", PersistentDataType.BOOLEAN);

    private final CrazyGuis plugin = CrazyGuis.getPlugin();

    private final String pluginName = this.plugin.getName().toLowerCase();

    private final String NamespacedKey;
    private final PersistentDataType type;

    ItemKeys(final String NamespacedKey, final PersistentDataType type) {
        this.NamespacedKey = NamespacedKey;
        this.type = type;
    }

    public final NamespacedKey getNamespacedKey() {
        return new NamespacedKey(this.plugin, this.pluginName + "_" + this.NamespacedKey);
    }

    public final PersistentDataType getType() {
        return this.type;
    }
}