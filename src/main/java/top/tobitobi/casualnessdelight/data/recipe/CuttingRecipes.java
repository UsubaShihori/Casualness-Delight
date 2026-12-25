package top.tobitobi.casualnessdelight.data.recipe;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

public class CuttingRecipes {
    public static void register(RecipeOutput output) {
        cuttingFoods(output);
    }
    private static void cuttingFoods(RecipeOutput output) {
        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(ModItems.RAW_GLUTEN.get()),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.GLUTEN.get(),
                        1)
                .save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(Items.POTATO),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.POTATO_SLICE.get(),
                        2)
                .save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(ModItems.QUICHE_LORRAINE.get()),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.QUICHE_LORRAINE_SLICE.get(),
                        4)
                .save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(ModItems.STARGAZY_PIE.get()),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.STARGAZY_PIE_SLICE.get(),
                        4)
                .save(output);

        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(ModItems.CHEESE_WHEEL.get()),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.CHEESE_WHEEL_SLICE.get(),
                        7)
                .save(output);
    }
}
