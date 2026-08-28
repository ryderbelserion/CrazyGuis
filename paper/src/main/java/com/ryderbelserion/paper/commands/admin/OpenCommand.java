package com.ryderbelserion.paper.commands.admin;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.kyori.permissions.enums.PermissionType;
import com.ryderbelserion.fusion.paper.builders.commands.context.PaperCommandContext;
import com.ryderbelserion.paper.api.CoreCraftCommand;
import com.ryderbelserion.paper.api.objects.menus.CustomMenu;
import com.ryderbelserion.paper.commands.arguments.GuiArgument;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import java.util.List;
import java.util.Optional;
import static io.papermc.paper.command.brigadier.Commands.argument;

@NullMarked
public final class OpenCommand extends CoreCraftCommand {

    @Override
    public void run(final PaperCommandContext context) {
        final CommandContext<CommandSourceStack> source = context.getContext();

        Optional.of(source.getArgument("player", Player.class)).ifPresent(target -> Optional.of(source.getArgument("menu", CustomMenu.class)).ifPresent(menu -> menu.build(target)));
    }

    @Override
    public LiteralCommandNode<CommandSourceStack> literal() {
        final LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal("open").requires(this::requirement);

        final RequiredArgumentBuilder<CommandSourceStack, PlayerSelectorArgumentResolver> arg1 = argument("player", ArgumentTypes.player());

        final RequiredArgumentBuilder<CommandSourceStack, CustomMenu> arg2 = argument("menu", new GuiArgument()).executes(context -> {
            run(new PaperCommandContext(context));

            return Command.SINGLE_SUCCESS;
        });

        return root.then(arg1.then(arg2)).build();
    }

    @Override
    public List<PermissionContext> getPermissions() {
        return List.of(
                new PermissionContext(
                        "crazyguis.open",
                        "Opens a menu for a player!",
                        PermissionType.OP
                )
        );
    }

    @Override
    public boolean requirement(final CommandSourceStack context) {
        return context.getSender().hasPermission(getPermissions().getFirst().getPermission());
    }
}