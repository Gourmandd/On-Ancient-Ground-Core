package net.gourmand.core.datagen.providers.tags;


import architectspalette.core.registry.APTags;
import com.simibubi.create.AllBlocks;
import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.registries.SpectrumBlockTags;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.rock.RockCategory;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.CoreHelpers;
import net.gourmand.core.util.data.RegistryOre;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class BuiltinBlockTags extends TagsProvider<Block>
{

    public BuiltinBlockTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.BLOCK, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider)
    {
        generateOre();
        generateCrop();
        generateMetal();
        generateRock();
        generateWood();
        generateGemstones();
        generateMisc();
    }

    private void generateOre()
    {
        final TagKey<Block> SHIMMERSTONE_ORES = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "shimmerstone_ores"));
        // adds #c:ores to this tag to be able to isolate and get ore blocks.
        tag(TFCTags.Blocks.BREAKS_WHEN_ISOLATED).addTag(Tags.Blocks.ORES);

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                for (TFCOres oreType : TFCOres.values())
                {
                    if (oreType.hasBlock())
                    {
                        if (oreType.isGraded())
                        {
                            addGradedOreTags(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES, oreType, rockType);
                        }
                        else
                        {
                            addOreTags(CoreBlocks.CUSTOM_ROCK_TFC_ORES, oreType, rockType);
                        }
                    }
                }
            }
        }

        for (CoreOres oreType : CoreOres.values())
        {
            if (!oreType.hasBlock())
            {
                ResourceKey<Block> key = CoreBlocks.BASIC_ORES.get(oreType).getKey();
                tag(Tags.Blocks.ORES).add(key);
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
                tag(TFCTags.Blocks.PROSPECTABLE).add(key);
            }
            else
            {
                for (CoreRocks rockType : CoreRocks.values())
                {
                    if (rockType.hasOres())
                    {
                        if (oreType.isGraded())
                        {
                            addGradedOreTags(CoreBlocks.CUSTOM_ROCK_GRADED_ORES, oreType, rockType);
                        }
                        else
                        {
                            addOreTags(CoreBlocks.CUSTOM_ROCK_ORES, oreType, rockType);
                        }
                    }
                }
                for (Rock rockType : Rock.values())
                {
                    if (oreType.isGraded())
                    {
                        addGradedOreTags(CoreBlocks.GRADED_ORES, oreType, rockType);
                    }
                    else
                    {
                        addOreTags(CoreBlocks.ORES, oreType, rockType);
                    }
                }
            }
        }

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                tag(SpectrumBlockTags.AZURITE_ORES).add(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.AZURITE).getKey());
                tag(SHIMMERSTONE_ORES).add(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.SHIMMERSTONE).getKey());
                add(CoreBlocks.ORE_DEPOSITS.get(rockType), List.of(TFCTags.Blocks.CAN_LANDSLIDE, BlockTags.MINEABLE_WITH_SHOVEL));
            }
        }

        for (Rock rockType : Rock.values())
        {
            tag(SpectrumBlockTags.AZURITE_ORES).add(CoreBlocks.ORES.get(rockType).get(CoreOres.AZURITE).getKey());
            tag(SHIMMERSTONE_ORES).add(CoreBlocks.ORES.get(rockType).get(CoreOres.SHIMMERSTONE).getKey());
        }
    }

    private void generateCrop()
    {
        add(CoreBlocks.FRUIT_TREE_LEAVES,
            List.of(
                BlockTags.LEAVES,
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.FRUIT_TREE_LEAVES
            )
        );

        add(CoreBlocks.FRUIT_TREE_SAPLINGS,
            List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.FRUIT_TREE_SAPLING
            )
        );

        add(CoreBlocks.FRUIT_TREE_GROWING_BRANCHES,
            List.of(
                BlockTags.MINEABLE_WITH_AXE,
                TFCTags.Blocks.FRUIT_TREE_BRANCH
            )
        );

        add(CoreBlocks.FRUIT_TREE_BRANCHES,
            List.of(
                BlockTags.MINEABLE_WITH_AXE,
                TFCTags.Blocks.FRUIT_TREE_BRANCH
            )
        );

        add(CoreBlocks.CROPS,
            List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE
            )
        );

        add(CoreBlocks.WILD_CROPS,
            List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE
            )
        );

        add(CoreBlocks.DEAD_CROPS,
            List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE
            )
        );
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(BlockTags.SLABS).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB).getKey());
            tag(BlockTags.STAIRS).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS).getKey());

            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK).getKey());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB).getKey());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS).getKey());
        }

        /*
        Stream.of(CoreMetals.BlockType.values()).forEach(type -> {
            Stream.of(CoreMetals.MetalType.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    if (type.isStair()){
                        tag(BlockTags.STAIRS).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    if (type.isSlab()){
                        tag(BlockTags.SLABS).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                }
            });

            Stream.of(Metal.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    if (type.isStair()){
                        tag(BlockTags.STAIRS).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    if (type.isSlab()){
                        tag(BlockTags.SLABS).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                }
            });
        });
        */
    }

    private void generateRock()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {
            for (Rock.BlockType blockType : Rock.BlockType.values())
            {
                if (rockType.hasVariant(blockType) && blockType != Rock.BlockType.GRAVEL)
                {
                    if (blockType.hasVariants())
                    {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).stair().getKey());
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).slab().getKey());
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).wall().getKey());
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getKey());
                    }
                    else
                    {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getKey());
                    }
                }
            }
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey());
            tag(SpectrumBlockTags.C_INFESTED_BLOCKS).add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey());

            tag(TFCTags.Blocks.CAN_COLLAPSE)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE).getKey())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey())
                .add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey())
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            tag(Tags.Blocks.STONES)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey())
                .add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey())
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            tag(TFCTags.Blocks.STONES_RAW)
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            tag(TFCTags.Blocks.BREAKS_WHEN_ISOLATED)
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            tag(TFCTags.Blocks.CAN_START_COLLAPSE)
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            tag(TFCTags.Blocks.CAN_TRIGGER_COLLAPSE)
                .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey());

            tag(TFCTags.Blocks.STONES_SPIKE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE).getKey());
            tag(TFCTags.Blocks.STONES_HARDENED).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey());

            tag(TFCTags.Blocks.CAN_LANDSLIDE)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            tag(Tags.Blocks.COBBLESTONES_NORMAL)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey());

            tag(Tags.Blocks.COBBLESTONES_MOSSY)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            tag(Tags.Blocks.COBBLESTONES)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            tag(BlockTags.STAIRS)
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).stair().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).stair().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).stair().getKey());

            tag(BlockTags.SLABS)
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).slab().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).slab().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).slab().getKey());

            tag(BlockTags.WALLS)
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).wall().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).wall().getKey())
                .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).wall().getKey());

            tag(BlockTags.STONE_BRICKS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).getKey());
            tag(TFCTags.Blocks.AQUEDUCTS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT).getKey());
            tag(Tags.Blocks.GRAVELS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey());
            tag(BlockTags.MINEABLE_WITH_SHOVEL).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey());

            tag(TFCTags.Blocks.STONES_LOOSE)
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE).getKey())
                .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE).getKey());

            if (rockType.hasVariants())
            {
                tag(BlockTags.STONE_BRICKS)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BRICKS).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED).getKey());

                tag(TFCTags.Blocks.STONES_SMOOTH).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SMOOTH).getKey());

                tag(BlockTags.STAIRS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).stair().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).stair().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).stair().getKey());

                tag(BlockTags.SLABS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).slab().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).slab().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).slab().getKey());

                tag(BlockTags.WALLS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).wall().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).wall().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).wall().getKey());

                tag(BlockTags.PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());
                tag(BlockTags.STONE_PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());
                tag(TFCTags.Blocks.STONES_PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());

                tag(BlockTags.STONE_BUTTONS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON).getKey());
                tag(BlockTags.BUTTONS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON).getKey());
            }

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.MAGMA_BLOCKS.get(rockType).getKey());
            }
        }

        for (Rock rockType : Rock.values())
        {
            tag(SpectrumBlockTags.C_INFESTED_BLOCKS).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            tag(TFCTags.Blocks.CAN_COLLAPSE).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            tag(Tags.Blocks.STONES).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
        }
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            tag(BlockTags.MINEABLE_WITH_AXE)
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.VERTICAL_SUPPORT).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.HORIZONTAL_SUPPORT).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SCRIBING_TABLE).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SEWING_TABLE).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SLUICE).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TOOL_RACK).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SHELF).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.LOOM).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL).getKey());

            tag(TFCTags.Blocks.SUPPORT_BEAMS)
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.VERTICAL_SUPPORT).getKey())
                .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.HORIZONTAL_SUPPORT).getKey());

            tag(TFCTags.Blocks.CAN_BE_SNOW_PILED).add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG).getKey());

            tag(TFCTags.Blocks.CLOCK_READABLE).add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL).getKey());
        }

        add(CoreBlocks.SPECTRUM_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));
        add(CoreBlocks.TFC_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));
        add(CoreBlocks.AFC_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));

        for (Wood woodType : Wood.values())
        {
            tag(BlockTags.LOGS_THAT_BURN).addTag(CoreTags.Blocks.TFC_LOGS.get(woodType));
        }
    }

    private void generateGemstones()
    {
        //TODO: give our gemstones the proper tags. Like for clusters, budding blocks and so on.

        tag(CoreTags.Blocks.GEMSTONE_BLOCKS)
            .add(CoreHelpers.getBlockKey(Blocks.AMETHYST_BLOCK))
            .add(SpectrumBlocks.TOPAZ_BLOCK.getKey())
            .add(SpectrumBlocks.CITRINE_BLOCK.getKey())
            .add(SpectrumBlocks.ONYX_BLOCK.getKey())
            .add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());

        tag(TFCTags.Blocks.CAN_LANDSLIDE)
            .add(SpectrumBlocks.TOPAZ_POWDER_BLOCK.getKey())
            .add(SpectrumBlocks.AMETHYST_POWDER_BLOCK.getKey())
            .add(SpectrumBlocks.CITRINE_POWDER_BLOCK.getKey())
            .add(SpectrumBlocks.ONYX_POWDER_BLOCK.getKey())
            .add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());
    }

    private void generateMisc()
    {
        tag(TFCTags.Blocks.CHARCOAL_FORGE_INVISIBLE).add(AllBlocks.BASIN.getKey());

        tag(CoreTags.Blocks.SNOW_SHOVEL_MINEABLE).add(
            CoreHelpers.getBlockKey(Blocks.SNOW),
            CoreHelpers.getBlockKey(Blocks.SNOW_BLOCK),
            TFCBlocks.SNOW_PILE.key(),
            SpectrumBlocks.ASH.getKey(),
            SpectrumBlocks.ASH_PILE.getKey()
        );

        for (CoreClay clayType : CoreClay.values())
        {

            if (CoreClay.BlockType.CLAY_BLOCK.hasClayType(clayType))
            {

                tag(BlockTags.MINEABLE_WITH_SHOVEL)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                tag(TFCTags.Blocks.HALOPHYTE_PLANTABLE_ON)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                tag(TFCTags.Blocks.GRASS_PLANTABLE_ON)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                tag(TFCTags.Blocks.SEA_BUSH_PLANTABLE_ON)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());
            }

            if (CoreClay.BlockType.BRICKS.hasClayType(clayType))
            {

                tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).getKey())
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).stair().getKey())
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).slab().getKey())
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).wall().getKey());

                tag(BlockTags.WALLS)
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).wall().getKey());

                tag(BlockTags.SLABS)
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).slab().getKey());

                tag(BlockTags.STAIRS)
                    .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).stair().getKey());
            }

            if (CoreClay.BlockType.LARGE_VESSEL.hasClayType(clayType))
            {
                tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL).getKey());

                tag(TFCTags.Blocks.PET_SITS_ON)
                    .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL).getKey());
            }
        }

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(CoreBlocks.CLEAR_MOLTEN_GLASS.getKey())
            .add(CoreBlocks.CLEAR_LEAD_GLASS.getKey())
            .add(CoreBlocks.CLEAR_LEAD_GLASS_PANE.getKey())
            .add(CoreBlocks.LEAD_BULB_BLOCK.getKey());

        add(CoreBlocks.COLOURED_LEAD_GLASS, List.of(BlockTags.MINEABLE_WITH_PICKAXE));
        add(CoreBlocks.COLOURED_LEAD_GLASS_PANE, List.of(BlockTags.MINEABLE_WITH_PICKAXE));
        add(CoreBlocks.COLORED_MOLTEN_GLASS, List.of(BlockTags.MINEABLE_WITH_PICKAXE));

        tag(BlockTags.DIRT)
            .addTag(TFCTags.Blocks.PATHS)
            .addTag(TFCTags.Blocks.GRASS);

        tag(BlockTags.BEACON_BASE_BLOCKS)
            .add(getKey(Blocks.COPPER_BLOCK))
            .add(getKey(Blocks.EXPOSED_COPPER))
            .add(getKey(Blocks.WEATHERED_COPPER))
            .add(getKey(Blocks.OXIDIZED_COPPER))
            .add(getKey(Blocks.WAXED_COPPER_BLOCK))
            .add(getKey(Blocks.WAXED_EXPOSED_COPPER))
            .add(getKey(Blocks.WAXED_WEATHERED_COPPER))
            .add(getKey(Blocks.WAXED_OXIDIZED_COPPER));

        tag(TFCTags.Blocks.BUSH_PLANTABLE_ON)
            .add(SpectrumBlocks.SHALE_CLAY.getKey())
            .add(SpectrumBlocks.SHIMMEL.getKey())
            .add(SpectrumBlocks.SLUSH.getKey())
            .add(SpectrumBlocks.BLACK_MATERIA.getKey())
            .add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey())
            .add(SpectrumBlocks.OVERGROWN_SLUSH.getKey())
            .add(SpectrumBlocks.SAWBLADE_GRASS.getKey())
            .add(SpectrumBlocks.PYRITE.getKey())
            .add(SpectrumBlocks.ROCK_CRYSTAL.getKey())
            .add(SpectrumBlocks.ASH.getKey());

        tag(TFCTags.Blocks.LIT_BY_DROPPED_TORCH)
            .add(TFCBlocks.PLANTS.get(Plant.PAMPAS_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.BEACHGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.BLUEGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.BROMEGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.FOUNTAIN_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.ORCHARD_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.RYEGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.SCUTCH_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.TIMOTHY_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.RADDIA_GRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.CORDGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.SWITCHGRASS).key())
            .add(TFCBlocks.PLANTS.get(Plant.TALL_FESCUE_GRASS).key())
            .addTag(BlockTags.FLOWERS)
            .add(TFCBlocks.LIGNITE.key())
            .add(TFCBlocks.BITUMINOUS_COAL.key())
            .add(CoreBlocks.BASIC_ORES.get(CoreOres.ANTHRACITE).getKey());
    }

    //region methods
    protected ResourceKey<Block> getKey(Block block)
    {
        return CoreHelpers.getBlockKey(block);
    }

    protected void add(Map<?, DeferredHolder<Block, Block>> map, List<TagKey<Block>> tags)
    {
        for (DeferredHolder<Block, Block> block : map.values())
        {
            for (TagKey<Block> tag : tags)
            {
                tag(tag).add(block.getKey());
            }
        }
    }

    private <T1 extends RegistryRock, T2 extends Ore> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        ResourceKey<Block> key = map.get(rock).get(ore).getKey();
        tag(BlockTags.NEEDS_STONE_TOOL).add(key);
        tag(Tags.Blocks.ORES).add(key);
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
        tag(TFCTags.Blocks.PROSPECTABLE).add(key);
    }

    private <T1 extends RegistryRock, T2 extends RegistryOre> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        ResourceKey<Block> key = map.get(rock).get(ore).getKey();
        tag(BlockTags.NEEDS_STONE_TOOL).add(key);
        tag(Tags.Blocks.ORES).add(key);
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
        tag(TFCTags.Blocks.PROSPECTABLE).add(key);
    }

    private <T1 extends RegistryRock, T2 extends RegistryOre, T3 extends CoreOres.Grade> void addGradedOreTags(Map<T1, Map<T2, Map<T3, DeferredHolder<Block, Block>>>> map, T2 ore, T1 rock)
    {
        for (CoreOres.Grade grade : CoreOres.Grade.values())
        {
            ResourceKey<Block> key = map.get(rock).get(ore).get(grade).getKey();
            tag(BlockTags.NEEDS_STONE_TOOL).add(key);
            tag(Tags.Blocks.ORES).add(key);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
            tag(TFCTags.Blocks.PROSPECTABLE).add(key);
        }
    }
    //endregion
}
