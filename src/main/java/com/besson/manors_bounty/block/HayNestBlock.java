package com.besson.manors_bounty.block;

import java.util.List;
import com.besson.manors_bounty.block.entity.HayNestBlockEntity;
import com.besson.manors_bounty.procedures.HayNestRightClickProcedure;
import com.besson.manors_bounty.procedures.HayNestTipsProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HayNestBlock
extends Block
implements EntityBlock {
    public HayNestBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.WOOL).sound(SoundType.GRASS).strength(0.6f).noOcclusion().pushReaction(PushReaction.DESTROY).isRedstoneConductor((bs, br, bp) -> false));
    }

    public void appendHoverText(ItemStack itemstack, BlockGetter level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = HayNestTipsProcedure.execute();
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add((Component)Component.literal((String)line));
            }
        }
    }

    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.join((VoxelShape)Shapes.or((VoxelShape)HayNestBlock.box((double)1.0, (double)0.0, (double)1.0, (double)15.0, (double)4.0, (double)15.0), (VoxelShape)HayNestBlock.box((double)0.0, (double)2.0, (double)0.0, (double)16.0, (double)6.0, (double)16.0)), (VoxelShape)HayNestBlock.box((double)4.0, (double)2.0, (double)4.0, (double)12.0, (double)6.0, (double)12.0), (BooleanOp)BooleanOp.ONLY_FIRST);
    }

    public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        boolean canPlace;
        HayNestBlockEntity be;
        ItemStack held = entity.getItemInHand(hand);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        boolean hasContent = blockEntity instanceof HayNestBlockEntity && !(be = (HayNestBlockEntity)blockEntity).isEmpty();
        boolean bl = canPlace = !held.isEmpty() && held.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:can_place_on_nest")));
        if (!canPlace && !held.isEmpty()) {
            return InteractionResult.PASS;
        }
        if (held.isEmpty() && !hasContent) {
            return InteractionResult.PASS;
        }
        if (!world.isClientSide()) {
            HayNestRightClickProcedure.execute((LevelAccessor)world, pos.getX(), pos.getY(), pos.getZ(), entity);
        }
        return InteractionResult.sidedSuccess((boolean)world.isClientSide());
    }

    public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
        MenuProvider menuProvider;
        BlockEntity tileEntity = worldIn.getBlockEntity(pos);
        return tileEntity instanceof MenuProvider ? (menuProvider = (MenuProvider)tileEntity) : null;
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HayNestBlockEntity(pos, state);
    }

    public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
        super.triggerEvent(state, world, pos, eventID, eventParam);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        return blockEntity == null ? false : blockEntity.triggerEvent(eventID, eventParam);
    }

    public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
        BlockEntity blockEntity;
        if (!state.is(newState.getBlock()) && (blockEntity = world.getBlockEntity(pos)) instanceof HayNestBlockEntity) {
            HayNestBlockEntity be = (HayNestBlockEntity)blockEntity;
            Containers.dropContents((Level)world, (BlockPos)pos, (Container)be);
            world.updateNeighbourForOutputSignal(pos, (Block)this);
        }
        super.onRemove(state, world, pos, newState, isMoving);
    }

    public boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
        BlockEntity tileentity = world.getBlockEntity(pos);
        if (tileentity instanceof HayNestBlockEntity) {
            HayNestBlockEntity be = (HayNestBlockEntity)tileentity;
            return AbstractContainerMenu.getRedstoneSignalFromContainer((Container)be);
        }
        return 0;
    }
}

