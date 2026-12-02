package net.gourmand.core.datagen.providers;


import architectspalette.core.registry.APTags;
import com.simibubi.create.AllBlocks;
import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.registries.SpectrumBlockTags;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.rock.RockCategory;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.data.RegistryOre;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class BuiltinBlockTags extends TagsProvider<Block>
{
    private final ExistingFileHelper.IResourceType resourceType;

    public BuiltinBlockTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.BLOCK, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
        this.resourceType = new ExistingFileHelper.ResourceType(PackType.SERVER_DATA, ".json", Registries.tagsDirPath(registryKey));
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
        this.tag(TFCTags.Blocks.BREAKS_WHEN_ISOLATED).addTag(Tags.Blocks.ORES);

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                for (Ore oreType : Ore.values())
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
                this.tag(Tags.Blocks.ORES).add(key);
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
                this.tag(TFCTags.Blocks.PROSPECTABLE).add(key);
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
                this.tag(SpectrumBlockTags.AZURITE_ORES).add(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.AZURITE).getKey());
                this.tag(SHIMMERSTONE_ORES).add(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.SHIMMERSTONE).getKey());
                add(CoreBlocks.ORE_DEPOSITS.get(rockType), List.of(TFCTags.Blocks.CAN_LANDSLIDE, BlockTags.MINEABLE_WITH_SHOVEL));
            }
        }

        for (Rock rockType : Rock.values())
        {
            this.tag(SpectrumBlockTags.AZURITE_ORES).add(CoreBlocks.ORES.get(rockType).get(CoreOres.AZURITE).getKey());
            this.tag(SHIMMERSTONE_ORES).add(CoreBlocks.ORES.get(rockType).get(CoreOres.SHIMMERSTONE).getKey());
        }
    }

    private void generateCrop()
    {
        add(CoreBlocks.FRUIT_TREE_LEAVES, List.of(
                BlockTags.LEAVES,
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.FRUIT_TREE_LEAVES)
        );

        add(CoreBlocks.FRUIT_TREE_SAPLINGS, List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.FRUIT_TREE_SAPLING)
        );

        add(CoreBlocks.FRUIT_TREE_GROWING_BRANCHES, List.of(
                BlockTags.MINEABLE_WITH_AXE,
                TFCTags.Blocks.FRUIT_TREE_BRANCH)
        );

        add(CoreBlocks.FRUIT_TREE_BRANCHES, List.of(
                BlockTags.MINEABLE_WITH_AXE,
                TFCTags.Blocks.FRUIT_TREE_BRANCH)
        );

        add(CoreBlocks.CROPS, List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE)
        );

        add(CoreBlocks.WILD_CROPS, List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE)
        );

        add(CoreBlocks.DEAD_CROPS, List.of(
                BlockTags.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_HOE,
                TFCTags.Blocks.MINEABLE_WITH_KNIFE,
                TFCTags.Blocks.MINEABLE_WITH_SCYTHE)
        );
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            this.tag(BlockTags.SLABS).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB).getKey());
            this.tag(BlockTags.STAIRS).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS).getKey());

            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK).getKey());
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB).getKey());
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS).getKey());
        }

        /*
        Stream.of(CoreMetals.BlockType.values()).forEach(type -> {
            Stream.of(CoreMetals.MetalType.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    if (type.isStair()){
                        this.tag(BlockTags.STAIRS).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    if (type.isSlab()){
                        this.tag(BlockTags.SLABS).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                }
            });

            Stream.of(Metal.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    if (type.isStair()){
                        this.tag(BlockTags.STAIRS).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    if (type.isSlab()){
                        this.tag(BlockTags.SLABS).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
                    }

                    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type).getKey());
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
                        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).stair().getKey());
                        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).slab().getKey());
                        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).wall().getKey());
                        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getKey());
                    }
                    else
                    {
                        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getKey());
                    }
                }
            }
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey());
            this.tag(SpectrumBlockTags.C_INFESTED_BLOCKS).add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey());

            this.tag(TFCTags.Blocks.CAN_COLLAPSE)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey())
                    .add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey())
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            this.tag(Tags.Blocks.STONES)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey())
                    .add(CoreBlocks.INFESTED_ROCK.get(rockType).getKey())
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            this.tag(TFCTags.Blocks.STONES_RAW)
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            this.tag(TFCTags.Blocks.BREAKS_WHEN_ISOLATED)
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            this.tag(TFCTags.Blocks.CAN_START_COLLAPSE)
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key());

            this.tag(TFCTags.Blocks.CAN_TRIGGER_COLLAPSE)
                    .add(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).key())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey());

            this.tag(TFCTags.Blocks.STONES_SPIKE).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE).getKey());
            this.tag(TFCTags.Blocks.STONES_HARDENED).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED).getKey());

            this.tag(TFCTags.Blocks.CAN_LANDSLIDE)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            this.tag(Tags.Blocks.COBBLESTONES_NORMAL)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey());

            this.tag(Tags.Blocks.COBBLESTONES_MOSSY)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            this.tag(Tags.Blocks.COBBLESTONES)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).getKey());

            this.tag(BlockTags.STAIRS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).stair().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).stair().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).stair().getKey());

            this.tag(BlockTags.SLABS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).slab().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).slab().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).slab().getKey());

            this.tag(BlockTags.WALLS)
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).wall().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).wall().getKey())
                    .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).wall().getKey());

            this.tag(BlockTags.STONE_BRICKS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).getKey());
            this.tag(TFCTags.Blocks.AQUEDUCTS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT).getKey());
            this.tag(Tags.Blocks.GRAVELS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey());
            this.tag(BlockTags.MINEABLE_WITH_SHOVEL).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL).getKey());

            this.tag(TFCTags.Blocks.STONES_LOOSE)
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE).getKey())
                    .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE).getKey());

            if (rockType.hasVariants())
            {
                this.tag(BlockTags.STONE_BRICKS)
                        .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BRICKS).getKey())
                        .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).getKey())
                        .add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED).getKey());

                this.tag(TFCTags.Blocks.STONES_SMOOTH).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SMOOTH).getKey());

                this.tag(BlockTags.STAIRS)
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).stair().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).stair().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).stair().getKey());

                this.tag(BlockTags.SLABS)
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).slab().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).slab().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).slab().getKey());

                this.tag(BlockTags.WALLS)
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).wall().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).wall().getKey())
                        .add(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).wall().getKey());

                this.tag(BlockTags.PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());
                this.tag(BlockTags.STONE_PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());
                this.tag(TFCTags.Blocks.STONES_PRESSURE_PLATES).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getKey());

                this.tag(BlockTags.STONE_BUTTONS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON).getKey());
                this.tag(BlockTags.BUTTONS).add(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON).getKey());
            }

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.MAGMA_BLOCKS.get(rockType).getKey());
            }
        }

        for (Rock rockType : Rock.values())
        {
            this.tag(SpectrumBlockTags.C_INFESTED_BLOCKS).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            this.tag(TFCTags.Blocks.CAN_COLLAPSE).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
            this.tag(Tags.Blocks.STONES).add(CoreBlocks.INFESTED_TFC_ROCK.get(rockType).getKey());
        }
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            this.tag(BlockTags.MINEABLE_WITH_AXE)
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

            this.tag(TFCTags.Blocks.SUPPORT_BEAMS)
                    .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.VERTICAL_SUPPORT).getKey())
                    .add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.HORIZONTAL_SUPPORT).getKey());

            this.tag(TFCTags.Blocks.CAN_BE_SNOW_PILED).add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG).getKey());

            this.tag(TFCTags.Blocks.CLOCK_READABLE).add(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL).getKey());
        }

        add(CoreBlocks.SPECTRUM_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));
        add(CoreBlocks.TFC_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));
        add(CoreBlocks.AFC_WOOD_BOARDS, List.of(BlockTags.MINEABLE_WITH_AXE, APTags.BOARDS));
    }

    private void generateGemstones()
    {
        //TODO: give our gemstones the proper tags. Like for clusters, budding blocks and so on.

        this.tag(CoreTags.Blocks.GEMSTONE_BLOCKS)
                .add(Blocks.AMETHYST_BLOCK.builtInRegistryHolder().key())
                .add(SpectrumBlocks.TOPAZ_BLOCK.getKey())
                .add(SpectrumBlocks.CITRINE_BLOCK.getKey())
                .add(SpectrumBlocks.ONYX_BLOCK.getKey())
                .add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());

        this.tag(TFCTags.Blocks.CAN_LANDSLIDE)
                .add(SpectrumBlocks.TOPAZ_POWDER_BLOCK.getKey())
                .add(SpectrumBlocks.AMETHYST_POWDER_BLOCK.getKey())
                .add(SpectrumBlocks.CITRINE_POWDER_BLOCK.getKey())
                .add(SpectrumBlocks.ONYX_POWDER_BLOCK.getKey())
                .add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());
    }

    private void generateMisc()
    {
        this.tag(TFCTags.Blocks.CHARCOAL_FORGE_INVISIBLE).add(AllBlocks.BASIN.getKey());

        this.tag(CoreTags.Blocks.SNOW_SHOVEL_MINEABLE).add(
                Blocks.SNOW.builtInRegistryHolder().key(),
                Blocks.SNOW_BLOCK.builtInRegistryHolder().key(),
                TFCBlocks.SNOW_PILE.key(),
                SpectrumBlocks.ASH.getKey(),
                SpectrumBlocks.ASH_PILE.getKey()
        );

        for (CoreClay clayType : CoreClay.values())
        {

            if (CoreClay.BlockType.CLAY_BLOCK.hasClayType(clayType))
            {

                this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                this.tag(TFCTags.Blocks.HALOPHYTE_PLANTABLE_ON)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                this.tag(TFCTags.Blocks.GRASS_PLANTABLE_ON)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());

                this.tag(TFCTags.Blocks.SEA_BUSH_PLANTABLE_ON)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.CLAY_BLOCK).getKey());
            }

            if (CoreClay.BlockType.BRICKS.hasClayType(clayType))
            {

                this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).getKey())
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).stair().getKey())
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).slab().getKey())
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).wall().getKey());

                this.tag(BlockTags.WALLS)
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).wall().getKey());

                this.tag(BlockTags.SLABS)
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).slab().getKey());

                this.tag(BlockTags.STAIRS)
                        .add(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS).stair().getKey());
            }

            if (CoreClay.BlockType.LARGE_VESSEL.hasClayType(clayType))
            {
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL).getKey());

                this.tag(TFCTags.Blocks.PET_SITS_ON)
                        .add(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL).getKey());
            }
        }

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(CoreBlocks.CLEAR_MOLTEN_GLASS.getKey())
                .add(CoreBlocks.CLEAR_LEAD_GLASS.getKey())
                .add(CoreBlocks.CLEAR_LEAD_GLASS_PANE.getKey())
                .add(CoreBlocks.LEAD_BULB_BLOCK.getKey());

        add(CoreBlocks.COLOURED_LEAD_GLASS, List.of(BlockTags.MINEABLE_WITH_PICKAXE));
        add(CoreBlocks.COLOURED_LEAD_GLASS_PANE, List.of(BlockTags.MINEABLE_WITH_PICKAXE));
        add(CoreBlocks.COLORED_MOLTEN_GLASS, List.of(BlockTags.MINEABLE_WITH_PICKAXE));
    }

    //region methods
    protected void add(Map<?, DeferredHolder<Block, Block>> map, List<TagKey<Block>> tags)
    {
        for (DeferredHolder<Block, Block> block : map.values())
        {
            for (TagKey<Block> tag : tags)
            {
                this.tag(tag).add(block.getKey());
            }
        }
    }

    private <T1 extends RegistryRock, T2 extends Ore> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        ResourceKey<Block> key = map.get(rock).get(ore).getKey();
        this.tag(BlockTags.NEEDS_STONE_TOOL).add(key);
        this.tag(Tags.Blocks.ORES).add(key);
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
        this.tag(TFCTags.Blocks.PROSPECTABLE).add(key);
    }

    private <T1 extends RegistryRock, T2 extends RegistryOre> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        ResourceKey<Block> key = map.get(rock).get(ore).getKey();
        this.tag(BlockTags.NEEDS_STONE_TOOL).add(key);
        this.tag(Tags.Blocks.ORES).add(key);
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
        this.tag(TFCTags.Blocks.PROSPECTABLE).add(key);
    }

    private <T1 extends RegistryRock, T2 extends Enum, T3 extends CoreOres.Grade> void addGradedOreTags(Map<T1, Map<T2, Map<T3, DeferredHolder<Block, Block>>>> map, T2 ore, T1 rock)
    {

        for (CoreOres.Grade grade : CoreOres.Grade.values())
        {
            ResourceKey<Block> key = map.get(rock).get(ore).get(grade).getKey();
            this.tag(BlockTags.NEEDS_STONE_TOOL).add(key);
            this.tag(Tags.Blocks.ORES).add(key);
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
            this.tag(TFCTags.Blocks.PROSPECTABLE).add(key);
        }
    }
    //endregion
}
