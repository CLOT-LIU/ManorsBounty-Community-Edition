package net.zhaiji.manorsbountymachine;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.zhaiji.manorsbountymachine.event.CommonEventManager;
import net.zhaiji.manorsbountymachine.network.ManorsBountyMachinePacket;
import net.zhaiji.manorsbountymachine.register.*;
import software.bernie.geckolib.GeckoLib;

/**
 * 原独立模组 Manor's Bounty Machine 的初始化入口。
 * 已合并进主模组，不再单独声明 @Mod，由 {@code ManorsBountyMod} 构造器调用。
 */
public class ManorsBountyMachine {
    public static final String MOD_ID = "manors_bounty";

    public ManorsBountyMachine(FMLJavaModLoadingContext context) {
//        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        IEventBus modEventBus = context.getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;
        CommonEventManager.init(modEventBus, forgeEventBus);
        GeckoLib.initialize();
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ManorsBountyMachineClient.init(modEventBus, forgeEventBus));
        context.registerConfig(ModConfig.Type.COMMON, ManorsBountyMachineConfig.SPEC);
        InitItem.ITEM.register(modEventBus);
        InitBlock.BLOCK.register(modEventBus);
        InitCreativeModeTab.CREATIVE_MODE_TAB.register(modEventBus);
        InitBlockEntityType.BLOCK_ENTITY_TYPE.register(modEventBus);
        InitMenuType.MENU_TYPE.register(modEventBus);
        InitRecipe.RECIPE_TYPE.register(modEventBus);
        InitRecipe.RECIPE_SERIALIZER.register(modEventBus);
        InitSoundEvent.SOUND_EVENT.register(modEventBus);
        InitVillager.POT_TYPE.register(modEventBus);
        InitVillager.VILLAGER_PROFESSION.register(modEventBus);
        InitParticleType.PARTICLE_TYPE.register(modEventBus);

        ManorsBountyMachinePacket.register();
    }
}
