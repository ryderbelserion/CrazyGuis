package com.ryderbelserion.paper.api.objects.menus.fillers;

import io.papermc.paper.datacomponent.DataComponentTypes;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiBorder;
import com.ryderbelserion.fusion.paper.builders.gui.objects.border.GuiFiller;
import com.ryderbelserion.fusion.paper.builders.gui.objects.border.interfaces.CustomFiller;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class HalloweenFilter implements CustomFiller {

    private final ItemStack orange = ItemType.ORANGE_STAINED_GLASS_PANE.createItemStack(1);
    private final ItemStack black = ItemType.BLACK_STAINED_GLASS_PANE.createItemStack(1);

    public HalloweenFilter() {
        this.orange.setData(DataComponentTypes.CUSTOM_NAME, Component.text(""));
        this.black.setData(DataComponentTypes.CUSTOM_NAME, Component.text(""));
    }

    @Override
    public void fillRemaining(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.REMAINING_SLOTS, this.orange, this.black);
    }

    @Override
    public void fillBottom(final GuiFiller guiFiller) {
        guiFiller.fillBottom(this.black);
    }

    @Override
    public void fillRight(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.RIGHT_SIDE, this.orange);
    }

    @Override
    public void fillLeft(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.LEFT_SIDE, this.black);
    }

    @Override
    public void fillBoth(final GuiFiller guiFiller) {
        this.fillRight(guiFiller);
        this.fillLeft(guiFiller);
    }

    @Override
    public void fillTop(final GuiFiller guiFiller) {
        guiFiller.fillTop(this.orange);
    }
}