package com.besson.manors_bounty.datagen;

import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.zhaiji.manorsbountymachine.register.InitItem;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

/**
 * 物品模型脚手架。
 *
 * 只为「还没有手写模型」的物品生成 item 模型：已存在的模型一律跳过，不会被覆盖。
 * 现有 1326 个手写模型包含大量别名贴图、render_type 与 overrides，
 * 无法由规则推导，因此这里只承担新增物品的初始生成，存量资源继续手写维护。
 */
public class MainItemModelProvider extends ItemModelProvider {
    private static final String MOD_ID = "manors_bounty";
    private static final Logger LOGGER = LogManager.getLogger();

    /** 手持模型（工具/餐具），其余普通物品默认使用 item/generated */
    private static final Set<String> HANDHELD = Set.of(
            "bone_sickle", "cake_tongs", "iridium_sickle", "kitchen_knife", "rolling_pin"
    );

    public MainItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        int skipped = 0;
        int generated = 0;
        for (DeferredRegister<Item> register : List.of(ManorsBountyModItems.REGISTRY, InitItem.ITEM)) {
            for (RegistryObject<Item> entry : register.getEntries()) {
                Item item = entry.get();
                ResourceLocation key = ForgeRegistries.ITEMS.getKey(item);
                if (key == null || !MOD_ID.equals(key.getNamespace())) {
                    continue;
                }
                String name = key.getPath();
                if (hasManualModel(name)) {
                    skipped++;
                    continue;
                }
                generated++;
                if (name.endsWith("_spawn_egg")) {
                    withExistingParent(name, mcLoc("item/template_spawn_egg"));
                } else if (HANDHELD.contains(name)) {
                    withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
                } else if (item instanceof BlockItem) {
                    String target = blockModelFor(name);
                    if (target != null) {
                        withExistingParent(name, modLoc(target));
                    } else {
                        basicItem(item);
                    }
                } else {
                    basicItem(item);
                }
            }
        }
        LOGGER.info("MainItemModelProvider: 跳过已有手写模型 {} 个，新生成 {} 个", skipped, generated);
    }

    /** 手写模型（src/main/resources）是否已存在 */
    private boolean hasManualModel(String name) {
        return Files.isRegularFile(modelRoot().resolve("item").resolve(name + ".json"));
    }

    /** 按钮/栅栏/墙的方块物品使用 *_inventory 模型，其余使用同名方块模型；都没有时返回 null */
    private String blockModelFor(String name) {
        if (Files.isRegularFile(modelRoot().resolve("block").resolve(name + "_inventory.json"))) {
            return "block/" + name + "_inventory";
        }
        if (Files.isRegularFile(modelRoot().resolve("block").resolve(name + ".json"))) {
            return "block/" + name;
        }
        return null;
    }

    /**
     * 定位手写资源目录：datagen 的工作目录是 run-data，所以先看当前目录再看上级目录，
     * 兼容在 IDE 里直接以项目根为工作目录运行的情况。
     */
    private static Path modelRoot() {
        Path cwd = Path.of(System.getProperty("user.dir"));
        for (Path base : new Path[]{cwd, cwd.getParent()}) {
            if (base == null) {
                continue;
            }
            Path models = base.resolve("src/main/resources/assets/manors_bounty/models");
            if (Files.isDirectory(models)) {
                return models;
            }
        }
        throw new IllegalStateException("找不到 src/main/resources/assets/manors_bounty/models，当前目录：" + cwd);
    }
}
