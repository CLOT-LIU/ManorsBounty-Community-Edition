package com.besson.manors_bounty.procedures;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ProfilesSlot18To35Procedure {
    public static void execute(Entity entity) {
        if (entity == null || !(entity instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        ArrayList<ItemStack> items = new ArrayList<ItemStack>();
        for (int i = 18; i <= 35; ++i) {
            Slot slot = player.containerMenu.getSlot(i);
            ItemStack stack2 = slot.getItem();
            if (stack2.isEmpty()) continue;
            items.add(stack2.copy());
        }
        List itemOrder = BuiltInRegistries.ITEM.stream().collect(Collectors.toList());
        items.sort(Comparator.comparing(stack -> {
            Item item = stack.getItem();
            int index = itemOrder.indexOf(item);
            return index == -1 ? Integer.MAX_VALUE : index;
        }));
        ArrayList<ItemStack> mergedItems = new ArrayList<ItemStack>();
        for (ItemStack stack3 : items) {
            boolean merged = false;
            for (ItemStack mergedStack : mergedItems) {
                if (!ItemStack.isSameItemSameTags((ItemStack)stack3, (ItemStack)mergedStack) || mergedStack.getCount() >= mergedStack.getMaxStackSize()) continue;
                int spaceLeft = mergedStack.getMaxStackSize() - mergedStack.getCount();
                int toAdd = Math.min(stack3.getCount(), spaceLeft);
                mergedStack.grow(toAdd);
                stack3.shrink(toAdd);
                if (!stack3.isEmpty()) continue;
                merged = true;
                break;
            }
            if (merged || stack3.isEmpty()) continue;
            mergedItems.add(stack3.copy());
        }
        for (int i = 18; i <= 35; ++i) {
            Slot slot = player.containerMenu.getSlot(i);
            slot.set(ItemStack.EMPTY);
        }
        int slotIndex = 18;
        for (ItemStack stack4 : mergedItems) {
            while (!stack4.isEmpty() && slotIndex <= 35) {
                Slot slot = player.containerMenu.getSlot(slotIndex);
                int toPlace = Math.min(stack4.getCount(), stack4.getMaxStackSize());
                ItemStack toPlaceStack = stack4.copy();
                toPlaceStack.setCount(toPlace);
                slot.set(toPlaceStack);
                stack4.shrink(toPlace);
                ++slotIndex;
            }
        }
    }
}

