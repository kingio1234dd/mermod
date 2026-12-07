package io.github.thatpreston.mermod.registry;

import com.mojang.serialization.MapCodec;
import io.github.thatpreston.mermod.Mermod;
import io.github.thatpreston.mermod.item.SeaNecklaceItem;
import io.github.thatpreston.mermod.item.modifier.NecklaceModifier;
import io.github.thatpreston.mermod.item.modifier.NecklaceModifierItem;
import io.github.thatpreston.mermod.item.modifier.NecklaceModifiers;
import io.github.thatpreston.mermod.recipe.ModifiersRecipe;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class RegistryHandler {
    public static final Item SEA_NECKLACE = registerItem("sea_necklace", properties -> new SeaNecklaceItem(properties.stacksTo(1).equippable(EquipmentSlot.CHEST)));
    public static final Item SEA_CRYSTAL = registerItem("sea_crystal", Item::new);
    public static final Item MERMAID_BRA_MODIFIER = registerModifierItem("bra", new NecklaceModifier("mermaid_bra", 0));
    public static final Item GLOWING_PEARL_MODIFIER = registerModifierItem("glint", new NecklaceModifier("glowing_pearl", 16777060));
    public static final Item TAIL_GRADIENT_MODIFIER = registerModifierItem("gradient", new NecklaceModifier("tail_gradient", 0));
    public static final Item TAIL_MOISTURIZER_MODIFIER = registerModifierItem("permanent", new NecklaceModifier("tail_moisturizer", 15723519));
    public static final Item MOON_ROCK_MODIFIER = registerModifierItem("tail", new NecklaceModifier("moon_rock", 16755968, "h2o", 1));
    public static final Item URSULA_SHELL_MODIFIER = registerModifierItem("tail", new NecklaceModifier("ursula_shell", 16768000, "ariel", 0));
    public static final Item DEEP_SEA_CRYSTAL_MODIFIER = registerModifierItem("tail", new NecklaceModifier("deep_sea_crystal", 4608611, "siren", 2));
    public static final TagKey<Item> SEA_NECKLACE_TAG = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Mermod.MOD_ID, "sea_necklace"));

    // Recipe serializers are now plain records of a MapCodec and a StreamCodec (26.1+).
    public static final ModifiersRecipe MODIFIERS_RECIPE = new ModifiersRecipe();
    public static final RecipeSerializer<ModifiersRecipe> MODIFIERS_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath(Mermod.MOD_ID, "crafting_special_modifiers"),
            new RecipeSerializer<>(MapCodec.unit(MODIFIERS_RECIPE), StreamCodec.unit(MODIFIERS_RECIPE))
    );

    public static final DataComponentType<NecklaceModifiers> NECKLACE_MODIFIERS_COMPONENT_TYPE = registerComponentType("necklace_modifiers", builder -> builder.persistent(NecklaceModifiers.CODEC).networkSynchronized(NecklaceModifiers.STREAM_CODEC));

    private static Item registerItem(String id, Function<Item.Properties, Item> function) {
        Identifier identifier = Identifier.fromNamespaceAndPath(Mermod.MOD_ID, id);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, identifier);
        Item item = function.apply(new Item.Properties().setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    private static Item registerModifierItem(String type, NecklaceModifier modifier) {
        return registerItem(modifier.id() + "_modifier", properties -> new NecklaceModifierItem(properties, type, modifier));
    }

    public static <T> DataComponentType<T> registerComponentType(String id, UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(Mermod.MOD_ID, id), builder.apply(DataComponentType.builder()).build());
    }

    public static void register() {
        // Static fields above register everything when this class loads. Now add creative tab entries.
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> entries.accept(SEA_NECKLACE));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(SEA_CRYSTAL);
            entries.accept(MERMAID_BRA_MODIFIER);
            entries.accept(GLOWING_PEARL_MODIFIER);
            entries.accept(TAIL_GRADIENT_MODIFIER);
            entries.accept(TAIL_MOISTURIZER_MODIFIER);
            entries.accept(MOON_ROCK_MODIFIER);
            entries.accept(URSULA_SHELL_MODIFIER);
            entries.accept(DEEP_SEA_CRYSTAL_MODIFIER);
        });
    }
}
