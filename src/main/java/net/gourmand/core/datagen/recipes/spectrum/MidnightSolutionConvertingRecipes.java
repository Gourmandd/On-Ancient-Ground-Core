package net.gourmand.core.datagen.recipes.spectrum;

import architectspalette.core.registry.APBlocks;
import architectspalette.core.registry.APItems;
import de.dafuqs.spectrum.recipe.fluid_converting.MidnightSolutionConvertingRecipe;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.gourmand.core.datagen.recipes.Recipes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface MidnightSolutionConvertingRecipes extends Recipes
{
    default void midnightSolutionConvertingRecipes()
    {
        simple("warpstone", Blocks.CLAY, APBlocks.WARPSTONE.get());
        simple("unobtainium", Items.NETHERITE_INGOT, APItems.UNOBTANIUM.get());
        simple("twisted_planks", ItemTags.PLANKS, APBlocks.TWISTED_PLANKS.get());
        simple("twisted_log", ItemTags.LOGS, APBlocks.TWISTED_LOG.get());
        simple("twisted_leaves", ItemTags.LEAVES, APBlocks.TWISTED_LEAVES.get());
        simple("onyx", Rock.GRANITE.getBlock(Rock.BlockType.RAW).get(), APBlocks.ONYX.get());
        simple("nebulite", Rock.DIORITE.getBlock(Rock.BlockType.RAW).get(), APBlocks.NEBULITE.get());
        simple("esoterrack", Rock.ANDESITE.getBlock(Rock.BlockType.RAW).get(), APBlocks.ESOTERRACK.get());
        simple("moonstone", APBlocks.SUNSTONE.get(), APBlocks.MOONSTONE.get());
        simple("moonshale", TFCTags.Items.STONES_HARDENED, APBlocks.MOONSHALE.get());
        simple("entrails", APBlocks.ROTTEN_FLESH_BLOCK.get(), APBlocks.ENTRAILS.get());
        simple("craterstone", Tags.Items.COBBLESTONES, APBlocks.CRATERSTONE.get());
    }

    private void simple(String name, TagKey<Item> inputIngredient, ItemLike outputItemStack)
    {
        recipe(name,
            MidnightSolutionConvertingRecipe.UNLOCK_IDENTIFIER,
            null,
            List.of(),
            Ingredient.of(inputIngredient),
            new ItemStack(outputItemStack)
        );
    }

    private void simple(String name, ItemLike inputIngredient, ItemLike outputItemStack)
    {
        recipe(name,
            MidnightSolutionConvertingRecipe.UNLOCK_IDENTIFIER,
            null,
            List.of(),
            Ingredient.of(inputIngredient),
            new ItemStack(outputItemStack)
        );
    }

    private void recipe
    (
        String name,
        ResourceLocation requiredAdvancement,
        ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        Ingredient inputIngredient,
        ItemStack outputItemStack
    )
    {
        final MidnightSolutionConvertingRecipe recipe = new MidnightSolutionConvertingRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            inputIngredient,
            outputItemStack
        );
        add(name, recipe);
    }
}
