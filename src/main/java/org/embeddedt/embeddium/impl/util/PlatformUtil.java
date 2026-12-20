package org.embeddedt.embeddium.impl.util;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;

public class PlatformUtil {
    public static boolean isLoadValid() {
        return LoadingModList.getErrors().isEmpty();
    }

    public static boolean modPresent(String modid) {
        return LoadingModList.getModFileById(modid) != null;
    }

    public static String getModName(String modId) {
        return ModList.getModContainerById(modId).map(container -> container.getModInfo().getDisplayName()).orElse(modId);
    }

    public static boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }
}
