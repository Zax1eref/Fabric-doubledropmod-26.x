// net/anas/doubledropmod/DoubleDropConfig.java
package net.anas.doubledropmod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class DoubleDropConfig {
    // A full stack can produce at most this many item entities per throw.
    public static final int MAX_MULTIPLIER = 64;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("doubledropmod.json");

    public static DoubleDropConfig INSTANCE = new DoubleDropConfig();

    public int dropMultiplier = 2;

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                DoubleDropConfig loaded = GSON.fromJson(reader, DoubleDropConfig.class);
                if (loaded != null) {
                    loaded.dropMultiplier = Math.clamp(loaded.dropMultiplier, 1, MAX_MULTIPLIER);
                    INSTANCE = loaded;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            save(); // ไม่มีไฟล์ก็สร้างไฟล์ default ไว้เลย
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(INSTANCE, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
