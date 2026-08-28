package com.ryderbelserion.paper.api.objects.menus.fillers;

import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiBorder;
import com.ryderbelserion.fusion.paper.builders.gui.objects.border.GuiFiller;
import com.ryderbelserion.fusion.paper.builders.gui.objects.border.interfaces.CustomFiller;
import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class ChristmasFiller implements CustomFiller {

    private final ItemStack green = ItemType.GREEN_STAINED_GLASS_PANE.createItemStack(1);
    private final ItemStack red = ItemType.RED_STAINED_GLASS_PANE.createItemStack(1);

    public ChristmasFiller() {
        this.green.setData(DataComponentTypes.CUSTOM_NAME, Component.text(""));
        this.red.setData(DataComponentTypes.CUSTOM_NAME, Component.text(""));
    }

    @Override
    public void fillRemaining(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.REMAINING_SLOTS, this.green, this.red);
    }

    @Override
    public void fillBottom(final GuiFiller guiFiller) {
        guiFiller.fillBottom(this.red);
    }

    @Override
    public void fillRight(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.RIGHT_SIDE, this.green);
    }

    @Override
    public void fillLeft(final GuiFiller guiFiller) {
        guiFiller.fill(GuiBorder.LEFT_SIDE, this.red);
    }

    @Override
    public void fillBoth(final GuiFiller guiFiller) {
        this.fillRight(guiFiller);
        this.fillLeft(guiFiller);
    }

    @Override
    public void fillTop(final GuiFiller guiFiller) {
        guiFiller.fillTop(this.green);
    }
}