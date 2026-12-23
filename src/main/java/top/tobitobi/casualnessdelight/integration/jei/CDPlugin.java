package top.tobitobi.casualnessdelight.integration.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import top.tobitobi.casualnessdelight.integration.jei.category.DeepFryingRecipeCategory;

@JeiPlugin
public class CDPlugin implements IModPlugin {

    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(
                new DeepFryingRecipeCategory(
                        registry.getJeiHelpers().getGuiHelper()
                )
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        CDRecipes modRecipes = new CDRecipes();

        registration.addRecipes(
                CDRecipeTypes.DEEP_FRYING,
                modRecipes.getDeepFryingRecipes()
        );
    }

    @Override
    public void registerRecipeCatalysts(
            IRecipeCatalystRegistration registration
    ) {
        registration.addRecipeCatalyst(
                new ItemStack(ModItems.DEEP_FRYING_PAN.get()),
                CDRecipeTypes.DEEP_FRYING
        );
    }

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(
                CasualnessDelight.MODID,
                "jei"
        );
    }
}