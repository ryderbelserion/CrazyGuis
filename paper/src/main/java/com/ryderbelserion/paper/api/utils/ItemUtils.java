package com.ryderbelserion.paper.api.utils;

import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.ryderbelserion.fusion.paper.builders.items.ItemBuilder;
import com.ryderbelserion.fusion.paper.builders.items.types.SkullBuilder;
import com.ryderbelserion.paper.api.enums.ItemKeys;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import java.util.ArrayList;
import java.util.List;

public class ItemUtils {

    public static ItemBuilder getBuilder(final CommentedConfigurationNode child) {
        final ItemBuilder itemBuilder = ItemBuilder.from(child.node("type").getString("stone"));

        final String itemName = child.node("name").getString("");

        final List<String> lore = new ArrayList<>();

        try {
            final List<String> itemLore = child.node("lore").getList(String.class);

            if (itemLore != null) {
                lore.addAll(itemLore);
            }
        } catch (final SerializationException ignored) {}

        itemBuilder.withDisplayName(itemName).withDisplayLore(lore).setAmount(child.node("amount").getInt(1));

        if (child.hasChild("settings", "item-model")) {
            final String namespace = child.node("settings", "item-model", "namespace").getString("");
            final String id = child.node("settings", "item-model", "id").getString("");

            itemBuilder.asCustomBuilder().setItemModel(namespace, id).build();
        }

        if (child.hasChild("settings", "skull") && itemBuilder.isPlayerHead()) {
            final SkullBuilder builder = itemBuilder.asSkullBuilder();

            if (child.hasChild("settings", "skull", "hdb")) { // this must go after
                builder.withSkull(child.node("settings", "skull", "hdb").getString(""));
            }

            if (child.hasChild("settings", "skull", "player")) {
                final String player = child.node("settings", "skull", "player").getString("");

                if (!player.equalsIgnoreCase("{player}")) { // if the config option is not {player}, It is unique.
                    builder.withName(player).build();
                } else { // If the config option is {player}, add a tag for later, so we know that the person we want displayed is the player getting the item.
                    builder.setPersistentBoolean(ItemKeys.player_item.getNamespacedKey(), true);
                }
            }

            if (child.hasChild("settings", "skull", "texture")) {
                builder.withUrl(child.node("settings", "skull", "texture").getString("")).build();
            }
        }

        child.node("settings", "enchantments").childrenMap().keySet().stream().map(Object::toString).forEach(enchantment -> itemBuilder.addEnchantment(enchantment, child.node("settings", "enchantments", enchantment).getInt(1)));

        switch (child.node("settings", "glowing").getString("none").toLowerCase()) {
            case "add_glow" -> itemBuilder.addEnchantGlint();
            case "remove_glow" -> itemBuilder.removeEnchantGlint();
            case "none" -> {}
        }

        itemBuilder.setTrim(child.node("settings", "trim", "pattern").getString(""), child.node("settings", "trim", "material").getString(""));

        itemBuilder.setItemDamage(child.node("settings", "item-damage").getInt(-1));

        if (child.node("settings", "hide-tool-tip").getBoolean(false)) {
            itemBuilder.hideToolTip();
        }

        try {
            final CommentedConfigurationNode node = child.node("settings", "hidden-components");

            final List<String> components = node.getList(String.class);

            if (components != null) {
                itemBuilder.hideComponents(components);
            }
        } catch (final SerializationException exception) {
            throw new FusionException("Failed to serialize " + child.node("hidden-components").path(), exception);
        }

        return itemBuilder;
    }
}