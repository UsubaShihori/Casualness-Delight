package top.tobitobi.casualnessdelight.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import top.tobitobi.casualnessdelight.CasualnessDelight;

public class ModTags {
    public static final TagKey<Block> FERMENT_ACTIVATORS = modBlockTag("ferment_activators");
    public ModTags() {
    }

    private static TagKey<Item> modItemTag(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, path));
    }

    private static TagKey<Block> modBlockTag(String path) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, path));
    }

    private static TagKey<EntityType<?>> modEntityTag(String path) {
        return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, path));
    }

    public static final TagKey<Item> DRINKS_MILK =
        TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath("c", "drinks/milk")
        );
}