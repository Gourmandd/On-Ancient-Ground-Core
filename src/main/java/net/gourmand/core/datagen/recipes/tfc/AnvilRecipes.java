package net.gourmand.core.datagen.recipes.tfc;

import architectspalette.core.registry.APBlocks;
import architectspalette.core.registry.APItems;
import com.copycatsplus.copycats.CCBlocks;
import com.copycatsplus.copycats.CCItems;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.util.FLMetal;
import com.mrh0.createaddition.index.CAItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.tterrag.registrate.util.entry.BlockEntry;
import io.github.mortuusars.exposure.Exposure;
import net.dries007.tfc.common.component.forge.ForgeRule;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.AnvilRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreMetals;
import net.gourmand.core.registry.category.CoreOres;
import net.gourmand.core.registry.category.CoreSimpleItems;
import net.gourmand.core.util.modData.CauponaData;
import net.gourmand.core.util.modData.QuarkData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.stehschnitzel.shutter.init.BlockInit;
import org.violetmoon.quark.content.automation.module.IronRodModule;
import org.violetmoon.quark.content.automation.module.MetalButtonsModule;
import org.violetmoon.quark.content.building.module.GoldBarsModule;
import rbasamoyai.createbigcannons.index.CBCItems;

import java.util.List;

public interface AnvilRecipes extends Recipes
{
    int COPPER_TIER = Metal.COPPER.tier();
    int BRONZE_TIER = Metal.BRONZE.tier();
    int WROUGHT_IRON_TIER = Metal.WROUGHT_IRON.tier();
    int STEEL_TIER = Metal.STEEL.tier();


    default void anvilRecipes()
    {
        generateMetal();
        generateMisc();
        generateCopyCats();
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metal : CoreMetals.MetalType.values())
        {
            anvil(
                CoreItems.METAL_ITEMS.get(metal).get(Metal.ItemType.DOUBLE_INGOT).get(),
                metal.tier(),
                List.of(ForgeRule.HIT_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
                CoreItems.METAL_ITEMS.get(metal).get(Metal.ItemType.SHEET).get()
            );
            anvil(
                CoreItems.METAL_ITEMS.get(metal).get(Metal.ItemType.INGOT).get(),
                metal.tier(),
                List.of(ForgeRule.BEND_LAST, ForgeRule.DRAW_SECOND_LAST, ForgeRule.DRAW_THIRD_LAST),
                ItemStackProvider.of(CoreItems.METAL_ITEMS.get(metal).get(Metal.ItemType.ROD).get(), 2)
            );
        }

        anvil(
            CoreItems.ORES.get(CoreOres.METEORIC_IRON).get(),
            Metal.COPPER.tier(),
            List.of(ForgeRule.HIT_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT).get()
        );
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.SHEET).get(),
            Metal.WROUGHT_IRON.tier(),
            List.of(ForgeRule.BEND_THIRD_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.HIT_LAST),
            ItemStackProvider.of(CoreItems.WROUGHT_IRON_BUCKET.get())
        );
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.BRASS).get(Metal.ItemType.DOUBLE_SHEET).get(),
            Metal.BRONZE.tier(),
            List.of(ForgeRule.BEND_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            CoreItems.GLASS_MOLD.get()
        );
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.BRASS).get(Metal.ItemType.DOUBLE_SHEET).get(),
            Metal.BRONZE.tier(),
            List.of(ForgeRule.BEND_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            CoreItems.GLASS_PANE_MOLD.get()
        );
        anvil(
            FLItems.METAL_ITEMS.get(FLMetal.STAINLESS_STEEL).get(FLMetal.ItemType.DOUBLE_SHEET).get(),
            Metal.STEEL.tier(),
            List.of(ForgeRule.BEND_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST),
            CoreItems.SNOW_SHOVEL_HEAD.get()
        );
    }

    private void generateMisc()
    {
        //region Vanilla
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.ROD),
            STEEL_TIER,
            List.of(ForgeRule.HIT_ANY, ForgeRule.HIT_ANY, ForgeRule.PUNCH_ANY),
            new ItemStack(Items.CHAIN, 16)
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.DOUBLE_SHEET),
            COPPER_TIER,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.BEND_THIRD_LAST, ForgeRule.BEND_SECOND_LAST),
            Items.COPPER_TRAPDOOR
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            Items.IRON_TRAPDOOR
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_INGOT),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            Items.HEAVY_WEIGHTED_PRESSURE_PLATE
        );
        //endregion

        //region Caupona
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.DOUBLE_INGOT),
            COPPER_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.UPSET_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            CauponaData.References.Blocks.WOLF_STATUE.value()
        );
        //endregion

        //region Create
        doubleAnvil(
            Metal.CAST_IRON,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.HIT_LAST, ForgeRule.SHRINK_SECOND_LAST, ForgeRule.DRAW_ANY),
            CAItems.SPOOL,
            4
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.UPSET_ANY, ForgeRule.BEND_ANY, ForgeRule.BEND_LAST),
            CBCItems.BIG_CARTRIDGE_SHEET,
            8
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.UPSET_ANY, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_LAST),
            AllItems.CRAFTER_SLOT_COVER,
            4
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.BEND_ANY, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.HIT_LAST),
            AllBlocks.DESK_BELL,
            1
        );

        doubleAnvil(
            Metal.STEEL,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.BEND_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST),
            AllBlocks.CHUTE,
            4
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.DOUBLE_SHEET),
            STEEL_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST),
            new ItemStack(AllBlocks.ANDESITE_TUNNEL, 4)
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.BRASS).get(Metal.ItemType.DOUBLE_SHEET),
            BRONZE_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            AllItems.BRASS_HAND
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.DOUBLE_SHEET),
            STEEL_TIER,
            List.of(ForgeRule.PUNCH_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST),
            AllBlocks.ITEM_HATCH
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.DOUBLE_SHEET),
            STEEL_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.UPSET_ANY, ForgeRule.UPSET_THIRD_LAST),
            AllBlocks.MECHANICAL_HARVESTER
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.DOUBLE_SHEET),
            STEEL_TIER,
            List.of(ForgeRule.PUNCH_LAST, ForgeRule.BEND_ANY, ForgeRule.UPSET_ANY),
            AllBlocks.MECHANICAL_PLOUGH
        );

        anvil(
            AllBlocks.BRASS_BLOCK,
            BRONZE_TIER,
            List.of(ForgeRule.BEND_ANY, ForgeRule.PUNCH_ANY, ForgeRule.HIT_LAST),
            AllBlocks.PECULIAR_BELL
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.HIT_LAST, ForgeRule.BEND_ANY, ForgeRule.HIT_ANY),
            CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.SAW).get()
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.HIT_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            AllItems.WHISK
        );

        //scaffolds
        doubleAnvil(
            Metal.STEEL,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.BEND_ANY, ForgeRule.BEND_SECOND_LAST, ForgeRule.UPSET_LAST),
            AllBlocks.ANDESITE_SCAFFOLD,
            8
        );

        doubleAnvil(
            Metal.COPPER,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.BEND_ANY, ForgeRule.BEND_SECOND_LAST, ForgeRule.UPSET_LAST),
            AllBlocks.COPPER_SCAFFOLD,
            8
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.BEND_ANY, ForgeRule.BEND_SECOND_LAST, ForgeRule.UPSET_LAST),
            AllBlocks.BRASS_SCAFFOLD,
            8
        );

        //ladders
        doubleAnvil(
            Metal.STEEL,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.HIT_ANY, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.DRAW_LAST),
            AllBlocks.ANDESITE_LADDER,
            16
        );

        doubleAnvil(
            Metal.COPPER,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.HIT_ANY, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.DRAW_LAST),
            AllBlocks.COPPER_LADDER,
            16
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.HIT_ANY, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.DRAW_LAST),
            AllBlocks.BRASS_LADDER,
            16
        );

        //bars
        doubleAnvil(
            Metal.STEEL,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            AllBlocks.ANDESITE_BARS,
            8
        );

        doubleAnvil(
            Metal.COPPER,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            AllBlocks.COPPER_BARS,
            8
        );

        doubleAnvil(
            Metal.BRASS,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            AllBlocks.BRASS_BARS,
            8
        );
        //endregion

        //region AP
        doubleAnvil(
            Metal.WROUGHT_IRON,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            APBlocks.SHEET_METAL,
            10
        );

        anvil(
            APItems.NETHER_BRASS.get(),
            BRONZE_TIER,
            List.of(ForgeRule.PUNCH_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST),
            new ItemStack(APBlocks.NETHER_BRASS_CHAIN.get(), 8)
        );

        anvil(
            APItems.ENTWINE_ROD.get(),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            new ItemStack(APBlocks.ENTWINE_BARS.get(), 4)
        );

        anvil(
            APItems.SUNMETAL_BRICK.get(),
            BRONZE_TIER,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            new ItemStack(APBlocks.SUNMETAL_BARS.get(), 4)
        );
        //endregion

        //region Quark
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_INGOT),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.BEND_LAST, ForgeRule.UPSET_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            IronRodModule.iron_rod.asItem()
        );

        doubleAnvil(
            Metal.WROUGHT_IRON,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            MetalButtonsModule.iron_button.asItem(),
            4
        );

        doubleAnvil(
            Metal.GOLD,
            Metal.ItemType.INGOT,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            MetalButtonsModule.gold_button.asItem(),
            4
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.HIT_ANY, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.DRAW_LAST),
            new ItemStack(QuarkData.References.Blocks.IRON_LADDER.asItem(), 16)
        );

        doubleAnvil(
            Metal.GOLD,
            Metal.ItemType.SHEET,
            List.of(ForgeRule.UPSET_LAST, ForgeRule.PUNCH_SECOND_LAST, ForgeRule.PUNCH_THIRD_LAST),
            GoldBarsModule.gold_bars,
            8
        );
        //endregion

        //region Shutters
        anvil(
            TFCItems.METAL_ITEMS.get(Metal.GOLD).get(Metal.ItemType.DOUBLE_SHEET),
            COPPER_TIER,
            List.of(ForgeRule.DRAW_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            new ItemStack(BlockInit.GOLD_SHUTTER, 8)
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.DOUBLE_SHEET),
            COPPER_TIER,
            List.of(ForgeRule.DRAW_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            new ItemStack(BlockInit.COPPER_SHUTTER, 8)
        );

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.DRAW_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.HIT_THIRD_LAST),
            new ItemStack(BlockInit.IRON_SHUTTER, 8)
        );
        //endregion

        anvil(
            TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET),
            WROUGHT_IRON_TIER,
            List.of(ForgeRule.HIT_LAST, ForgeRule.BEND_ANY, ForgeRule.PUNCH_ANY),
            Exposure.Items.CAMERA.get()
        );
    }

    private void generateCopyCats()
    {
        List<BlockEntry<?>> blockList = List.of(
            CCBlocks.COPYCAT_BEAM,
            CCBlocks.COPYCAT_BLOCK,
            CCBlocks.COPYCAT_BOARD,
            CCBlocks.COPYCAT_BYTE,
            CCBlocks.COPYCAT_BYTE_PANEL,
            CCBlocks.COPYCAT_COGWHEEL,
            CCBlocks.COPYCAT_CORNER_SLICE,
            CCBlocks.COPYCAT_DOOR,
            CCBlocks.COPYCAT_FENCE,
            CCBlocks.COPYCAT_FENCE_GATE,
            CCBlocks.COPYCAT_FLAT_PANE,
            CCBlocks.COPYCAT_FLUID_PIPE,
            CCBlocks.COPYCAT_FOLDING_DOOR,
            CCBlocks.COPYCAT_GHOST_BLOCK,
            //CCBlocks.COPYCAT_GLASS_FLUID_PIPE, //has no item
            CCBlocks.COPYCAT_HALF_LAYER,
            CCBlocks.COPYCAT_HALF_PANEL,
            CCBlocks.COPYCAT_HEAVY_WEIGHTED_PRESSURE_PLATE,
            CCBlocks.COPYCAT_IRON_DOOR,
            CCBlocks.COPYCAT_IRON_TRAPDOOR,
            CCBlocks.COPYCAT_LADDER,
            CCBlocks.COPYCAT_LARGE_COGWHEEL,
            CCBlocks.COPYCAT_LAYER,
            CCBlocks.COPYCAT_LIGHT_WEIGHTED_PRESSURE_PLATE,
            CCBlocks.COPYCAT_PANE,
            CCBlocks.COPYCAT_SHAFT,
            CCBlocks.COPYCAT_SLAB,
            CCBlocks.COPYCAT_SLICE,
            CCBlocks.COPYCAT_SLIDING_DOOR,
            CCBlocks.COPYCAT_SLOPE,
            CCBlocks.COPYCAT_SLOPE_LAYER,
            CCBlocks.COPYCAT_STACKED_HALF_LAYER,
            CCBlocks.COPYCAT_STAIRS,
            CCBlocks.COPYCAT_STONE_BUTTON,
            CCBlocks.COPYCAT_STONE_PRESSURE_PLATE,
            CCBlocks.COPYCAT_TRAPDOOR,
            CCBlocks.COPYCAT_VERTICAL_HALF_LAYER,
            CCBlocks.COPYCAT_VERTICAL_SLICE,
            CCBlocks.COPYCAT_VERTICAL_SLOPE,
            CCBlocks.COPYCAT_VERTICAL_STAIRS,
            CCBlocks.COPYCAT_VERTICAL_STEP,
            CCBlocks.COPYCAT_WALL,
            CCBlocks.COPYCAT_WOODEN_BUTTON,
            CCBlocks.COPYCAT_WOODEN_PRESSURE_PLATE
        );

        for (BlockEntry<?> block : blockList)
        {
            copycat(block.get());
        }

        copycat(CCItems.COPYCAT_BOX);
        copycat(CCItems.COPYCAT_CATWALK);

        copycat(AllBlocks.COPYCAT_PANEL);
        copycat(AllBlocks.COPYCAT_STEP);
    }

    private void anvil(ItemLike input, int tier, List<ForgeRule> rules, ItemStack output)
    {
        anvil(Ingredient.of(input), tier, rules, ItemStackProvider.of(output));
    }

    private void anvil(ItemLike input, int tier, List<ForgeRule> rules, ItemLike output)
    {
        anvil(Ingredient.of(input), tier, rules, ItemStackProvider.of(output));
    }

    private void anvil(ItemLike input, int tier, List<ForgeRule> rules, ItemStackProvider output)
    {
        anvil(Ingredient.of(input), tier, rules, output);
    }

    private void anvil(Ingredient input, int tier, List<ForgeRule> rules, ItemStackProvider output)
    {
        add(new AnvilRecipe(input, tier, rules, false, output));
    }

    private void copycat(ItemLike output)
    {
        final int amount = 10;
        final List<ForgeRule> rules = List.of(ForgeRule.UPSET_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.BEND_THIRD_LAST);

        anvil(
            Ingredient.of(TFCItems.METAL_ITEMS.get(Metal.ZINC).get(Metal.ItemType.ROD)),
            Metal.ZINC.tier(),
            rules,
            ItemStackProvider.of(new ItemStack(output, amount)),
            "copycat/rod/" +  nameOf(output) + "_" + amount
        );

        anvil(
            Ingredient.of(TFCItems.METAL_ITEMS.get(Metal.ZINC).get(Metal.ItemType.INGOT)),
            Metal.ZINC.tier(),
            rules,
            ItemStackProvider.of(new ItemStack(output, amount * 2)),
            "copycat/ingot/" +  nameOf(output) + "_" + (amount * 2)
        );

        anvil(
            Ingredient.of(TFCItems.METAL_ITEMS.get(Metal.ZINC).get(Metal.ItemType.DOUBLE_INGOT)),
            Metal.ZINC.tier(),
            rules,
            ItemStackProvider.of(new ItemStack(output, amount * 4)),
            "copycat/double_ingot/" +  nameOf(output) + "_" + (amount * 4)
        );
    }

    private void doubleAnvil(Metal inputMetal, Metal.ItemType inputType, List<ForgeRule> rules, ItemLike output, int amount)
    {
        Metal.ItemType inputType2;

        switch (inputType)
        {
            case ROD -> inputType2 = Metal.ItemType.INGOT;
            case SHEET -> inputType2 = Metal.ItemType.DOUBLE_SHEET;
            case INGOT -> inputType2 = Metal.ItemType.DOUBLE_INGOT;
            default -> inputType2 = inputType;
        }

        anvil(
            "" + amount,
            TFCItems.METAL_ITEMS.get(inputMetal).get(inputType),
            inputMetal.tier(),
            rules,
            new ItemStack(output, amount)
        );

        anvil(
            "" + (amount * 2),
            TFCItems.METAL_ITEMS.get(inputMetal).get(inputType2),
            inputMetal.tier(),
            rules,
            new ItemStack(output, amount * 2)
        );
    }

    private void anvil(String suffix, ItemLike input, int tier, List<ForgeRule> rules, ItemStack output)
    {
        anvil(suffix, Ingredient.of(input), tier, rules, ItemStackProvider.of(output));
    }

    private void anvil(String suffix, Ingredient input, int tier, List<ForgeRule> rules, ItemStackProvider output)
    {
        add(nameOf(output.stack().getItem()) + "_" + suffix, new AnvilRecipe(input, tier, rules, false, output));
    }

    private void anvil(Ingredient input, int tier, List<ForgeRule> rules, ItemStackProvider output, String name)
    {
        add(name, new AnvilRecipe(input, tier, rules, false, output));
    }
}
