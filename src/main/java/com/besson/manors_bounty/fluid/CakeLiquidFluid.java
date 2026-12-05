package com.besson.manors_bounty.fluid;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModFluidTypes;
import com.besson.manors_bounty.init.ManorsBountyModFluids;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import com.besson.manors_bounty.init.ItemsFood;
import com.besson.manors_bounty.init.BlocksPart2;

public abstract class CakeLiquidFluid
extends ForgeFlowingFluid {
    public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> (FluidType)ManorsBountyModFluidTypes.CAKE_LIQUID_TYPE.get(), () -> (Fluid)ManorsBountyModFluids.CAKE_LIQUID.get(), () -> (Fluid)ManorsBountyModFluids.FLOWING_CAKE_LIQUID.get()).explosionResistance(100.0f).tickRate(30).levelDecreasePerBlock(2).slopeFindDistance(1).bucket(() -> (Item)ItemsFood.CAKE_LIQUID_BUCKET.get()).block(() -> (LiquidBlock)BlocksPart2.CAKE_LIQUID.get());

    private CakeLiquidFluid() {
        super(PROPERTIES);
    }

    public static class Flowing
    extends CakeLiquidFluid {
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(new Property[]{LEVEL});
        }

        public int getAmount(FluidState state) {
            return (Integer)state.getValue((Property)LEVEL);
        }

        public boolean isSource(FluidState state) {
            return false;
        }
    }

    public static class Source
    extends CakeLiquidFluid {
        public int getAmount(FluidState state) {
            return 8;
        }

        public boolean isSource(FluidState state) {
            return true;
        }
    }
}

