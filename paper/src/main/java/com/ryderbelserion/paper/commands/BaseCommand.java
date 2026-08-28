package com.ryderbelserion.paper.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.paper.builders.commands.context.PaperCommandContext;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiBorder;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiState;
import com.ryderbelserion.fusion.paper.builders.gui.objects.border.GuiFiller;
import com.ryderbelserion.fusion.paper.builders.gui.types.simple.SimpleGui;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import com.ryderbelserion.common.constants.Messages;
import com.ryderbelserion.paper.api.CoreCraftCommand;
import com.ryderbelserion.paper.api.objects.Clock;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;
import org.jspecify.annotations.NullMarked;
import java.util.*;

@NullMarked
public final class BaseCommand extends CoreCraftCommand {

    private final Map<UUID, Clock> cooldown = new HashMap<>();

    @Override
    public void run(final PaperCommandContext context) {
        if (!context.isPlayer()) {
            this.adapter.sendMessage(context.getSender(), Messages.must_be_player);

            return;
        }

        final SimpleGui gui = SimpleGui.gui(
                this.instance,
                "<red>Plugin Management",
                3
        );

        final Player player = context.getPlayer();
        final UUID uuid = player.getUniqueId();

        gui.addState(GuiState.block_all_interactions);

        gui.addSlotAction(13, ItemType.ENDER_CHEST.createItemStack(1), _ -> {
            if (this.cooldown.containsKey(uuid)) {
                final Clock clock = this.cooldown.get(uuid);
                final int time = clock.getTimeLeft();

                this.adapter.sendMessage(player, Messages.button_cooldown, Map.of(
                        "{time_left}", String.valueOf(time)
                ));

                if (time < 1) {
                    this.cooldown.remove(uuid);
                }

                return;
            }

            this.platform.reload();

            this.adapter.sendMessage(player, Messages.reload_plugin);

            this.cooldown.put(uuid, new Clock(this.instance, 3).schedule());
        });

        final Calendar calendar = Calendar.getInstance();

        final int month = calendar.get(Calendar.MONTH);

        final GuiFiller guiFiller = gui.getFiller();

        switch (month) {
            case 12 -> this.guiManager.getFiller("christmas").ifPresent(custom -> custom.fillRemaining(guiFiller));
            case 10 -> this.guiManager.getFiller("halloween").ifPresent(custom -> custom.fillRemaining(guiFiller));
            default -> guiFiller.fill(GuiBorder.REMAINING_SLOTS, ItemType.BLACK_STAINED_GLASS_PANE.createItemStack());
        }

        gui.open(player);
    }

    @Override
    public LiteralCommandNode<CommandSourceStack> literal() {
        return Commands.literal("cg").executes(context -> {
            run(new PaperCommandContext(context));

            return Command.SINGLE_SUCCESS;
        }).requires(this::requirement).build();
    }

    @Override
    public List<PermissionContext> getPermissions() {
        return List.of(
                new PermissionContext(
                        "crazyguis.use",
                        "Allows you to use /cg"
                )
        );
    }

    @Override
    public boolean requirement(final CommandSourceStack context) {
        return context.getSender().hasPermission(getPermissions().getFirst().getPermission());
    }
}