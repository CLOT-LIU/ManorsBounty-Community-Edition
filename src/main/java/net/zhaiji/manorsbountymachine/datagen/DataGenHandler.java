package net.zhaiji.manorsbountymachine.datagen;

import com.besson.manors_bounty.datagen.MainItemModelProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.zhaiji.manorsbountymachine.ManorsBountyMachine;

import java.util.concurrent.CompletableFuture;

/**
 * 数据生成入口（gradlew runData）。
 *
 * 输出目录为 src/generated/resources，该目录不参与构建，只作为「新增内容脚手架」使用：
 * 生成的资源需要人工确认后再复制到 src/main/resources。
 *
 * 注意：以下 provider 已于 2026-12-05 停用，因为它们产出的只是原附属模组的子集，
 * 一旦被误用于覆盖手写资源，会直接丢掉主模组的内容：
 * <ul>
 *   <li>{@code LanguageProvider}：只生成机器部分的翻译键，主模组手写为全量三语言文件</li>
 *   <li>{@code SoundProvider}：只生成机器音效事件，手写 sounds.json 还包含生物与环境音效</li>
 *   <li>{@code BlockTagProvider}：只为机器 9 个方块写 mineable 标签，手写标签覆盖全部方块</li>
 * </ul>
 * 类文件保留以便查阅，但不再注册。
 */
@Mod.EventBusSubscriber(modid = ManorsBountyMachine.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenHandler {
    @SubscribeEvent
    public static void handlerGatherDataEvent(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        // 客户端资源
        generator.addProvider(event.includeClient(), new BlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new MainItemModelProvider(packOutput, existingFileHelper));

        // 服务端数据
        generator.addProvider(event.includeServer(), new ParticleProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeServer(), AllLootTableProvider.create(packOutput));
        generator.addProvider(event.includeServer(), new RecipeProvider(packOutput));
        generator.addProvider(event.includeServer(), new PoiTypeTagsProvider(packOutput, lookupProvider, existingFileHelper));
    }
}
