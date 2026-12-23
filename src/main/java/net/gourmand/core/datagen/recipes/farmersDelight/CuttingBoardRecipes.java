package net.gourmand.core.datagen.recipes.farmersDelight;

import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.common.blocks.soil.SoilBlockType;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.NonNullList;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;
import vectorwing.farmersdelight.common.crafting.ingredient.ChanceResult;

import java.util.Locale;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface CuttingBoardRecipes extends Recipes
{
    default void cuttingBoardRecipes()
    {
        generateRecycling();
    }

    private void generateRecycling()
    {
        for (Rock rockType : Rock.values())
        {
            cutting(
                "cutting/into_rock_brick/" + rockType.getSerializedName(),
                Ingredient.of(CoreTags.Items.CUTTING_INTO_ROCK_BRICK_TFC.get(rockType)),
                Ingredient.of(ItemTags.PICKAXES),
                new ItemStack(TFCItems.BRICKS.get(rockType)),
                0.5f,
                SoundEvents.STONE_BREAK
            );
        }

        for (SoilBlockType.Variant soilType : SoilBlockType.Variant.values())
        {
            cutting(
                "cutting/into_mud_brick/" + soilType.name().toLowerCase(Locale.ROOT),
                Ingredient.of(CoreTags.Items.CUTTING_INTO_MUD_BRICK.get(soilType)),
                Ingredient.of(ItemTags.PICKAXES),
                new ItemStack(soilType.mudBrick()),
                0.5f,
                SoundEvents.MUD_BRICKS_BREAK
            );
        }

        for (SandBlockType sandType : SandBlockType.values())
        {
            cutting(
                "cutting/into_sand/" + sandType.name().toLowerCase(Locale.ROOT),
                Ingredient.of(CoreTags.Items.CUTTING_INTO_SAND.get(sandType)),
                Ingredient.of(ItemTags.PICKAXES),
                new ItemStack(TFCBlocks.SAND.get(sandType)),
                0.5f,
                SoundEvents.SAND_BREAK
            );
        }

        cutting(
            "cutting/into_gypsum",
            Ingredient.of(CoreTags.Items.CUTTING_INTO_GYPSUM),
            Ingredient.of(ItemTags.PICKAXES),
            new ItemStack(TFCItems.ORES.get(Ore.GYPSUM)),
            0.5f,
            SoundEvents.STONE_BREAK
        );

        cutting(
            "cutting/into_alabaster_brick",
            Ingredient.of(CoreTags.Items.CUTTING_INTO_ALABASTER_BRICK),
            Ingredient.of(ItemTags.PICKAXES),
            new ItemStack(TFCItems.ALABASTER_BRICK),
            0.5f,
            SoundEvents.STONE_BREAK
        );
    }

    private void cutting(String name, Ingredient input, Ingredient tool, ItemStack result, float resultChance, @Nullable SoundEvent soundEvent)
    {
        ChanceResult chanceResult = new ChanceResult(result, resultChance);

        cutting(name, input, tool, NonNullList.of(chanceResult, chanceResult), soundEvent);
    }

    private void cutting(String name, Ingredient input, Ingredient tool, NonNullList<ChanceResult> results, @Nullable SoundEvent soundEvent)
    {
        add(name, new CuttingBoardRecipe("", input, tool, results, Optional.ofNullable(soundEvent)));
    }
}
