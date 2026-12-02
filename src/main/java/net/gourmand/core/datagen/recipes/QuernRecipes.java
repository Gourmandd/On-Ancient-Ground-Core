package net.gourmand.core.datagen.recipes;

import com.simibubi.create.AllItems;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.blocks.GroundcoverBlockType;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.QuernRecipe;
import net.dries007.tfc.common.recipes.ingredients.AndIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.dries007.tfc.common.recipes.outputs.CopyFoodModifier;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreOres;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import rbasamoyai.createbigcannons.index.CBCItems;

public interface QuernRecipes extends Recipes
{

    default void quernRecipes()
    {
        generateSpectrum();
        generateMisc();
    }

    private void generateSpectrum()
    {
        // TODO: when porting more stuff
        //addFood(SpectrumItems.AMARANTH_GRAINS.asItem(), FLOUR);

        add(SpectrumItems.TOPAZ_SHARD.asItem(), SpectrumItems.TOPAZ_POWDER.asItem(), 2);
        add(Items.AMETHYST_SHARD.asItem(), SpectrumItems.AMETHYST_POWDER.asItem(), 2);
        add(SpectrumItems.CITRINE_SHARD.asItem(), SpectrumItems.CITRINE_POWDER.asItem(), 2);
        add(SpectrumItems.ONYX_SHARD.asItem(), SpectrumItems.ONYX_POWDER.asItem(), 2);
        add(SpectrumItems.MOONSTONE_SHARD.asItem(), SpectrumItems.MOONSTONE_POWDER.asItem(), 2);

        add(SpectrumBlocks.QUITOXIC_REEDS.asItem(), SpectrumItems.QUITOXIC_POWDER.asItem(), 2);
    }

    default void generateMisc()
    {
        for (DyeColor color : DyeColor.values())
        {
            add(CategoryUtil.Color.TO_CONCRETE.get(color).asItem(), CategoryUtil.Color.TO_CONCRETE_POWDER.get(color).asItem());
        }

        add("4", Blocks.OBSIDIAN.asItem(), AllItems.POWDERED_OBSIDIAN.asItem(), 4);
        add(TFCBlocks.GROUNDCOVER.get(GroundcoverBlockType.OBSIDIAN_SHARD).asItem(), AllItems.POWDERED_OBSIDIAN.asItem(), 1);
        add(CBCItems.HARDENED_NITRO.asItem(), CBCItems.NITROPOWDER.asItem(), 2);
        add(CoreItems.ORES.get(CoreOres.BAUXITE).get(), TFCItems.POWDERS.get(Powder.KAOLINITE).get(), 4);
    }

    private Ingredient notRotten(ItemLike input)
    {
        return AndIngredient.of(Ingredient.of(input), NotRottenIngredient.INSTANCE);
    }

    private void addFood(Item grain, Item flour)
    {
        add(notRotten(grain), ItemStackProvider.of(new ItemStack(flour), CopyFoodModifier.INSTANCE));
    }

    private void add(Item input, Item output)
    {
        add(input, output, 1);
    }

    private void add(Item input, Item output, int count)
    {
        add(Ingredient.of(input), ItemStackProvider.of(output, count));
    }

    private void add(String suffix, Item input, Item output, int count)
    {
        add(new QuernRecipe(Ingredient.of(input), ItemStackProvider.of(output, count)), suffix);
    }

    private void add(Ingredient input, ItemStackProvider output)
    {
        add(new QuernRecipe(input, output));
    }

    private void add(QuernRecipe recipe, String suffix)
    {
        add(nameOf(recipe) + "_" + suffix, recipe);
    }
}
