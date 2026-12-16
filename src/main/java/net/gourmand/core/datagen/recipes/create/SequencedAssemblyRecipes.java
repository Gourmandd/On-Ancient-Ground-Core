package net.gourmand.core.datagen.recipes.create;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreOres;
import net.gourmand.core.registry.category.CoreSimpleItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.concurrent.CompletableFuture;

public class SequencedAssemblyRecipes extends SequencedAssemblyRecipeGen
{

    public SequencedAssemblyRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        sequencedAssemblyRecipes();
    }

    public void sequencedAssemblyRecipes()
    {
        generateMetal();
        generateGlass();
    }

    private void generateMetal()
    {
        createRefinementRecipe("bloom", TFCItems.RAW_IRON_BLOOM.get(), TFCItems.REFINED_IRON_BLOOM.asItem());
        createRefinementRecipe("wrought_iron", TFCItems.REFINED_IRON_BLOOM.asItem(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT).asItem());
        createRefinementRecipe("meteoric_iron", CoreItems.ORES.get(CoreOres.METEORIC_IRON).get().asItem(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT).asItem());

        createRefinementRecipe("pig_iron", TFCItems.METAL_ITEMS.get(Metal.PIG_IRON).get(Metal.ItemType.INGOT).asItem(), TFCItems.METAL_ITEMS.get(Metal.HIGH_CARBON_STEEL).get(Metal.ItemType.INGOT).asItem());
        createRefinementRecipe("steel", TFCItems.METAL_ITEMS.get(Metal.HIGH_CARBON_STEEL).get(Metal.ItemType.INGOT).asItem(), TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.INGOT).asItem());

        createRefinementRecipe("black_steel", TFCItems.METAL_ITEMS.get(Metal.HIGH_CARBON_BLACK_STEEL).get(Metal.ItemType.INGOT).asItem(), TFCItems.METAL_ITEMS.get(Metal.BLACK_STEEL).get(Metal.ItemType.INGOT).asItem());
        createRefinementRecipe("red_steel", TFCItems.METAL_ITEMS.get(Metal.HIGH_CARBON_RED_STEEL).get(Metal.ItemType.INGOT).asItem(), TFCItems.METAL_ITEMS.get(Metal.RED_STEEL).get(Metal.ItemType.INGOT).asItem());
        createRefinementRecipe("blue_steel", TFCItems.METAL_ITEMS.get(Metal.HIGH_CARBON_BLUE_STEEL).get(Metal.ItemType.INGOT).asItem(), TFCItems.METAL_ITEMS.get(Metal.BLUE_STEEL).get(Metal.ItemType.INGOT).asItem());

        create("brass_mechanisms", b -> b
                .require(AllItems.BRASS_NUGGET)
                .transitionTo(AllItems.BRASS_NUGGET)
                .loops(2)
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(AllBlocks.LARGE_COGWHEEL)
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(AllItems.BRASS_NUGGET)
                )
                .addStep(PressingRecipe::new, r -> r.output(AllItems.BRASS_NUGGET))
                .addOutput(TFCItems.BRASS_MECHANISMS, 1)
        );

        create("torque_mechanism", b -> b
                .require(TFCItems.BRASS_MECHANISMS)
                .transitionTo(TFCItems.BRASS_MECHANISMS)
                .loops(2)
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(AllBlocks.COGWHEEL)
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(AllBlocks.LARGE_COGWHEEL)
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.ROD))
                )
                .addStep(PressingRecipe::new, r -> r)
                .addOutput(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.TORQUE_MECHANISM).get(), 1)
        );
    }

    private void generateGlass()
    {
        for (DyeColor color : DyeColor.values())
        {
            create("lens/" + color.getSerializedName(), b -> b
                    .require(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get())
                    .transitionTo(CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS_PANE.get(color))
                    .loops(3)
                    .addStep(DeployerApplicationRecipe::new, r -> r
                            .require(TFCItems.POWDERS.get(Powder.SODA_ASH))
                    )
                    .addStep(DeployerApplicationRecipe::new, r -> r
                            .require(TFCBlocks.BELLOWS).toolNotConsumed()
                    )
                    .addStep(DeployerApplicationRecipe::new, r -> r
                            .require(TFCItems.PADDLE).toolNotConsumed()
                    )
                    .addStep(DeployerApplicationRecipe::new, r -> r
                            .require(TFCItems.WOOL_CLOTH).toolNotConsumed()
                    )
                    .addStep(DeployerApplicationRecipe::new, r -> r
                            .require(TFCItems.GEM_SAW).toolNotConsumed()
                    )
                    .addOutput(CoreItems.COLORED_LENS.get(color).get(), 1)
            );
        }
        create("lens/clear", b -> b
                .require(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
                .transitionTo(CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS_PANE.get(DyeColor.WHITE))
                .loops(3)
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.POWDERS.get(Powder.SODA_ASH))
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCBlocks.BELLOWS).toolNotConsumed()
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.PADDLE).toolNotConsumed()
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.WOOL_CLOTH).toolNotConsumed()
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.GEM_SAW).toolNotConsumed()
                )
                .addOutput(TFCItems.LENS, 1)
        );

        createGlassBottle(
                "silica_bottle",
                TFCItems.SILICA_GLASS_BATCH.get(),
                TFCItems.SILICA_GLASS_BOTTLE.get(),
                CoreFluids.CLEAR_GLASS.getSource()
        );

        createGlassBottle(
                "hematitic_bottle",
                TFCItems.HEMATITIC_GLASS_BATCH.get(),
                TFCItems.HEMATITIC_GLASS_BOTTLE.get(),
                CoreFluids.COLORED_GLASS.get(DyeColor.ORANGE).getSource()
        );

        createGlassBottle(
                "olivine_bottle",
                TFCItems.OLIVINE_GLASS_BATCH.get(),
                TFCItems.OLIVINE_GLASS_BOTTLE.get(),
                CoreFluids.COLORED_GLASS.get(DyeColor.GREEN).getSource()
        );

        createGlassBottle(
                "volcanic_bottle",
                TFCItems.VOLCANIC_GLASS_BATCH.get(),
                TFCItems.VOLCANIC_GLASS_BOTTLE.get(),
                CoreFluids.COLORED_GLASS.get(DyeColor.BLUE).getSource()
        );
    }

    private void createRefinementRecipe(String name, Item input, Item output)
    {
        create("refine/" + name, b -> b
                .require(input)
                .transitionTo(input)
                .loops(5)
                .addStep(PressingRecipe::new, r -> r)
                .addOutput(output, 1)
        );
    }

    private void createGlassBottle(String name, Item input, Item output, Fluid fluidInput)
    {
        create("glass/" + name, b -> b
                .require(input)
                .transitionTo(input)
                .loops(3)
                .addStep(FillingRecipe::new, r -> r
                        .require(SizedFluidIngredient.of(fluidInput, 400))
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCBlocks.BELLOWS).toolNotConsumed()
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.JACKS).toolNotConsumed()
                )
                .addStep(DeployerApplicationRecipe::new, r -> r
                        .require(TFCItems.GEM_SAW).toolNotConsumed()
                )
                .addOutput(output, 1)
        );
    }
}
