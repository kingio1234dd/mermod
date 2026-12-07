package io.github.thatpreston.mermod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Simple JSON config (config/mermod.json). Replaces the old Forge Config API Port
 * .toml files, so old settings are not carried over.
 */
public class MermodConfig {
    public static class Data {
        public double swimSpeedMultiplier = 1.5D;
        public boolean waterBreathing = true;
        public boolean nightVision = true;
        public boolean aquaAffinity = true;
        public boolean disableNightVisionFlashing = true;
        public boolean replaceSwimAnimation = true;
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Data data = new Data();

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("mermod.json");
        if(Files.exists(path)) {
            try(Reader reader = Files.newBufferedReader(path)) {
                Data loaded = GSON.fromJson(reader, Data.class);
                if(loaded != null) {
                    data = loaded;
                }
            } catch(Exception e) {
                System.err.println("[Mermod] Could not read config, using defaults: " + e);
            }
        }
        data.swimSpeedMultiplier = Math.max(1.0D, Math.min(10.0D, data.swimSpeedMultiplier));
        try(Writer writer = Files.newBufferedWriter(path)) {
            GSON.toJson(data, writer);
        } catch(IOException e) {
            System.err.println("[Mermod] Could not write config: " + e);
        }
    }

    public static double getSwimSpeedMultiplier() {
        return data.swimSpeedMultiplier;
    }

    public static boolean isWaterBreathingEnabled() {
        return data.waterBreathing;
    }

    public static boolean isNightVisionEnabled() {
        return data.nightVision;
    }

    public static boolean isAquaAffinityEnabled() {
        return data.aquaAffinity;
    }

    public static boolean shouldDisableNightVisionFlashing() {
        return data.disableNightVisionFlashing;
    }

    public static boolean shouldReplaceSwimAnimation() {
        return data.replaceSwimAnimation;
    }
}
