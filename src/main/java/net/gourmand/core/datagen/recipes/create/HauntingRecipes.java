package net.gourmand.core.datagen.recipes.create;

import com.simibubi.create.api.data.recipe.HauntingRecipeGen;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.concurrent.CompletableFuture;

public class HauntingRecipes extends HauntingRecipeGen
{
    public HauntingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        hauntingRecipes();
    }

    public void hauntingRecipes()
    {
        create(AncientGroundCore.location("rotten_tomato"), b -> b
                .require(TFCItems.FOOD.get(Food.TOMATO))
                .output(ModItems.ROTTEN_TOMATO.get())
        );

        create(AncientGroundCore.location("obsidian"), b -> b
                .require(CoreTags.Items.MAGMA_BLOCKS)
                .output(Blocks.OBSIDIAN)
        );

        create(AncientGroundCore.location("blue_ice"), b -> b
                .require(Blocks.PACKED_ICE)
                .output(Blocks.BLUE_ICE)
        );
    }
}
