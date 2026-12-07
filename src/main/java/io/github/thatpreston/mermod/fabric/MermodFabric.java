package io.github.thatpreston.mermod.fabric;

import io.github.thatpreston.mermod.Mermod;
import io.github.thatpreston.mermod.config.MermodConfig;
import net.fabricmc.api.ModInitializer;

public class MermodFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        MermodConfig.load();
        Mermod.init();
        Mermod.registerCauldronInteractions();
    }
}
