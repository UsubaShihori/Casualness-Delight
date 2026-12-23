package top.tobitobi.casualnessdelight.data.recipe;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import top.tobitobi.casualnessdelight.common.tag.ModTags;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import static vectorwing.farmersdelight.common.registry.ModItems.*;


public class CookingRecipes {
    public static final int FAST_COOKING = 100;      // 5 seconds
    public static final int NORMAL_COOKING = 200;    // 10 seconds
    public static final int SLOW_COOKING = 400;      // 20 seconds

    public static final float SMALL_EXP = 0.35F;
    public static final float MEDIUM_EXP = 1.0F;
    public static final float LARGE_EXP = 2.0F;

    public static void register(RecipeOutput output) {
        cookMeals(output);
    }

    private static void cookMeals(RecipeOutput output) {
// 波波鸡配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BOBO_CHICKEN.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(ModItems.RAW_CABBAGE_BOBO_CHICKEN.get())
                .addIngredient(ModItems.RAW_CABBAGE_BOBO_CHICKEN.get())
                .addIngredient(ModItems.RAW_POTATO_BOBO_CHICKEN.get())
                .addIngredient(ModItems.RAW_POTATO_BOBO_CHICKEN.get())
                .addIngredient(ModItems.RAW_CHICKEN_BOBO_CHICKEN.get())
                .addIngredient(ModItems.RAW_CHICKEN_BOBO_CHICKEN.get())
                .unlockedByAnyIngredient(ModItems.RAW_CABBAGE_BOBO_CHICKEN.get(), ModItems.RAW_POTATO_BOBO_CHICKEN.get(), ModItems.RAW_CHICKEN_BOBO_CHICKEN.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 辣椒酱配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CAPSICUM_SAUCE.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(ModItems.CAPSICUM.get())
                .addIngredient(Items.SUGAR)
                .unlockedByAnyIngredient(ModItems.CAPSICUM.get(), Items.SUGAR)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 牛肉面配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BEEF_NOODLES.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(Items.BEEF)
                .addIngredient(CABBAGE_LEAF.get())
                .addIngredient(CABBAGE_LEAF.get())
                .addIngredient(CommonTags.Items.FOODS_PASTA)
                .unlockedByAnyIngredient(CABBAGE.get(), Items.BEEF)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 鱼和薯条配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.FISH_AND_CHIPS.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(COD_SLICE.get())
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .unlockedByAnyIngredient(COD_SLICE.get(), Items.POTATO)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 纸包鱼配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.PAPER_WRAPPED_FISH.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(Ingredient.of(Items.SALMON, Items.COD))
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(ModItems.CAPSICUM.get())
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(CommonTags.Items.CROPS_CABBAGE)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .unlockedByAnyIngredient(Items.SALMON, Items.COD)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 幻影饺子配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.PHANTOM_DUMPLINGS.get(), 2, NORMAL_COOKING, MEDIUM_EXP)
                .addIngredient(Items.PHANTOM_MEMBRANE)
                .addIngredient(CommonTags.Items.CROPS_CABBAGE)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(CommonTags.Items.FOODS_RAW_PORK)
                .unlockedByAnyIngredient(Items.PHANTOM_MEMBRANE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

// 幻影泡芙配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.PHANTOM_PUFF.get(), 2, NORMAL_COOKING, MEDIUM_EXP)
                .addIngredient(Items.PHANTOM_MEMBRANE)
                .addIngredient(ModItems.CHEESE_WHEEL_SLICE.get())
                .addIngredient(ModTags.DRINKS_MILK)
                .unlockedByAnyIngredient(Items.PHANTOM_MEMBRANE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

// 生奶酪轮配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.RAW_CHEESE_WHEEL.get(), 1, SLOW_COOKING, MEDIUM_EXP)
                .addIngredient(ModTags.DRINKS_MILK)
                .addIngredient(ModTags.DRINKS_MILK)
                .addIngredient(ModTags.DRINKS_MILK)
                .addIngredient(Tags.Items.MUSHROOMS)
                .addIngredient(Tags.Items.MUSHROOMS)
                .addIngredient(Tags.Items.MUSHROOMS)
                .unlockedByAnyIngredient(Items.MILK_BUCKET)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

// 辣条配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SPICY_STRIPS.get(), 1, NORMAL_COOKING, MEDIUM_EXP)
                .addIngredient(Items.ROTTEN_FLESH)
                .addIngredient(Items.ROTTEN_FLESH)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(ModItems.CAPSICUM_SAUCE.get())
                .unlockedByAnyIngredient(Items.ROTTEN_FLESH)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);

// 甜米饭配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SWEET_RICE.get(), 1, NORMAL_COOKING, MEDIUM_EXP,Items.BOWL)
                .addIngredient(CommonTags.Items.CROPS_RICE)
                .addIngredient(CommonTags.Items.CROPS_RICE)
                .addIngredient(Items.HONEY_BOTTLE)
                .addIngredient(Items.SUGAR)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.APPLE)
                .unlockedByAnyIngredient(Items.HONEY_BOTTLE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

// 约克郡布丁配方
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.YORKSHIRE_PUDDING.get(), 1, NORMAL_COOKING, MEDIUM_EXP)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(CommonTags.Items.FOODS_COOKED_EGG)
                .addIngredient(CommonTags.Items.FOODS_COOKED_EGG)
                .addIngredient(ModTags.DRINKS_MILK)
                .unlockedByAnyIngredient(Items.EGG)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
    }
}
