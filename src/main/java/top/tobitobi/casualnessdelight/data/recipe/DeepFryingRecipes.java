package top.tobitobi.casualnessdelight.data.recipe;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;

import static top.tobitobi.casualnessdelight.data.builder.DeepFryingRecipeBuilder.deepFrying;
import static vectorwing.farmersdelight.common.registry.ModItems.*;

public class DeepFryingRecipes {
    public static void register(RecipeOutput output) {
        deepFrying(Ingredient.of(CHICKEN_CUTS.get()), RecipeCategory.FOOD,
                ModItems.FRIED_CHICKEN_CHIP.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(Tags.Items.FOODS_RAW_FISH), RecipeCategory.FOOD,
                ModItems.FRIED_FISH.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(
                        Items.RED_MUSHROOM,
                        Items.BROWN_MUSHROOM
                ), RecipeCategory.FOOD,
                ModItems.FRIED_MUSHROOM.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(
                        Items.WARPED_FUNGUS,
                        Items.CRIMSON_FUNGUS
                ), RecipeCategory.FOOD,
                ModItems.FRIED_STRANGE_MUSHROOM.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(ModItems.POTATO_SLICE.get()), RecipeCategory.FOOD,
                ModItems.POTATO_CHIP.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(ModItems.RAW_SPRING_ROLL.get()), RecipeCategory.FOOD,
                ModItems.SPRING_ROLL.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(Items.PORKCHOP), RecipeCategory.FOOD,
                ModItems.TONKATSU.get(), 0.35f, 100).save(output);

        deepFrying(Ingredient.of(CommonTags.Items.FOODS_DOUGH), RecipeCategory.FOOD,
                ModItems.FRIED_CAKE.get(), 0.35f, 100).save(output);
    }
}
