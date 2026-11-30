package com.besson.manors_bounty.init;

import com.besson.manors_bounty.fluid.BlueberryIceCreamFluidFluid;
import com.besson.manors_bounty.fluid.CakeLiquidFluid;
import com.besson.manors_bounty.fluid.CherriesIceCreamFluidFluid;
import com.besson.manors_bounty.fluid.ChocolateIceCreamFluidFluid;
import com.besson.manors_bounty.fluid.HotSpringFluid;
import com.besson.manors_bounty.fluid.JalapenoIceCreamFluidFluid;
import com.besson.manors_bounty.fluid.OliveOilFluid;
import com.besson.manors_bounty.fluid.StarfruitIceCreamFluidFluid;
import com.besson.manors_bounty.fluid.VanillaIceCreamFluidFluid;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ManorsBountyModFluids {
    public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.FLUIDS, (String)"manors_bounty");
    public static final RegistryObject<FlowingFluid> VANILLA_ICE_CREAM_FLUID = REGISTRY.register("vanilla_ice_cream_fluid", () -> new VanillaIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_VANILLA_ICE_CREAM_FLUID = REGISTRY.register("flowing_vanilla_ice_cream_fluid", () -> new VanillaIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> BLUEBERRY_ICE_CREAM_FLUID = REGISTRY.register("blueberry_ice_cream_fluid", () -> new BlueberryIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_BLUEBERRY_ICE_CREAM_FLUID = REGISTRY.register("flowing_blueberry_ice_cream_fluid", () -> new BlueberryIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> CHERRIES_ICE_CREAM_FLUID = REGISTRY.register("cherries_ice_cream_fluid", () -> new CherriesIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_CHERRIES_ICE_CREAM_FLUID = REGISTRY.register("flowing_cherries_ice_cream_fluid", () -> new CherriesIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> STARFRUIT_ICE_CREAM_FLUID = REGISTRY.register("starfruit_ice_cream_fluid", () -> new StarfruitIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_STARFRUIT_ICE_CREAM_FLUID = REGISTRY.register("flowing_starfruit_ice_cream_fluid", () -> new StarfruitIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> CHOCOLATE_ICE_CREAM_FLUID = REGISTRY.register("chocolate_ice_cream_fluid", () -> new ChocolateIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_CHOCOLATE_ICE_CREAM_FLUID = REGISTRY.register("flowing_chocolate_ice_cream_fluid", () -> new ChocolateIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> JALAPENO_ICE_CREAM_FLUID = REGISTRY.register("jalapeno_ice_cream_fluid", () -> new JalapenoIceCreamFluidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_JALAPENO_ICE_CREAM_FLUID = REGISTRY.register("flowing_jalapeno_ice_cream_fluid", () -> new JalapenoIceCreamFluidFluid.Flowing());
    public static final RegistryObject<FlowingFluid> OLIVE_OIL = REGISTRY.register("olive_oil", () -> new OliveOilFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_OLIVE_OIL = REGISTRY.register("flowing_olive_oil", () -> new OliveOilFluid.Flowing());
    public static final RegistryObject<FlowingFluid> HOT_SPRING = REGISTRY.register("hot_spring", () -> new HotSpringFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_HOT_SPRING = REGISTRY.register("flowing_hot_spring", () -> new HotSpringFluid.Flowing());
    public static final RegistryObject<FlowingFluid> CAKE_LIQUID = REGISTRY.register("cake_liquid", () -> new CakeLiquidFluid.Source());
    public static final RegistryObject<FlowingFluid> FLOWING_CAKE_LIQUID = REGISTRY.register("flowing_cake_liquid", () -> new CakeLiquidFluid.Flowing());

    @Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
    public static class FluidsClientSideHandler {
        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)VANILLA_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_VANILLA_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)BLUEBERRY_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_BLUEBERRY_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)CHERRIES_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_CHERRIES_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)STARFRUIT_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_STARFRUIT_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)CHOCOLATE_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_CHOCOLATE_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)JALAPENO_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_JALAPENO_ICE_CREAM_FLUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)OLIVE_OIL.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_OLIVE_OIL.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)HOT_SPRING.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_HOT_SPRING.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)CAKE_LIQUID.get()), (RenderType)RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer((Fluid)((Fluid)FLOWING_CAKE_LIQUID.get()), (RenderType)RenderType.translucent());
        }
    }
}

