package net.gourmand.core.datagen.recipes.create;

import com.simibubi.create.api.data.recipe.WashingRecipeGen;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.AncientGroundCore;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class SplashingRecipes extends WashingRecipeGen
{

    public SplashingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        splashingRecipes();
    }

    public void splashingRecipes()
    {
        create("jute_fiber", b -> b
                .require(TFCItems.JUTE)
                .output(TFCItems.JUTE_FIBER)
        );

        create("jute_net", b -> b
                .require(TFCItems.DIRTY_JUTE_NET)
                .output(TFCItems.JUTE_NET)
        );

        create("papyrus_strip", b -> b
                .require(TFCItems.PAPYRUS)
                .output(TFCItems.PAPYRUS_STRIP)
        );

        create("quartz_from_granite", b -> b
                .require(Ingredient.of(Rock.GRANITE.getBlock(Rock.BlockType.LOOSE).get(), Rock.GRANITE.getBlock(Rock.BlockType.MOSSY_LOOSE).get()))
                .output(0.5f, Items.QUARTZ)
        );

        create("quartz_from_quartzite", b -> b
                .require(Ingredient.of(Rock.QUARTZITE.getBlock(Rock.BlockType.LOOSE).get(), Rock.QUARTZITE.getBlock(Rock.BlockType.MOSSY_LOOSE).get()))
                .output(0.5f, Items.QUARTZ)
        );
    }

}
