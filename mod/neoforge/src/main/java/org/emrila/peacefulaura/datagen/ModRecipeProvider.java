package org.emrila.peacefulaura.datagen;

import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeProvider;

public class ModRecipeProvider {
    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(PeacefulAuraRecipeProvider::create);
    }
}
