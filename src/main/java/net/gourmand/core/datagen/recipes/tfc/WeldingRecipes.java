package net.gourmand.core.datagen.recipes.tfc;

import architectspalette.core.registry.APItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.WeldingRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.dries007.tfc.util.registry.RegistryMetal;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreMetals;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import static net.dries007.tfc.common.recipes.WeldingRecipe.Behavior.*;
import static net.dries007.tfc.util.Metal.*;

@SuppressWarnings("SameParameterValue")
public interface WeldingRecipes extends Recipes
{
    int COPPER_TIER = getMetalWeldingTier(COPPER);
    int STEEL_TIER = getMetalWeldingTier(STEEL);
    int WROUGHT_IRON_TIER = getMetalWeldingTier(WROUGHT_IRON);

    default void weldingRecipes()
    {
        generateMetal();
        generateMisc();
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            if (metalType.getLikeMetal().defaultParts())
            {
                weld(metalType, ItemType.INGOT, ItemType.INGOT, ItemType.DOUBLE_INGOT, IGNORE);
                weld(metalType, ItemType.SHEET, ItemType.SHEET, ItemType.DOUBLE_SHEET, IGNORE);
            }
            if (metalType.getLikeMetal().allParts())
            {
                weld(metalType, ItemType.UNFINISHED_HELMET, ItemType.SHEET, ItemType.HELMET, COPY_BEST);
                weld(metalType, ItemType.UNFINISHED_CHESTPLATE, ItemType.DOUBLE_SHEET, ItemType.CHESTPLATE, COPY_BEST);
                weld(metalType, ItemType.UNFINISHED_GREAVES, ItemType.SHEET, ItemType.GREAVES, COPY_BEST);
                weld(metalType, ItemType.UNFINISHED_BOOTS, ItemType.SHEET, ItemType.BOOTS, COPY_BEST);
                weld(metalType, ItemType.KNIFE_BLADE, ItemType.KNIFE_BLADE, ItemType.SHEARS, COPY_WORST);
            }
        }
    }

    private void generateMisc()
    {
        weld(TFCItems.LENS, TFCItems.LENS, AllItems.GOGGLES, COPPER_TIER);
        weld(TFCItems.METAL_ITEMS.get(COPPER).get(ItemType.CHESTPLATE), AllBlocks.FLUID_TANK, AllItems.COPPER_BACKTANK, COPPER_TIER);
        weld(TFCItems.METAL_ITEMS.get(COPPER).get(ItemType.BOOTS), TFCItems.METAL_ITEMS.get(STEEL).get(ItemType.INGOT), AllItems.COPPER_DIVING_BOOTS, STEEL_TIER);
        weld(
            Ingredient.of(TFCItems.METAL_ITEMS.get(COPPER).get(ItemType.HELMET)),
            Ingredient.of(CoreTags.Items.GLASS_PANES_CHEAP),
            AllItems.COPPER_DIVING_HELMET.asStack(),
            COPPER_TIER
        );

        weld(
            Ingredient.of(TFCItems.METAL_ITEMS.get(COPPER).get(ItemType.ROD)),
            Ingredient.of(Blocks.REDSTONE_TORCH),
            new ItemStack(AllItems.TRANSMITTER.asItem(), 2),
            COPPER_TIER
        );
        weld(
            Ingredient.of(Tags.Items.GLASS_BLOCKS_CHEAP),
            Ingredient.of(TFCItems.METAL_ITEMS.get(COPPER).get(ItemType.SHEET)),
            AllBlocks.FLUID_TANK.asStack(),
            COPPER_TIER
        );
        weld(
            Ingredient.of(TFCItems.METAL_ITEMS.get(WROUGHT_IRON).get(ItemType.INGOT)),
            Ingredient.of(Items.ENDER_PEARL),
            new ItemStack(APItems.ENTWINE_ROD.get(), 8),
            WROUGHT_IRON_TIER
        );
        weld(
            Ingredient.of(TFCItems.METAL_ITEMS.get(WROUGHT_IRON).get(ItemType.SHEET)),
            Ingredient.of(AllItems.POLISHED_ROSE_QUARTZ),
            new ItemStack(AllItems.ELECTRON_TUBE.asItem(), 2),
            WROUGHT_IRON_TIER
        );
    }

    private static int getMetalWeldingTier(RegistryMetal metal)
    {
        return metal.toolTier().level() - 1;
    }

    private void weld(CoreMetals.MetalType metal, ItemType input1, ItemType input2, ItemType output, WeldingRecipe.Behavior behavior)
    {
        add(
            new WeldingRecipe(
                    ingredientOf(metal, input1),
                    ingredientOf(metal, input2),
                    getMetalWeldingTier(metal),
                    ItemStackProvider.of(CoreItems.METAL_ITEMS.get(metal).get(output).get()),
                    behavior
            )
        );
    }

    private void weld(ItemLike input1, ItemLike input2, ItemLike output, int tier)
    {
        weld(Ingredient.of(input1), Ingredient.of(input2), new ItemStack(output), tier);
    }

    private void weld(Ingredient input1, Ingredient input2, ItemStack output, int tier)
    {
        weld(input1, input2, output, tier, IGNORE);
    }

    private void weld(Ingredient input1, Ingredient input2, ItemStack output, int tier, WeldingRecipe.Behavior behavior)
    {
        add(
            new WeldingRecipe(
                    input1,
                    input2,
                    tier,
                    ItemStackProvider.of(output),
                    behavior
            )
        );
    }
}
