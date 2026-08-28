package com.ryderbelserion.paper.commands.admin;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.kyori.permissions.enums.PermissionType;
import com.ryderbelserion.fusion.paper.builders.commands.context.PaperCommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import com.ryderbelserion.common.constants.Messages;
import com.ryderbelserion.paper.api.CoreCraftCommand;
import org.jspecify.annotations.NullMarked;
import java.util.List;

@NullMarked
public final class ReloadCommand extends CoreCraftCommand {

    @Override
    public void run(final PaperCommandContext context) {
        this.platform.reload();

        this.adapter.sendMessage(context.getSender(), Messages.reload_plugin);
    }

    @Override
    public LiteralCommandNode<CommandSourceStack> literal() {
        return Commands.literal("reload").requires(this::requirement)
                .executes(context -> {
                    run(new PaperCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                }).build();
    }

    @Override
    public List<PermissionContext> getPermissions() {
        return List.of(
                new PermissionContext(
                        "crazyguis.reload",
                        "Reloads the plugin!",
                        PermissionType.OP
                )
        );
    }

    @Override
    public boolean requirement(final CommandSourceStack context) {
        return context.getSender().hasPermission(getPermissions().getFirst().getPermission());
    }
}