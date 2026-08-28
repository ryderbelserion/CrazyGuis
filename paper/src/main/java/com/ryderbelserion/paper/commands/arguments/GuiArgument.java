package com.ryderbelserion.paper.commands.arguments;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.CoreCraftPaper;
import com.ryderbelserion.paper.api.objects.menus.CustomMenu;
import com.ryderbelserion.paper.api.registry.items.MenuRegistry;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import io.papermc.paper.command.brigadier.argument.CustomArgumentType;
import org.jspecify.annotations.NullMarked;
import java.util.concurrent.CompletableFuture;

@NullMarked
public final class GuiArgument implements CustomArgumentType.Converted<CustomMenu, String> {

    private final CrazyGuis plugin = CrazyGuis.getPlugin();

    private final FusionPaper fusion = this.plugin.getFusion();

    private final CoreCraftPaper platform = this.plugin.getPlatform();

    private final MenuRegistry menuRegistry = this.platform.getMenuRegistry();

    @Override
    public CustomMenu convert(final String nativeType) {
        return this.menuRegistry.getCustomMenuDirectly(nativeType);
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        this.menuRegistry.getCustomMenus().forEach((name, menu) -> builder.suggest(name, MessageComponentSerializer.message().serialize(this.fusion.asComponent(menu.getTitle()))));

        return builder.buildFuture();
    }

    @Override
    public ArgumentType<String> getNativeType() {
        return StringArgumentType.word();
    }
}