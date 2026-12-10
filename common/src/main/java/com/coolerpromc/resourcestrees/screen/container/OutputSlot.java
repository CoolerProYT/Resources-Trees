package com.coolerpromc.resourcestrees.screen.container;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class OutputSlot extends Slot {
    public OutputSlot(Container container, int index, int xPosition, int yPosition) {
        super(container, index, xPosition, yPosition, Slot.Section.RESULT);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }
}
