package net.gourmand.core.datagen.recipes.createAddition;

import com.mrh0.createaddition.datagen.RecipeGen.ChargingRecipeGen;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreSimpleItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

public class ChargingRecipes extends ChargingRecipeGen
{

    public ChargingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        chargingRecipes();
    }

    public void chargingRecipes()
    {
        create("aluminium_nugget", b -> b
                .require(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.RAW_ALUMINIUM_MIXTURE).get())
                .energy(1000)
                .maxChargeRate(200)
                .output(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.ALUMINIUM_NUGGET).get())
        );
    }
}
