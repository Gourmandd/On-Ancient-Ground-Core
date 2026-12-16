package net.gourmand.core.datagen.recipes.spectrum;

import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullBlock;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.recipe.spirit_instiller.SpiritInstillerRecipe;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.gourmand.core.datagen.recipes.Recipes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface SpiritInstillerRecipes extends Recipes
{
    default void spiritInstillerRecipes()
    {
        simple(
        "head_fusion/enderman_head",
            SpectrumCommon.locate("unlocks/head_fusion/nightdew_recipes"),
            IngredientStack.ofItems(SpectrumItems.NEOLITH.asItem(), 4),
            IngredientStack.ofItems(Blocks.ZOMBIE_HEAD.asItem()),
            IngredientStack.ofItems(SpectrumItems.NIGHTDEW_SPROUT.asItem(), 2),
            new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMAN)),
            800,
            4.0f
        );
    }

    private void simple
    (
        String name,
        ResourceLocation requiredAdvancement,
        IngredientStack centerIngredient,
        IngredientStack leftBowlIngredient,
        IngredientStack rightBowlIngredient,
        ItemStack output,
        int time,
        float experience
    )
    {
        recipe(
            name,
            requiredAdvancement,
            null,
            List.of(),
            centerIngredient,
            leftBowlIngredient,
            rightBowlIngredient,
            output,
            time,
            experience
        );
    }

    private void recipe
    (
        String name,
        ResourceLocation requiredAdvancement,
        ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        IngredientStack centerIngredient,
        IngredientStack leftBowlIngredient,
        IngredientStack rightBowlIngredient,
        ItemStack output,
        int time,
        float experience
    )
    {
        final SpiritInstillerRecipe recipe = new SpiritInstillerRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            centerIngredient,
            leftBowlIngredient,
            rightBowlIngredient,
            output,
            time,
            experience,
            false,
            false
        );
        add(name, recipe);
    }
}
