package net.gourmand.core.datagen.recipes.tfc;

import com.redstoneguy10ls.lithiccoins.common.items.LCItems;
import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.CastingRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreMetals;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

@SuppressWarnings("SameParameterValue")
public interface CastingRecipes extends Recipes
{

    default void castingRecipes()
    {
        for (CoreMetals.MetalType metal : CoreMetals.MetalType.values())
        {
            casting(metal.name() + "_ingot", TFCItems.MOLDS.get(Metal.ItemType.INGOT), metal, 0.1f);
            casting(metal.name() + "_fire_ingot", TFCItems.FIRE_INGOT_MOLD, metal, 0f);
        }

        for (DyeColor color : DyeColor.values())
        {
            casting(
                    "molten_glass/" + color.getSerializedName(),
                    CoreItems.GLASS_MOLD.get().asItem(),
                    CoreFluids.COLORED_GLASS.get(color).getSource(),
                    CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get().asItem(),
                    800,
                    0.0f
            );

            casting(
                    "glass_pane/" + color.getSerializedName(),
                    CoreItems.GLASS_MOLD.get().asItem(),
                    CoreFluids.COLORED_GLASS.get(color).getSource(),
                    CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS_PANE.get(color),
                    50,
                    0.0f
            );
        }

        casting("molten_glass/clear", CoreItems.GLASS_MOLD.get().asItem(), CoreFluids.CLEAR_GLASS.getSource(), CoreBlocks.CLEAR_MOLTEN_GLASS.get().asItem(), 800, 0.0f);

        casting("glass_pane/clear", CoreItems.GLASS_MOLD.get().asItem(), CoreFluids.CLEAR_GLASS.getSource(), Blocks.GLASS_PANE, 50, 0.0f);

        for (Metal metalType : Metal.values())
        {
            remove(TerraFirmaCraft.MOD_ID + ":casting/" + metalType.getSerializedName()  + "_fire_ingot");
            casting(metalType.name() + "_fire_ingot", TFCItems.FIRE_INGOT_MOLD, metalType, 0f);

            for (Metal.ItemType type : Metal.ItemType.values())
                if (metalType.allParts() && metalType.tier() <= 6 && type != Metal.ItemType.INGOT && type.hasMold() && metalType != Metal.WROUGHT_IRON)
                    casting(metalType.name() + "_" + type.name(), CoreItems.FIRE_MOLDS.get(type).get(), metalType, TFCItems.METAL_ITEMS.get(metalType).get(type), units(type), 0f);
        }

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            if (metalType.getCoinMaterial() != null)
            {
                casting(
                        "coins/" + metalType.getSerializedName(),
                        LCItems.COIN_MOLD,
                        metalType.getFlowingFluid(),
                        new ItemStack(LCItems.BLANK_COINS.get(metalType.getCoinMaterial()), 4),
                        100,
                        0.1f
                );

                casting(
                        "coins/" + metalType.getSerializedName() + "_fire_mold",
                        LCItems.FIRE_COIN_MOLD,
                        metalType.getFlowingFluid(),
                        new ItemStack(LCItems.BLANK_COINS.get(metalType.getCoinMaterial()), 4),
                        100,
                        0.0f
                );
            }
        }
    }

    private void casting(String name, ItemLike item, Metal metal, float chance)
    {
        casting(name, item, metal, TFCItems.METAL_ITEMS.get(metal).get(Metal.ItemType.INGOT).get(), units(Metal.ItemType.INGOT), chance);
    }

    private void casting(String name, ItemLike item, Metal metal, ItemLike result, int units, float chance)
    {
        casting(name, item, fluidOf(metal), result, units, chance);
    }

    private void casting(String name, ItemLike item, CoreMetals.MetalType metal, float chance)
    {
        casting(name, item, metal, CoreItems.METAL_ITEMS.get(metal).get(Metal.ItemType.INGOT).get(), units(Metal.ItemType.INGOT), chance);
    }

    private void casting(String name, ItemLike item, CoreMetals.MetalType metal, ItemLike result, int units, float chance)
    {
        casting(name, item, fluidOf(metal), result, units, chance);
    }

    private void casting(String name, ItemLike item, Fluid fluid, ItemLike result, int units, float chance)
    {
        casting(name, item, fluid, new ItemStack(result), units, chance);
    }

    private void casting(String name, ItemLike item, Fluid fluid, ItemStack result, int units, float chance)
    {
        add(name, new CastingRecipe(Ingredient.of(item), SizedFluidIngredient.of(fluid, units), ItemStackProvider.of(result), chance));
    }
}
