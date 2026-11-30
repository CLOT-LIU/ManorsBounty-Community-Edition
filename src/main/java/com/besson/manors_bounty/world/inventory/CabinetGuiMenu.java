package com.besson.manors_bounty.world.inventory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import com.besson.manors_bounty.init.ManorsBountyModMenus;
import com.besson.manors_bounty.procedures.IronTrapdoorStoreBlockCloseProcedure;
import com.besson.manors_bounty.procedures.IronTrapdoorStoreBlockOpenProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;

public class CabinetGuiMenu
extends AbstractContainerMenu
implements Supplier<Map<Integer, Slot>> {
    public static final HashMap<String, Object> guistate = new HashMap();
    public final Level world;
    public final Player entity;
    public int x;
    public int y;
    public int z;
    private ContainerLevelAccess access = ContainerLevelAccess.NULL;
    private IItemHandler internal;
    private final Map<Integer, Slot> customSlots = new HashMap<Integer, Slot>();
    private boolean bound = false;
    private Supplier<Boolean> boundItemMatcher = null;
    private Entity boundEntity = null;
    private BlockEntity boundBlockEntity = null;

    public CabinetGuiMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        super((MenuType)ManorsBountyModMenus.CABINET_GUI.get(), id);
        int si;
        this.entity = inv.player;
        this.world = inv.player.level();
        this.internal = new ItemStackHandler(36);
        BlockPos pos = null;
        if (extraData != null) {
            pos = extraData.readBlockPos();
            this.x = pos.getX();
            this.y = pos.getY();
            this.z = pos.getZ();
            this.access = ContainerLevelAccess.create((Level)this.world, (BlockPos)pos);
        }
        if (pos != null) {
            if (extraData.readableBytes() == 1) {
                byte hand = extraData.readByte();
                ItemStack itemstack = hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem();
                this.boundItemMatcher = () -> itemstack == (hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem());
                itemstack.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                    this.internal = capability;
                    this.bound = true;
                });
            } else if (extraData.readableBytes() > 1) {
                extraData.readByte();
                this.boundEntity = this.world.getEntity(extraData.readVarInt());
                if (this.boundEntity != null) {
                    this.boundEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        this.internal = capability;
                        this.bound = true;
                    });
                }
            } else {
                this.boundBlockEntity = this.world.getBlockEntity(pos);
                if (this.boundBlockEntity != null) {
                    this.boundBlockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        this.internal = capability;
                        this.bound = true;
                    });
                }
            }
        }
        this.customSlots.put(0, this.addSlot((Slot)new SlotItemHandler(this.internal, 0, 8, 18)));
        this.customSlots.put(1, this.addSlot((Slot)new SlotItemHandler(this.internal, 1, 26, 18)));
        this.customSlots.put(2, this.addSlot((Slot)new SlotItemHandler(this.internal, 2, 44, 18)));
        this.customSlots.put(3, this.addSlot((Slot)new SlotItemHandler(this.internal, 3, 62, 18)));
        this.customSlots.put(4, this.addSlot((Slot)new SlotItemHandler(this.internal, 4, 80, 18)));
        this.customSlots.put(5, this.addSlot((Slot)new SlotItemHandler(this.internal, 5, 98, 18)));
        this.customSlots.put(6, this.addSlot((Slot)new SlotItemHandler(this.internal, 6, 116, 18)));
        this.customSlots.put(7, this.addSlot((Slot)new SlotItemHandler(this.internal, 7, 134, 18)));
        this.customSlots.put(8, this.addSlot((Slot)new SlotItemHandler(this.internal, 8, 152, 18)));
        this.customSlots.put(9, this.addSlot((Slot)new SlotItemHandler(this.internal, 9, 8, 36)));
        this.customSlots.put(10, this.addSlot((Slot)new SlotItemHandler(this.internal, 10, 26, 36)));
        this.customSlots.put(11, this.addSlot((Slot)new SlotItemHandler(this.internal, 11, 44, 36)));
        this.customSlots.put(12, this.addSlot((Slot)new SlotItemHandler(this.internal, 12, 62, 36)));
        this.customSlots.put(13, this.addSlot((Slot)new SlotItemHandler(this.internal, 13, 80, 36)));
        this.customSlots.put(14, this.addSlot((Slot)new SlotItemHandler(this.internal, 14, 98, 36)));
        this.customSlots.put(15, this.addSlot((Slot)new SlotItemHandler(this.internal, 15, 116, 36)));
        this.customSlots.put(16, this.addSlot((Slot)new SlotItemHandler(this.internal, 16, 134, 36)));
        this.customSlots.put(17, this.addSlot((Slot)new SlotItemHandler(this.internal, 17, 152, 36)));
        this.customSlots.put(18, this.addSlot((Slot)new SlotItemHandler(this.internal, 18, 8, 56)));
        this.customSlots.put(19, this.addSlot((Slot)new SlotItemHandler(this.internal, 19, 26, 56)));
        this.customSlots.put(20, this.addSlot((Slot)new SlotItemHandler(this.internal, 20, 44, 56)));
        this.customSlots.put(21, this.addSlot((Slot)new SlotItemHandler(this.internal, 21, 62, 56)));
        this.customSlots.put(22, this.addSlot((Slot)new SlotItemHandler(this.internal, 22, 80, 56)));
        this.customSlots.put(23, this.addSlot((Slot)new SlotItemHandler(this.internal, 23, 98, 56)));
        this.customSlots.put(24, this.addSlot((Slot)new SlotItemHandler(this.internal, 24, 116, 56)));
        this.customSlots.put(25, this.addSlot((Slot)new SlotItemHandler(this.internal, 25, 134, 56)));
        this.customSlots.put(26, this.addSlot((Slot)new SlotItemHandler(this.internal, 26, 152, 56)));
        this.customSlots.put(27, this.addSlot((Slot)new SlotItemHandler(this.internal, 27, 8, 74)));
        this.customSlots.put(28, this.addSlot((Slot)new SlotItemHandler(this.internal, 28, 26, 74)));
        this.customSlots.put(29, this.addSlot((Slot)new SlotItemHandler(this.internal, 29, 44, 74)));
        this.customSlots.put(30, this.addSlot((Slot)new SlotItemHandler(this.internal, 30, 62, 74)));
        this.customSlots.put(31, this.addSlot((Slot)new SlotItemHandler(this.internal, 31, 80, 74)));
        this.customSlots.put(32, this.addSlot((Slot)new SlotItemHandler(this.internal, 32, 98, 74)));
        this.customSlots.put(33, this.addSlot((Slot)new SlotItemHandler(this.internal, 33, 116, 74)));
        this.customSlots.put(34, this.addSlot((Slot)new SlotItemHandler(this.internal, 34, 134, 74)));
        this.customSlots.put(35, this.addSlot((Slot)new SlotItemHandler(this.internal, 35, 152, 74)));
        for (si = 0; si < 3; ++si) {
            for (int sj = 0; sj < 9; ++sj) {
                this.addSlot(new Slot((Container)inv, sj + (si + 1) * 9, 8 + sj * 18, 105 + si * 18));
            }
        }
        for (si = 0; si < 9; ++si) {
            this.addSlot(new Slot((Container)inv, si, 8 + si * 18, 163));
        }
        IronTrapdoorStoreBlockOpenProcedure.execute((LevelAccessor)this.world, this.x, this.y, this.z);
    }

    public boolean stillValid(Player player) {
        if (this.bound) {
            if (this.boundItemMatcher != null) {
                return this.boundItemMatcher.get();
            }
            if (this.boundBlockEntity != null) {
                return AbstractContainerMenu.stillValid((ContainerLevelAccess)this.access, (Player)player, (Block)this.boundBlockEntity.getBlockState().getBlock());
            }
            if (this.boundEntity != null) {
                return this.boundEntity.isAlive();
            }
        }
        return true;
    }

    public ItemStack quickMoveStack(Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = (Slot)this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < 36) {
                if (!this.moveItemStackTo(itemstack1, 36, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(itemstack1, itemstack);
            } else if (!this.moveItemStackTo(itemstack1, 0, 36, false)) {
                if (index < 63 ? !this.moveItemStackTo(itemstack1, 63, this.slots.size(), true) : !this.moveItemStackTo(itemstack1, 36, 63, false)) {
                    return ItemStack.EMPTY;
                }
                return ItemStack.EMPTY;
            }
            if (itemstack1.getCount() == 0) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(playerIn, itemstack1);
        }
        return itemstack;
    }

    protected boolean moveItemStackTo(ItemStack pStack, int pStartIndex, int pEndIndex, boolean pReverseDirection) {
        boolean flag = false;
        int i = pStartIndex;
        if (pReverseDirection) {
            i = pEndIndex - 1;
        }
        if (pStack.isStackable()) {
            while (!pStack.isEmpty() && !(!pReverseDirection ? i >= pEndIndex : i < pStartIndex)) {
                ItemStack itemstack;
                Slot slot = (Slot)this.slots.get(i);
                if (slot.mayPlace(itemstack = slot.getItem()) && !itemstack.isEmpty() && ItemStack.isSameItemSameTags((ItemStack)pStack, (ItemStack)itemstack)) {
                    int maxSize;
                    int j = itemstack.getCount() + pStack.getCount();
                    if (j <= (maxSize = Math.min(slot.getMaxStackSize(), pStack.getMaxStackSize()))) {
                        pStack.setCount(0);
                        itemstack.setCount(j);
                        slot.set(itemstack);
                        flag = true;
                    } else if (itemstack.getCount() < maxSize) {
                        pStack.shrink(maxSize - itemstack.getCount());
                        itemstack.setCount(maxSize);
                        slot.set(itemstack);
                        flag = true;
                    }
                }
                if (pReverseDirection) {
                    --i;
                    continue;
                }
                ++i;
            }
        }
        if (!pStack.isEmpty()) {
            i = pReverseDirection ? pEndIndex - 1 : pStartIndex;
            while (!(!pReverseDirection ? i >= pEndIndex : i < pStartIndex)) {
                Slot slot1 = (Slot)this.slots.get(i);
                ItemStack itemstack1 = slot1.getItem();
                if (itemstack1.isEmpty() && slot1.mayPlace(pStack)) {
                    if (pStack.getCount() > slot1.getMaxStackSize()) {
                        slot1.setByPlayer(pStack.split(slot1.getMaxStackSize()));
                    } else {
                        slot1.setByPlayer(pStack.split(pStack.getCount()));
                    }
                    slot1.setChanged();
                    flag = true;
                    break;
                }
                if (pReverseDirection) {
                    --i;
                    continue;
                }
                ++i;
            }
        }
        return flag;
    }

    public void removed(Player playerIn) {
        block4: {
            super.removed(playerIn);
            IronTrapdoorStoreBlockCloseProcedure.execute((LevelAccessor)this.world, this.x, this.y, this.z);
            if (this.bound || !(playerIn instanceof ServerPlayer)) break block4;
            ServerPlayer serverPlayer = (ServerPlayer)playerIn;
            if (!serverPlayer.isAlive() || serverPlayer.hasDisconnected()) {
                for (int j = 0; j < this.internal.getSlots(); ++j) {
                    playerIn.drop(this.internal.extractItem(j, this.internal.getStackInSlot(j).getCount(), false), false);
                }
            } else {
                for (int i = 0; i < this.internal.getSlots(); ++i) {
                    playerIn.getInventory().placeItemBackInInventory(this.internal.extractItem(i, this.internal.getStackInSlot(i).getCount(), false));
                }
            }
        }
    }

    @Override
    public Map<Integer, Slot> get() {
        return this.customSlots;
    }
}

