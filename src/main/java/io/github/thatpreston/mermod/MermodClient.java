package io.github.thatpreston.mermod;

import io.github.thatpreston.mermod.client.render.TailStyle;
import io.github.thatpreston.mermod.client.render.model.TailLayerDefinitions;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class MermodClient {
    public static final List<ModelLayerLocation> TAIL_MODEL_LAYERS = new ArrayList<>();
    public static final ModelLayerLocation DEFAULT_TAIL_LAYER = createTailModelLayer("default_tail");
    public static final ModelLayerLocation H2O_TAIL_LAYER = createTailModelLayer("h2o_tail");
    public static final ModelLayerLocation SIREN_TAIL_LAYER = createTailModelLayer("siren_tail");

    public static void init() {
        EntityModelLayerRegistry.registerModelLayer(DEFAULT_TAIL_LAYER, TailLayerDefinitions::getDefault);
        EntityModelLayerRegistry.registerModelLayer(H2O_TAIL_LAYER, TailLayerDefinitions::getDefaultDorsalFins);
        EntityModelLayerRegistry.registerModelLayer(SIREN_TAIL_LAYER, TailLayerDefinitions::getSiren);
    }

    private static ModelLayerLocation createTailModelLayer(String name) {
        ModelLayerLocation location = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Mermod.MOD_ID, name), "main");
        TAIL_MODEL_LAYERS.add(location);
        return location;
    }

    public static TailStyle getTailStyle(Player player) {
        ItemStack necklace = Mermod.getNecklace(player);
        if(!necklace.isEmpty()) {
            return TailStyle.fromNecklace(necklace);
        }
        return null;
    }

    public static boolean hasTailStyle(Player player) {
        return !Mermod.getNecklace(player).isEmpty();
    }

    public static boolean shouldTryRenderingTail(Player player) {
        return !player.isInvisible();
    }

    public static TailStyle getRenderedTailStyle(Player player) {
        if(shouldTryRenderingTail(player)) {
            TailStyle style = getTailStyle(player);
            if(style != null && (player.isInWater() || style.permanent())) {
                return style;
            }
        }
        return null;
    }

    public static boolean shouldRenderTail(Player player) {
        if(player.isInWater()) {
            return shouldTryRenderingTail(player) && hasTailStyle(player);
        }
        return getRenderedTailStyle(player) != null;
    }
}
