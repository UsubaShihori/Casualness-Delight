package top.tobitobi.casualnessdelight.data.recipe;

import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import top.tobitobi.casualnessdelight.common.tag.ModTags;
import vectorwing.farmersdelight.common.tag.CommonTags;
import static  vectorwing.farmersdelight.common.registry.ModItems.*;

import java.util.function.Consumer;

public class CraftingRecipes {
    public static void register(RecipeOutput output) {
        recipesBlocks(output);
        recipesCraftedMeals(output);
    }


    /**
     * The following recipes should ALWAYS define a custom save location.
     * If not, they fall on the minecraft namespace, overriding vanilla recipes instead of being alternatives.
     */

    private static void recipesBlocks(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.DEEP_FRYING_PAN.get())
                .pattern("bSb")
                .pattern("iWi")
                .pattern("iii")
                .define('S', Items.IRON_BARS)
                .define('W', Items.WATER_BUCKET)
                .define('b', Items.BRICK)
                .define('i', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron_bars", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_BARS))
                .save(output);
    }

    private static void recipesCraftedMeals(RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.DONKEY_BURGER.get())
                .requires(ModItems.COOKED_DONKEY_MEAT.get())
                .requires(Tags.Items.FOODS_BREAD)  // 使用模组自定义的面包标签
                .requires(CommonTags.Items.CROPS_CABBAGE) // 使用模组自定义的卷心菜标签
                .requires(CommonTags.Items.CROPS_ONION)   // 使用模组自定义的洋葱标签
                .unlockedBy("has_cooked_donkey_meat",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COOKED_DONKEY_MEAT.get()))
                .save(output);

        // 绿色舌头配方（原代码完全保留）
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.GREEN_TONGUE.get())
                .pattern(" DS")
                .pattern("iSD")
                .pattern("li ")
                .define('l', Items.STICK)
                .define('i', Items.ICE)
                .define('S', Items.SLIME_BALL)
                .define('D', Items.SUGAR)
                .unlockedBy("has_slime_ball", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SLIME_BALL)) // 仅新增
                .save(output);

// 洛林咸派原始配方（原代码完全保留）
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.QUICHE_LORRAINE.get())
                .pattern("eee")
                .pattern("BDB")
                .pattern("mOm")
                .define('O', PIE_CRUST.get())
                .define('m', Tags.Items.DRINKS_MILK)
                .define('D', SMOKED_HAM.get())
                .define('B', COOKED_BACON.get())
                .define('e', Tags.Items.EGGS)
                .unlockedBy("has_smoked_ham", InventoryChangeTrigger.TriggerInstance.hasItems(SMOKED_HAM.get())) // 仅新增
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.QUICHE_LORRAINE.get())
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.QUICHE_LORRAINE_SLICE.get())
                .unlockedBy("has_quiche_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.QUICHE_LORRAINE_SLICE.get()))
                .save(output, ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, "quiche_lorraine_from_slices"));

// 生菜包鸡配方（原代码完全保留）
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.RAW_CABBAGE_BOBO_CHICKEN.get())
                .pattern(" D")
                .pattern("l ")
                .define('l', Items.STICK)
                .define('D', CommonTags.Items.CROPS_CABBAGE)
                .unlockedBy("has_cabbage", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(CommonTags.Items.CROPS_CABBAGE).build())) // 仅新增
                .save(output);

// 生鸡肉包配方（原代码完全保留）
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.RAW_CHICKEN_BOBO_CHICKEN.get())
                .pattern(" D")
                .pattern("l ")
                .define('l', Items.STICK)
                .define('D', CommonTags.Items.FOODS_RAW_CHICKEN)
                .unlockedBy("has_raw_chicken", InventoryChangeTrigger.TriggerInstance.hasItems(Items.CHICKEN)) // 仅新增
                .save(output);

// 生面筋配方（原代码完全保留）
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_GLUTEN.get())
                .requires(Items.WATER_BUCKET)
                .requires(CommonTags.Items.FOODS_DOUGH)
                .unlockedBy("has_dough", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(CommonTags.Items.FOODS_DOUGH).build())) // 仅新增
                .save(output);

// 生春卷配方（原代码完全保留）
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.RAW_SPRING_ROLL.get())
                .requires(MINCED_BEEF.get())
                .requires(CommonTags.Items.FOODS_DOUGH)
                .requires(CABBAGE_LEAF.get())
                .unlockedBy("has_minced_beef", InventoryChangeTrigger.TriggerInstance.hasItems(MINCED_BEEF.get())) // 仅新增
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.SPRING_ROLL_MEDLEY.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern(" W ")
                .define('S', ModItems.SPRING_ROLL.get())
                .define('W', Items.BOWL)
                .unlockedBy("has_spring_roll", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SPRING_ROLL.get())) // 仅新增
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.STARGAZY_PIE.get())
                .pattern("sss")
                .pattern("eDe")
                .pattern("mOm")
                .define('O', PIE_CRUST.get())
                .define('m', ModTags.DRINKS_MILK)
                .define('s', Tags.Items.FOODS_RAW_FISH)
                .define('D', CommonTags.Items.FOODS_DOUGH)
                .define('e', CommonTags.Items.FOODS_COOKED_EGG)
                .unlockedBy("has_raw_fish", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COD, Items.SALMON)) // 仅新增
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.STARGAZY_PIE.get())
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.STARGAZY_PIE_SLICE.get())
                .unlockedBy("has_pie_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STARGAZY_PIE_SLICE.get()))
                .save(output, ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, "stargazy_pie_from_slices"));
    }
}