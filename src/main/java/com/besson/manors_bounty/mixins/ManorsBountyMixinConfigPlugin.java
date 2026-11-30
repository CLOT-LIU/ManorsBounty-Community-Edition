package com.besson.manors_bounty.mixins;

import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * Mixin配置插件：农夫乐事相关的mixin仅在检测到「兼容版本」的farmersdelight时才应用。
 * 未安装时不应用，避免mixin找不到目标类而崩溃；
 * 版本不在已验证范围内时也不应用，因为切菜台序列化器的 {@code @ModifyConstant} 强依赖常量布局，
 * 换版本后常量位置改变会导致注入失败（require=1）而崩在启动期。
 */
public class ManorsBountyMixinConfigPlugin implements IMixinConfigPlugin {

    private static final String FARMERS_DELIGHT_MODID = "farmersdelight";
    /** 已反编译验证过的版本区间：1.2.8 <= v < 1.4 */
    private static final int[] MIN_VERSION = {1, 2, 8};
    private static final int[] MAX_VERSION = {1, 4, 0};

    private static Boolean farmersDelightCompatible;

    private static boolean isFarmersDelightCompatible() {
        if (farmersDelightCompatible == null) {
            farmersDelightCompatible = checkFarmersDelight();
        }
        return farmersDelightCompatible;
    }

    private static boolean checkFarmersDelight() {
        // LoadingModList is available from the earliest mixin preparation stage.
        LoadingModList modList = FMLLoader.getLoadingModList();
        if (modList == null) {
            return false;
        }
        ModFileInfo fileInfo = modList.getModFileById(FARMERS_DELIGHT_MODID);
        if (fileInfo == null) {
            return false;
        }
        int[] version = parseVersion(fileInfo.versionString());
        // 版本串解析不出来时保守处理：不应用
        if (version == null) {
            return false;
        }
        return compare(version, MIN_VERSION) >= 0 && compare(version, MAX_VERSION) < 0;
    }

    /**
     * 农夫乐事的版本串形如 "1.20.1-1.3.4"（MC版本-mod版本），
     * 从后往前找第一段能解析成 x.y.z 的片段作为模组版本。
     * 形如 "1.20.1-1.3.4-beta" 也能取到 1.3.4。
     */
    private static int[] parseVersion(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        String[] segments = raw.split("-");
        for (int i = segments.length - 1; i >= 0; i--) {
            int[] parsed = parseDotted(segments[i]);
            if (parsed != null) {
                return parsed;
            }
        }
        return null;
    }

    private static int[] parseDotted(String segment) {
        String core = segment;
        int plus = core.indexOf('+');
        if (plus >= 0) {
            core = core.substring(0, plus);
        }
        String[] parts = core.split("\\.");
        if (parts.length == 0) {
            return null;
        }
        int[] result = new int[3];
        for (int i = 0; i < 3 && i < parts.length; i++) {
            try {
                result[i] = Integer.parseInt(parts[i].trim());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return result;
    }

    private static int compare(int[] a, int[] b) {
        for (int i = 0; i < 3; i++) {
            if (a[i] != b[i]) {
                return Integer.compare(a[i], b[i]);
            }
        }
        return 0;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.contains("farmersdelight")) {
            return isFarmersDelightCompatible();
        }
        return true;
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
