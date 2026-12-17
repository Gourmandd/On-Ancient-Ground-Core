package net.gourmand.core.datagen.providers;

import com.simibubi.create.Create;
import de.dafuqs.spectrum.blocks.gemstone.SpectrumClusterBlock;
import net.dries007.tfc.common.blocks.*;
import net.dries007.tfc.common.blocks.devices.SluiceBlock;
import net.dries007.tfc.common.blocks.rock.*;
import net.dries007.tfc.common.blocks.wood.*;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.TextureUtil;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Map;
import java.util.stream.Stream;

@SuppressWarnings("SameParameterValue")
public class BuiltinBlockStates extends BlockStateProvider
{
    private final static ResourceLocation oreParent = Helpers.identifier("block/ore");
    private final static ResourceLocation aqueductBaseParent = Helpers.identifier("block/aqueduct/base");
    private final static ResourceLocation aqueductNorthParent = Helpers.identifier("block/aqueduct/north");
    private final static ResourceLocation aqueductSouthParent = Helpers.identifier("block/aqueduct/south");
    private final static ResourceLocation aqueductEastParent = Helpers.identifier("block/aqueduct/east");
    private final static ResourceLocation aqueductWestParent = Helpers.identifier("block/aqueduct/west");
    private final static ResourceLocation mossOverlay = AncientGroundCore.location("block/moss_brick_overlay");

    private final static ResourceLocation thickFluidFlowTexture = AncientGroundCore.location("block/thick_fluid_flow");

    public BuiltinBlockStates(PackOutput output, ExistingFileHelper exFileHelper)
    {
        super(output, AncientGroundCore.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels()
    {
        generateOre();
        generateMetal();
        generateRock();
        generateWood();
        generateGemstones();
        generateMisc();
    }

    private void generateOre()
    {
        for (CoreOres oreType : CoreOres.values())
        {
            if (!oreType.hasBlock())
            {
                cubeAll(CoreBlocks.BASIC_ORES.get(oreType), AncientGroundCore.location("block/ore/" + oreType.getSerializedName()));
            }

            for (Rock rockType : Rock.values())
            {
                if (!oreType.isGraded() && oreType.hasBlock())
                {
                    simpleOre(CoreBlocks.ORES.get(rockType).get(oreType), rockType, oreType);
                }

                if (oreType.isGraded())
                {
                    for (CoreOres.Grade grade : CoreOres.Grade.values())
                    {
                        simpleOre(CoreBlocks.GRADED_ORES.get(rockType).get(oreType).get(grade), rockType, oreType, grade);
                    }
                }
            }

            for (CoreRocks rockType : CoreRocks.values())
            {
                if (rockType.hasOres())
                {
                    if (!oreType.isGraded() && oreType.hasBlock())
                    {
                        simpleOre(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(oreType), rockType, oreType);
                    }

                    Stream.of(CoreOres.Grade.values()).forEach(grade ->
                    {
                        if (oreType.isGraded())
                        {
                            simpleOre(CoreBlocks.CUSTOM_ROCK_GRADED_ORES.get(rockType).get(oreType).get(grade), rockType, oreType, grade);
                        }
                    });
                }
            }
        }

        for (TFCOres oreType : TFCOres.values())
        {
            for (CoreRocks rockType : CoreRocks.values())
            {
                if (rockType.hasOres())
                {
                    if (!oreType.isGraded() && oreType.hasBlock())
                    {
                        simpleOre(CoreBlocks.CUSTOM_ROCK_TFC_ORES.get(rockType).get(oreType), rockType, oreType.getTFCOre());
                    }

                    Stream.of(CoreOres.Grade.values()).forEach(grade ->
                    {
                        if (oreType.isGraded())
                        {
                            simpleOre(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES.get(rockType).get(oreType).get(grade), rockType, oreType.getTFCOre(), grade);
                        }
                    });
                }
            }
        }

        for (CoreRocks rock : CoreRocks.values())
        {
            for (OreDeposit ore : OreDeposit.values())
            {
                if (rock.hasOres())
                {
                    oreDeposit(CoreBlocks.ORE_DEPOSITS.get(rock).get(ore), rock, ore);
                }
            }
        }
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            ResourceLocation texture = TextureUtil.getMetalBlockTexture(metalType);
            cubeAll(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK), texture);
            stairsBlock(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS), texture);
            slabBlock(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB), texture, getBlockModelLocation(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK).getId()));
        }

        bulbBlock(CoreBlocks.LEAD_BULB_BLOCK);

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            if (!metalType.hasOtherFluid())
            {
                fluidBlock(CoreBlocks.METAL_FLUIDS.get(metalType));
            }
        }
        /*
        Stream.of(CoreMetals.BlockType.values()).forEach(type -> {
            Stream.of(CoreMetals.MetalType.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    ResourceLocation texture = AncientGroundCore.location("block/" + type.createName(metal).replace("_stairs", "").replace("_slab", ""));

                    if (type.isStair()){
                        stairsBlock(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture);
                    }

                    if (type.isBlock()){
                        cubeAll(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture);
                    }

                    if (type.isSlab()){
                        slabBlock(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture, getBlockModelLocation(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK).getId()));
                    }
                }
            });

            Stream.of(Metal.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                            AncientGroundCore.MODID,
                            "block/" + type.createName(metal).replace("_stairs", "").replace("_slab", "")
                    );

                    if (type.isStair()){
                        stairsBlock(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture);
                    }

                    if (type.isBlock()){
                        cubeAll(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture);
                    }

                    if (type.isSlab()){
                        slabBlock(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type), texture, getBlockModelLocation(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK).getId()));
                    }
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
                if (blockType.hasVariants() && rockType.hasVariant(blockType))
                {
                    if (generateMossyVariant(blockType, rockType))
                    {
                        ResourceLocation texture = TextureUtil.getRockTexture(rockType, blockType);
                        cubeAll(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType), texture);
                        stairsBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).stair(), texture);
                        slabBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).slab(), texture, getBlockModelLocation(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getId()));
                        wallBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).wall(), getBlockModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getId()), texture);
                    }
                    else
                    {
                        ResourceLocation texture = TextureUtil.getRockTexture(rockType, blockType);
                        cubeMossOverlayAll(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType), texture);
                        stairsMossOverlayBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).stair(), texture);
                        slabMossOverlayBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).slab(), texture, getBlockModelLocation(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getId()));
                        wallMossOverlayBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).wall(), getBlockModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType).getId()), texture);
                    }
                }
            }

            cubeAll(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL), TextureUtil.getRockTexture(rockType, Rock.BlockType.GRAVEL));
            cubeAll(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED), TextureUtil.getRockTexture(rockType, Rock.BlockType.HARDENED));
            aqueductBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT), TextureUtil.getRockTexture(rockType, Rock.BlockType.AQUEDUCT));
            looseRockBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE), TextureUtil.getRockTexture(rockType, Rock.BlockType.LOOSE), rockType);
            looseRockBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE), TextureUtil.getRockTexture(rockType, Rock.BlockType.MOSSY_LOOSE), rockType);
            rockSpikeBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE), TextureUtil.getRockTexture(rockType, Rock.BlockType.SPIKE));
            ropeAnchorSpikeBlock(
                    CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.ROPE_ANCHOR),
                    CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE),
                    TextureUtil.getRockTexture(rockType, Rock.BlockType.SPIKE)
            );

            if (rockType.hasVariants())
            {
                cubeAll(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED), TextureUtil.getRockTexture(rockType, Rock.BlockType.CHISELED));
                pressurePlateBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE), TextureUtil.getRockTexture(rockType, Rock.BlockType.PRESSURE_PLATE));
                buttonBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON), TextureUtil.getRockTexture(rockType, Rock.BlockType.BUTTON));
            }

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                cubeAll(CoreBlocks.MAGMA_BLOCKS.get(rockType), AncientGroundCore.location("block/rock/magma/" + rockType.getSerializedName()));
            }

            cubeAll(CoreBlocks.INFESTED_ROCK.get(rockType), TextureUtil.getRockTexture(rockType, Rock.BlockType.HARDENED));
        }

        for (Rock rockType : Rock.values())
        {
            cubeAll(CoreBlocks.INFESTED_TFC_ROCK.get(rockType), TextureUtil.getRockTexture(rockType, Rock.BlockType.HARDENED));
        }
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            Map<Wood.BlockType, DeferredHolder<Block, Block>> map = CoreBlocks.DEEPER_DOWN_WOODS.get(woodType);
            supportBlock(map.get(Wood.BlockType.HORIZONTAL_SUPPORT), map.get(Wood.BlockType.VERTICAL_SUPPORT), woodType);
            twigBlock(map.get(Wood.BlockType.TWIG), woodType);
            scribingTableBlock(map.get(Wood.BlockType.SCRIBING_TABLE), woodType);
            sewingTableBlock(map.get(Wood.BlockType.SEWING_TABLE), woodType);
            loomBlock(map.get(Wood.BlockType.LOOM), woodType);
            shelfBlock(map.get(Wood.BlockType.SHELF), woodType);
            toolRackBlock(map.get(Wood.BlockType.TOOL_RACK), woodType);
            sluiceBlock(map.get(Wood.BlockType.SLUICE), woodType);
            cross(map.get(Wood.BlockType.SAPLING), TextureUtil.getSaplingTexture(woodType));
            cubeAll(map.get(Wood.BlockType.CRATE), AncientGroundCore.location("block/wood/crate/" + woodType.getSerializedName()));
            barrelBlock(map.get(Wood.BlockType.BARREL), woodType);
        }

        CoreBlocks.SPECTRUM_WOOD_BOARDS.forEach((wood, block) -> cubeAllWithAlternate(block, blockTexture(block.get()), ResourceLocation.parse(blockTexture(block.get()) + "_alt")));
        CoreBlocks.TFC_WOOD_BOARDS.forEach((wood, block) -> cubeAllWithAlternate(block, blockTexture(block.get()), ResourceLocation.parse(blockTexture(block.get()) + "_alt")));
        CoreBlocks.AFC_WOOD_BOARDS.forEach((wood, block) -> cubeAllWithAlternate(block, blockTexture(block.get()), ResourceLocation.parse(blockTexture(block.get()) + "_alt")));
    }

    private void generateGemstones()
    {
        for (CoreGemstones gemType : CoreGemstones.values())
        {
            for (CoreGemstones.GemstoneBlocks blockType : CoreGemstones.GemstoneBlocks.values())
            {

                DeferredHolder<Block, Block> BLOCK = CoreBlocks.GEMSTONE_BLOCKS.get(gemType).get(blockType);
                ResourceLocation TEXTURE = blockTexture(BLOCK.get());

                switch (blockType)
                {
                    case BLOCK, POWDER_BLOCK, BUDDING_BLOCK -> cubeAll(BLOCK, TEXTURE);
                    case PILLAR -> cubeBottomTop(BLOCK, TEXTURE);
                    case CLUSTER, LARGE_CLUSTER, MEDIUM_CLUSTER, SMALL_CLUSTER -> cluster(BLOCK, TEXTURE);
                }
            }
        }
    }

    private void generateMisc()
    {
        for (DyeColor color : DyeColor.values())
        {
            moltenGlassBlock(CoreBlocks.COLORED_MOLTEN_GLASS.get(color));
            cubeAll(CoreBlocks.COLOURED_LEAD_GLASS.get(color), AncientGroundCore.location("block/lead_glass/" + color.getSerializedName()));
            paneBlock(CoreBlocks.COLOURED_LEAD_GLASS_PANE.get(color), AncientGroundCore.location("block/lead_glass/" + color.getSerializedName()), AncientGroundCore.location("block/lead_glass/pane_top"));
            fluidBlock(CoreBlocks.COLORED_GLASS_FLUIDS.get(color));
        }
        moltenGlassBlock(CoreBlocks.CLEAR_MOLTEN_GLASS);
        cubeAll(CoreBlocks.CLEAR_LEAD_GLASS, AncientGroundCore.location("block/lead_glass/clear"));
        paneBlock(CoreBlocks.CLEAR_LEAD_GLASS_PANE, AncientGroundCore.location("block/lead_glass/clear"), AncientGroundCore.location("block/lead_glass/pane_top"));
        fluidBlock(CoreBlocks.CLEAR_GLASS_FLUID);

        for (CoreClay clayType : CoreClay.values())
        {
            for (CoreClay.BlockType blockType : CoreClay.BlockType.values())
            {

                ResourceLocation texture = TextureUtil.getCeramicBlockTexture(blockType, clayType);

                if (blockType.hasClayType(clayType) && blockType.getType() != CoreClay.BlockPartType.VESSEL)
                {
                    cubeAll(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType), texture);
                }

                if (blockType.getType() == CoreClay.BlockPartType.BLOCK_SET)
                {
                    stairsBlock(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).stair(), texture);
                    slabBlock(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).slab(), texture, getBlockModelLocation(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType).getId()));
                    wallBlock(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).wall(), getBlockModelString(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType).getId()), texture);
                }

                if (blockType.getType() == CoreClay.BlockPartType.VESSEL)
                {
                    largeVesselBlock(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType), texture);
                }
            }
        }

        cubeAll(CoreBlocks.PRISMATIC_ICE, AncientGroundCore.location("block/prismatic_ice"));

        for (CoreSimpleFluids fluid : CoreSimpleFluids.values())
        {
            fluidBlock(CoreBlocks.SIMPLE_FLUIDS.get(fluid));
        }

        createCasingMachine(CoreBlocks.ANDESITE_MACHINE, Create.asResource("block/andesite_casing"), Create.asResource("block/gearbox"));
        createCasingMachine(CoreBlocks.COPPER_MACHINE, Create.asResource("block/copper_casing"), Create.asResource("block/encased_pipe"));
        createCasingMachine(CoreBlocks.BRASS_MACHINE, Create.asResource("block/brass_casing"), Create.asResource("block/brass_gearbox"));
    }

    //region Generation Methods
    private void simpleOre(DeferredHolder<Block, Block> block, RegistryRock rock, CoreOres ore)
    {
        String allTexture = TextureUtil.getRawRockTexture(rock);
        String oreTexture = TextureUtil.getOreTexture(ore);
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), allTexture, oreTexture)).buildLast());
    }

    private void simpleOre(DeferredHolder<Block, Block> block, RegistryRock rock, CoreOres ore, CoreOres.Grade grade)
    {
        String allTexture = TextureUtil.getRawRockTexture(rock);
        String oreTexture = TextureUtil.getOreTexture(ore, grade);
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), allTexture, oreTexture)).buildLast());
    }

    private void simpleOre(DeferredHolder<Block, Block> block, RegistryRock rock, Ore ore)
    {
        String allTexture = TextureUtil.getRawRockTexture(rock);
        String oreTexture = TextureUtil.getOreTexture(ore);
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), allTexture, oreTexture)).buildLast());
    }

    private void simpleOre(DeferredHolder<Block, Block> block, RegistryRock rock, Ore ore, CoreOres.Grade grade)
    {
        String allTexture = TextureUtil.getRawRockTexture(rock);
        String oreTexture = TextureUtil.getOreTexture(ore, grade);
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), allTexture, oreTexture)).buildLast());
    }

    private void oreDeposit(DeferredHolder<Block, Block> block, CoreRocks rock, OreDeposit ore)
    {
        String allTexture = TextureUtil.getRockTexture(rock, Rock.BlockType.GRAVEL).toString();
        String oreTexture = TextureUtil.getOreTexture(ore);
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), allTexture, oreTexture)).buildLast());
    }

    private BlockModelBuilder createOreModel(String name, String allTexture, String oreTexture)
    {
        return models().withExistingParent("block/" + name, oreParent)
                .texture("all", allTexture)
                .texture("overlay", oreTexture);
    }

    private void cubeAll(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        simpleBlock(block.get(), this.models().cubeAll(block.getId().getNamespace() + ":block/" + block.getId().getPath(), texture));
    }

    private void cubeMossOverlayAll(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(createOreModel(block.getId().getPath(), texture.toString(), mossOverlay.toString())).buildLast());
    }

    private void stairsBlock(DeferredHolder<Block, ? extends Block> block, ResourceLocation texture)
    {
        ModelFile stairs = this.models().stairs(getBlockModelString(block.getId()), texture, texture, texture);
        ModelFile stairsInner = this.models().stairsInner(getBlockModelString(block.getId()) + "_inner", texture, texture, texture);
        ModelFile stairsOuter = this.models().stairsOuter(getBlockModelString(block.getId()) + "_outer", texture, texture, texture);

        this.getVariantBuilder(block.get()).forAllStatesExcept((state) ->
        {
            Direction facing = state.getValue(StairBlock.FACING);
            Half half = state.getValue(StairBlock.HALF);
            StairsShape shape = state.getValue(StairBlock.SHAPE);
            int yRot = (int) facing.getClockWise().toYRot();
            if (shape == StairsShape.INNER_LEFT || shape == StairsShape.OUTER_LEFT)
            {
                yRot += 270;
            }

            if (shape != StairsShape.STRAIGHT && half == Half.TOP)
            {
                yRot += 90;
            }

            yRot %= 360;
            boolean uvlock = yRot != 0 || half == Half.TOP;
            return ConfiguredModel.builder()
                    .modelFile(shape == StairsShape.STRAIGHT ? stairs : (shape != StairsShape.INNER_LEFT && shape != StairsShape.INNER_RIGHT ? stairsOuter : stairsInner))
                    .rotationX(half == Half.BOTTOM ? 0 : 180)
                    .rotationY(yRot)
                    .uvLock(uvlock)
                    .build();
        }, StairBlock.WATERLOGGED);
    }

    private void stairsMossOverlayBlock(DeferredHolder<Block, ? extends Block> block, ResourceLocation texture)
    {

        ModelFile stairs = createModel(getBlockModelString(block.getId()), "modpack:block/overlay_stairs")
                .texture("bottom", texture)
                .texture("side", texture)
                .texture("top", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay);

        ModelFile stairsInner = createModel(getBlockModelString(block.getId()) + "_inner", "modpack:block/overlay_inner_stairs")
                .texture("bottom", texture)
                .texture("side", texture)
                .texture("top", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay);

        ModelFile stairsOuter = createModel(getBlockModelString(block.getId()) + "_outer", "modpack:block/overlay_outer_stairs")
                .texture("bottom", texture)
                .texture("side", texture)
                .texture("top", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay);

        this.getVariantBuilder(block.get()).forAllStatesExcept((state) ->
        {
            Direction facing = state.getValue(StairBlock.FACING);
            Half half = state.getValue(StairBlock.HALF);
            StairsShape shape = state.getValue(StairBlock.SHAPE);
            int yRot = (int) facing.getClockWise().toYRot();
            if (shape == StairsShape.INNER_LEFT || shape == StairsShape.OUTER_LEFT)
            {
                yRot += 270;
            }

            if (shape != StairsShape.STRAIGHT && half == Half.TOP)
            {
                yRot += 90;
            }

            yRot %= 360;
            boolean uvlock = yRot != 0 || half == Half.TOP;
            return ConfiguredModel.builder()
                    .modelFile(shape == StairsShape.STRAIGHT ? stairs : (shape != StairsShape.INNER_LEFT && shape != StairsShape.INNER_RIGHT ? stairsOuter : stairsInner))
                    .rotationX(half == Half.BOTTOM ? 0 : 180)
                    .rotationY(yRot)
                    .uvLock(uvlock)
                    .build();
        }, StairBlock.WATERLOGGED);
    }

    private void slabBlock(DeferredHolder<Block, ? extends Block> block, ResourceLocation texture, ResourceLocation doubleSlab)
    {
        ModelFile slabBottom = this.models().slab(getBlockModelString(block.getId()), texture, texture, texture);
        ModelFile slabTop = this.models().slabTop(getBlockModelString(block.getId()) + "_top", texture, texture, texture);
        ModelFile slabDouble = this.models().getExistingFile(doubleSlab);

        this.getVariantBuilder(block.get()).partialState()
                .with(SlabBlock.TYPE, SlabType.BOTTOM).addModels(new ConfiguredModel(slabBottom)).partialState()
                .with(SlabBlock.TYPE, SlabType.TOP).addModels(new ConfiguredModel(slabTop)).partialState()
                .with(SlabBlock.TYPE, SlabType.DOUBLE).addModels(new ConfiguredModel(slabDouble));
    }

    private void slabMossOverlayBlock(DeferredHolder<Block, ? extends Block> block, ResourceLocation texture, ResourceLocation doubleSlab)
    {

        ModelFile slabBottom = createModel(getBlockModelString(block.getId()), "modpack:block/overlay_slab")
                .texture("bottom", texture)
                .texture("side", texture)
                .texture("top", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay);

        ModelFile slabTop = createModel(getBlockModelString(block.getId()) + "_top", "modpack:block/overlay_slab_top")
                .texture("bottom", texture)
                .texture("side", texture)
                .texture("top", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay);

        ModelFile slabDouble = this.models().getExistingFile(doubleSlab);

        this.getVariantBuilder(block.get()).partialState()
                .with(SlabBlock.TYPE, SlabType.BOTTOM).addModels(new ConfiguredModel(slabBottom)).partialState()
                .with(SlabBlock.TYPE, SlabType.TOP).addModels(new ConfiguredModel(slabTop)).partialState()
                .with(SlabBlock.TYPE, SlabType.DOUBLE).addModels(new ConfiguredModel(slabDouble));
    }

    private void aqueductBlock(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        ModelFile modelBase = createModel(getBlockModelString(block.getId()) + "/base", aqueductBaseParent)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelNorth = createModel(getBlockModelString(block.getId()) + "/north", aqueductNorthParent)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelSouth = createModel(getBlockModelString(block.getId()) + "/south", aqueductSouthParent)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelEast = createModel(getBlockModelString(block.getId()) + "/east", aqueductEastParent)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelWest = createModel(getBlockModelString(block.getId()) + "/west", aqueductWestParent)
                .texture("texture", texture)
                .texture("particle", texture);

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block.get());

        builder.part().modelFile(modelBase).addModel();
        builder.part().modelFile(modelNorth).addModel().condition(AqueductBlock.NORTH, false);
        builder.part().modelFile(modelSouth).addModel().condition(AqueductBlock.SOUTH, false);
        builder.part().modelFile(modelEast).addModel().condition(AqueductBlock.EAST, false);
        builder.part().modelFile(modelWest).addModel().condition(AqueductBlock.WEST, false);
    }

    private void rockSpikeBlock(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        ModelFile modelBase = createModel(getBlockModelString(block.getId()) + "_base", "tfc:block/rock/spike_base")
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelMiddle = createModel(getBlockModelString(block.getId()) + "_middle", "tfc:block/rock/spike_middle")
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelTip = createModel(getBlockModelString(block.getId()) + "_tip", "tfc:block/rock/spike_tip")
                .texture("texture", texture)
                .texture("particle", texture);

        VariantBlockStateBuilder builder = getVariantBuilder(block.get());

        builder.partialState()
                .with(RockSpikeBlock.PART, RockSpikeBlock.Part.BASE).modelForState().modelFile(modelBase).addModel().partialState()
                .with(RockSpikeBlock.PART, RockSpikeBlock.Part.MIDDLE).modelForState().modelFile(modelMiddle).addModel().partialState()
                .with(RockSpikeBlock.PART, RockSpikeBlock.Part.TIP).modelForState().modelFile(modelTip).addModel();
    }

    private void ropeAnchorSpikeBlock(DeferredHolder<Block, Block> anchorBlock, DeferredHolder<Block, Block> baseBlock, ResourceLocation texture)
    {
        ModelFile modelTip = this.models().getExistingFile(getBlockModelLocation(ResourceLocation.fromNamespaceAndPath(baseBlock.getId().getNamespace(), baseBlock.getId().getPath() + "_tip")));

        ModelFile modelBase = createModel(getBlockModelString(anchorBlock.getId()), "tfc:block/horizontal_rope_anchored")
                .texture("texture", texture)
                .texture("particle", texture);

        MultiPartBlockStateBuilder builder = getMultipartBuilder(anchorBlock.get());

        builder.part().modelFile(modelTip).addModel();
        builder.part().rotationY(90).modelFile(modelBase).addModel().condition(RockRopeAnchorBlock.FACING, Direction.EAST);
        builder.part().modelFile(modelBase).addModel().condition(RockRopeAnchorBlock.FACING, Direction.NORTH);
        builder.part().rotationY(180).modelFile(modelBase).addModel().condition(RockRopeAnchorBlock.FACING, Direction.SOUTH);
        builder.part().rotationY(270).modelFile(modelBase).addModel().condition(RockRopeAnchorBlock.FACING, Direction.WEST);
    }

    private void looseRockBlock(DeferredHolder<Block, Block> block, ResourceLocation texture, CoreRocks rock)
    {
        ModelFile model1 = createModel(getBlockModelString(block.getId()) + "_1", getLooseRockModelParent(rock, 1))
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile model2 = createModel(getBlockModelString(block.getId()) + "_2", getLooseRockModelParent(rock, 2))
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile model3 = createModel(getBlockModelString(block.getId()) + "_3", getLooseRockModelParent(rock, 3))
                .texture("texture", texture)
                .texture("particle", texture);

        VariantBlockStateBuilder builder = getVariantBuilder(block.get());

        builder.partialState()
                .with(LooseRockBlock.COUNT, 1).modelForState().modelFile(model1).rotationY(0)
                .nextModel().modelFile(model1).rotationY(90)
                .nextModel().modelFile(model1).rotationY(180)
                .nextModel().modelFile(model1).rotationY(270)
                .addModel().partialState()
                .with(LooseRockBlock.COUNT, 2).modelForState().modelFile(model2).rotationY(0)
                .nextModel().modelFile(model2).rotationY(90)
                .nextModel().modelFile(model2).rotationY(180)
                .nextModel().modelFile(model2).rotationY(270)
                .addModel().partialState()
                .with(LooseRockBlock.COUNT, 3).modelForState().modelFile(model3).rotationY(0)
                .nextModel().modelFile(model3).rotationY(90)
                .nextModel().modelFile(model3).rotationY(180)
                .nextModel().modelFile(model3).rotationY(270)
                .addModel();
    }

    private void pressurePlateBlock(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        ModelFile pressurePlate = this.models().pressurePlate(getBlockModelString(block.getId()), texture);
        ModelFile pressurePlateDown = this.models().pressurePlateDown(getBlockModelString(block.getId()) + "_down", texture);

        this.getVariantBuilder(block.get()).partialState()
                .with(PressurePlateBlock.POWERED, true).addModels(new ConfiguredModel(pressurePlateDown)).partialState()
                .with(PressurePlateBlock.POWERED, false).addModels(new ConfiguredModel(pressurePlate));
    }

    private void buttonBlock(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {
        ModelFile button = this.models().button(getBlockModelString(block.getId()), texture);
        ModelFile buttonPressed = this.models().buttonPressed(getBlockModelString(block.getId()) + "_pressed", texture);

        this.getVariantBuilder(block.get()).forAllStates((state) ->
        {
            Direction facing = state.getValue(ButtonBlock.FACING);
            AttachFace face = state.getValue(ButtonBlock.FACE);
            boolean powered = state.getValue(ButtonBlock.POWERED);
            return ConfiguredModel.builder().modelFile(powered ? buttonPressed : button)
                    .rotationX(face == AttachFace.FLOOR ? 0 : (face == AttachFace.WALL ? 90 : 180))
                    .rotationY((int) (face == AttachFace.CEILING ? facing : facing.getOpposite()).toYRot())
                    .uvLock(face == AttachFace.WALL).build();
        });
    }

    private void wallBlock(DeferredHolder<Block, ? extends WallBlock> block, String baseName, ResourceLocation texture)
    {
        this.wallBlock(block.get(), baseName, texture);
    }

    private void wallMossOverlayBlock(DeferredHolder<Block, ? extends WallBlock> block, String baseName, ResourceLocation texture)
    {

        this.wallBlock(block.get(), createModel(baseName + "_post", "modpack:block/overlay_template_wall_post")
                .texture("wall", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay), createModel(baseName + "_side", "modpack:block/overlay_template_wall_side")
                .texture("wall", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay), createModel(baseName + "_side_tall", "modpack:block/overlay_template_wall_side_tall")
                .texture("wall", texture)
                .texture("particle", texture)
                .texture("overlay", mossOverlay));
    }

    private void supportBlock(DeferredHolder<Block, Block> Hblock, DeferredHolder<Block, Block> Vblock, SpectrumWood wood)
    {

        ResourceLocation textureTop = TextureUtil.getStrippedLogTopTexture(wood);
        ResourceLocation texture = TextureUtil.getStrippedLogTexture(wood);

        ModelFile modelHorizontal = createModel(getBlockModelString(Hblock.getId()) + "_horizontal", "tfc:block/wood/support/horizontal_vex")
                .texture("top", textureTop)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelConnection = createModel(getBlockModelString(Hblock.getId()).replace("_horizontal", "") + "_connection", "tfc:block/wood/support/connection_vex")
                .texture("top", textureTop)
                .texture("texture", texture)
                .texture("particle", texture);

        ModelFile modelVertical = createModel(getBlockModelString(Vblock.getId()) + "_vertical", "tfc:block/wood/support/vertical_vex")
                .texture("top", textureTop)
                .texture("texture", texture)
                .texture("particle", texture);

        // generated but reference never used?
        //ModelFile modelInventory = createModel(getBlockModelString(block.getId()) + "_inventory", aqueductNorthParent)
        // .texture("top", textureTop)
        // .texture("vertical", texture)
        // .texture("horizontal", texture)
        // .texture("particle", texture);

        // horizontal
        MultiPartBlockStateBuilder Hbuilder = getMultipartBuilder(Hblock.get());

        Hbuilder.part().modelFile(modelHorizontal).addModel();
        Hbuilder.part().modelFile(modelConnection).rotationY(270).addModel().condition(AqueductBlock.NORTH, true);
        Hbuilder.part().modelFile(modelConnection).rotationY(90).addModel().condition(AqueductBlock.SOUTH, true);
        Hbuilder.part().modelFile(modelConnection).addModel().condition(AqueductBlock.EAST, true);
        Hbuilder.part().modelFile(modelConnection).rotationY(180).addModel().condition(AqueductBlock.WEST, true);

        // vertical
        MultiPartBlockStateBuilder Vbuilder = getMultipartBuilder(Vblock.get());

        Vbuilder.part().modelFile(modelVertical).addModel();
        Vbuilder.part().modelFile(modelConnection).rotationY(270).addModel().condition(AqueductBlock.NORTH, true);
        Vbuilder.part().modelFile(modelConnection).rotationY(90).addModel().condition(AqueductBlock.SOUTH, true);
        Vbuilder.part().modelFile(modelConnection).addModel().condition(AqueductBlock.EAST, true);
        Vbuilder.part().modelFile(modelConnection).rotationY(180).addModel().condition(AqueductBlock.WEST, true);
    }

    private void twigBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation textureTop = TextureUtil.getLogTopTexture(wood);
        ResourceLocation texture = TextureUtil.getLogTexture(wood);

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/groundcover/twig")
                .texture("top", textureTop)
                .texture("side", texture)
                .texture("particle", texture);

        ModelFile model45 = createModel(getBlockModelString(block.getId()) + "_45", "tfc:block/groundcover/twig_45")
                .texture("top", textureTop)
                .texture("side", texture)
                .texture("particle", texture);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState().modelForState()
                .modelFile(model).rotationY(0).nextModel()
                .modelFile(model).rotationY(90).nextModel()
                .modelFile(model).rotationY(180).nextModel()
                .modelFile(model).rotationY(270).nextModel()
                .modelFile(model45).rotationY(0).nextModel()
                .modelFile(model45).rotationY(90).nextModel()
                .modelFile(model45).rotationY(180).nextModel()
                .modelFile(model45).rotationY(270).addModel();
    }

    private void scribingTableBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texturePlank = TextureUtil.getPlanksTexture(wood);
        ResourceLocation textureSmooth = TextureUtil.getStrippedLogTexture(wood);

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/scribing_table")
                .texture("sheet", textureSmooth)
                .texture("planks", texturePlank)
                .texture("particle", texturePlank);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(ScribingTableBlock.FACING, Direction.NORTH).modelForState().modelFile(model).rotationY(0).addModel().partialState()
                .with(ScribingTableBlock.FACING, Direction.EAST).modelForState().modelFile(model).rotationY(90).addModel().partialState()
                .with(ScribingTableBlock.FACING, Direction.SOUTH).modelForState().modelFile(model).rotationY(180).addModel().partialState()
                .with(ScribingTableBlock.FACING, Direction.WEST).modelForState().modelFile(model).rotationY(270).addModel();
    }

    private void sewingTableBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texturePlank = TextureUtil.getPlanksTexture(wood);
        ResourceLocation textureSmooth = TextureUtil.getStrippedLogTexture(wood);

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/sewing_table")
                .texture("0", textureSmooth)
                .texture("1", texturePlank)
                .texture("particle", texturePlank);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(SewingTableBlock.FACING, Direction.NORTH).modelForState().modelFile(model).rotationY(0).addModel().partialState()
                .with(SewingTableBlock.FACING, Direction.EAST).modelForState().modelFile(model).rotationY(90).addModel().partialState()
                .with(SewingTableBlock.FACING, Direction.SOUTH).modelForState().modelFile(model).rotationY(180).addModel().partialState()
                .with(SewingTableBlock.FACING, Direction.WEST).modelForState().modelFile(model).rotationY(270).addModel();
    }

    private void shelfBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texturePlank = TextureUtil.getPlanksTexture(wood);

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/wood/shelf")
                .texture("0", texturePlank)
                .texture("particle", texturePlank);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(ShelfBlock.FACING, Direction.NORTH).modelForState().modelFile(model).rotationY(0).addModel().partialState()
                .with(ShelfBlock.FACING, Direction.EAST).modelForState().modelFile(model).rotationY(90).addModel().partialState()
                .with(ShelfBlock.FACING, Direction.SOUTH).modelForState().modelFile(model).rotationY(180).addModel().partialState()
                .with(ShelfBlock.FACING, Direction.WEST).modelForState().modelFile(model).rotationY(270).addModel();
    }

    private void loomBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texturePlank = TextureUtil.getPlanksTexture(wood);

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/loom")
                .texture("texture", texturePlank)
                .texture("particle", texturePlank);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(TFCLoomBlock.FACING, Direction.NORTH).modelForState().modelFile(model).rotationY(180).addModel().partialState()
                .with(TFCLoomBlock.FACING, Direction.EAST).modelForState().modelFile(model).rotationY(270).addModel().partialState()
                .with(TFCLoomBlock.FACING, Direction.SOUTH).modelForState().modelFile(model).rotationY(0).addModel().partialState()
                .with(TFCLoomBlock.FACING, Direction.WEST).modelForState().modelFile(model).rotationY(90).addModel();
    }

    private void toolRackBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texturePlank = TextureUtil.getStrippedLogTexture(wood); // some of the plank textures don't look great, the stripped logs look a bit better.

        ModelFile model = createModel(getBlockModelString(block.getId()), "tfc:block/tool_rack")
                .texture("texture", texturePlank)
                .texture("particle", texturePlank);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(ToolRackBlock.FACING, Direction.NORTH).modelForState().modelFile(model).rotationY(180).addModel().partialState()
                .with(ToolRackBlock.FACING, Direction.EAST).modelForState().modelFile(model).rotationY(270).addModel().partialState()
                .with(ToolRackBlock.FACING, Direction.SOUTH).modelForState().modelFile(model).rotationY(0).addModel().partialState()
                .with(ToolRackBlock.FACING, Direction.WEST).modelForState().modelFile(model).rotationY(90).addModel();
    }

    private void sluiceBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {

        ResourceLocation texture = TextureUtil.getStrippedLogTexture(wood);

        ModelFile modelUpper = createModel(getBlockModelString(block.getId()) + "_upper", "tfc:block/sluice_upper")
                .texture("texture", texture)
                .texture("particle", texture);
        ModelFile modelLower = createModel(getBlockModelString(block.getId()) + "_lower", "tfc:block/sluice_lower")
                .texture("texture", texture)
                .texture("particle", texture);

        VariantBlockStateBuilder builder = this.getVariantBuilder(block.get());

        builder.partialState()
                .with(SluiceBlock.FACING, Direction.NORTH).with(SluiceBlock.UPPER, true).modelForState().modelFile(modelUpper).rotationY(0).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.EAST).with(SluiceBlock.UPPER, true).modelForState().modelFile(modelUpper).rotationY(90).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.SOUTH).with(SluiceBlock.UPPER, true).modelForState().modelFile(modelUpper).rotationY(180).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.WEST).with(SluiceBlock.UPPER, true).modelForState().modelFile(modelUpper).rotationY(270).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.NORTH).with(SluiceBlock.UPPER, false).modelForState().modelFile(modelLower).rotationY(0).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.EAST).with(SluiceBlock.UPPER, false).modelForState().modelFile(modelLower).rotationY(90).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.SOUTH).with(SluiceBlock.UPPER, false).modelForState().modelFile(modelLower).rotationY(180).addModel().partialState()
                .with(SluiceBlock.FACING, Direction.WEST).with(SluiceBlock.UPPER, false).modelForState().modelFile(modelLower).rotationY(270).addModel();
    }

    private void paneBlock(DeferredHolder<Block, Block> block, ResourceLocation side, ResourceLocation top)
    {
        this.paneBlock((IronBarsBlock) block.get(), side, top);
    }

    private void largeVesselBlock(DeferredHolder<Block, Block> block, ResourceLocation textureRoot)
    {

        ResourceLocation textureTop = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/top");
        ResourceLocation textureSide = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/side");
        ResourceLocation textureBottom = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/bottom");

        ModelFile modelOpened = createModel(getBlockModelString(block.getId()) + "_opened", "tfc:block/ceramic/large_vessel_opened")
                .texture("side", textureSide)
                .texture("bottom", textureBottom)
                .texture("particle", textureSide);

        ModelFile modelSealed = createModel(getBlockModelString(block.getId()) + "_sealed", "tfc:block/ceramic/large_vessel_sealed")
                .texture("top", textureTop)
                .texture("side", textureSide)
                .texture("bottom", textureBottom)
                .texture("particle", textureSide);

        ResourceLocation textureClayTop = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/clay_top");
        ResourceLocation textureClaySide = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/clay_side");
        ResourceLocation textureClayBottom = ResourceLocation.fromNamespaceAndPath(textureRoot.getNamespace(), textureRoot.getPath() + "/clay_bottom");

        //don't need it as a variable as its not used in the blockState model definition, this model is referenced by the item model.
        createModel(getBlockModelString(block.getId()) + "_item", "tfc:block/ceramic/large_vessel_sealed")
                .texture("top", textureClayTop)
                .texture("side", textureClaySide)
                .texture("bottom", textureClayBottom)
                .texture("particle", textureClaySide);

        VariantBlockStateBuilder builder = getVariantBuilder(block.get());

        builder.partialState()
                .with(LargeVesselBlock.SEALED, false).with(LargeVesselBlock.FACING, Direction.NORTH).modelForState().modelFile(modelOpened).rotationY(180).addModel().partialState()
                .with(LargeVesselBlock.SEALED, false).with(LargeVesselBlock.FACING, Direction.EAST).modelForState().modelFile(modelOpened).rotationY(270).addModel().partialState()
                .with(LargeVesselBlock.SEALED, false).with(LargeVesselBlock.FACING, Direction.SOUTH).modelForState().modelFile(modelOpened).rotationY(0).addModel().partialState()
                .with(LargeVesselBlock.SEALED, false).with(LargeVesselBlock.FACING, Direction.WEST).modelForState().modelFile(modelOpened).rotationY(90).addModel().partialState()
                .with(LargeVesselBlock.SEALED, true).with(LargeVesselBlock.FACING, Direction.NORTH).modelForState().modelFile(modelSealed).rotationY(180).addModel().partialState()
                .with(LargeVesselBlock.SEALED, true).with(LargeVesselBlock.FACING, Direction.EAST).modelForState().modelFile(modelSealed).rotationY(270).addModel().partialState()
                .with(LargeVesselBlock.SEALED, true).with(LargeVesselBlock.FACING, Direction.SOUTH).modelForState().modelFile(modelSealed).rotationY(0).addModel().partialState()
                .with(LargeVesselBlock.SEALED, true).with(LargeVesselBlock.FACING, Direction.WEST).modelForState().modelFile(modelSealed).rotationY(90).addModel();
    }

    private String getBlockModelString(ResourceLocation block)
    {
        return block.getNamespace() + ":block/" + block.getPath();
    }

    private String getLooseRockModelParent(CoreRocks rock, int count)
    {
        RockCategory category = rock.displayCategory().category();

        switch (category)
        {
            case METAMORPHIC ->
            {
                return "tfc:block/rock/loose_metamorphic_" + count;
            }
            case SEDIMENTARY ->
            {
                return "tfc:block/rock/loose_sedimentary_" + count;
            }
            case IGNEOUS_EXTRUSIVE ->
            {
                return "tfc:block/rock/loose_igneous_extrusive_" + count;
            }
            case IGNEOUS_INTRUSIVE ->
            {
                return "tfc:block/rock/loose_igneous_intrusive_" + count;
            }
            default -> throw new AssertionError("No category found for rock: " + rock.getSerializedName());
        }

    }

    private ResourceLocation getBlockModelLocation(ResourceLocation block)
    {
        return ResourceLocation.fromNamespaceAndPath(block.getNamespace(), "block/" + block.getPath());
    }

    private ModelBuilder<BlockModelBuilder> createModel(String name, ResourceLocation parent)
    {
        return this.models().withExistingParent(name, parent);
    }

    private ModelBuilder<BlockModelBuilder> createModel(String name, String parent)
    {
        return this.models().withExistingParent(name, parent);
    }

    private boolean generateMossyVariant(Rock.BlockType type, CoreRocks rock)
    {
        if (type == Rock.BlockType.MOSSY_BRICKS)
        {
            switch (rock)
            {
                case BLACKSLAG, BRECCIA, KOMATIITE, TRAVERTINE, PICRITE_BASALT, NEPHELINITE, RED_SANDSTONE, SANDSTONE,
                     ARKOSE, SUEVITE, PHONOLITE, SOAPSTONE, MARLSTONE, GREYWACKE ->
                {
                    return false;
                }
                default ->
                {
                    return true;
                }
            }
        }
        if (type == Rock.BlockType.MOSSY_COBBLE)
        {
            switch (rock)
            {
                case BLACKSLAG, NEPHELINITE ->
                {
                    return false;
                }
                default ->
                {
                    return true;
                }
            }
        }
        return true;
    }

    private void moltenGlassBlock(DeferredHolder<Block, Block> block)
    {
        this.getVariantBuilder(block.get())
                .partialState()
                .setModels(
                        new ConfiguredModel(
                                createModel(block.getId().getNamespace() + ":block/" + block.getId().getPath(), AncientGroundCore.MOD_ID + ":block/colored_cube_all")
                                        .texture("all", thickFluidFlowTexture)
                        )
                );
    }

    private void cubeBottomTop(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {

        final ResourceLocation BOTTOM = ResourceLocation.fromNamespaceAndPath(texture.getNamespace(), texture.getPath() + "_bottom");
        final ResourceLocation TOP = ResourceLocation.fromNamespaceAndPath(texture.getNamespace(), texture.getPath() + "_top");
        final ResourceLocation SIDE = ResourceLocation.fromNamespaceAndPath(texture.getNamespace(), texture.getPath() + "_side");

        final BlockModelBuilder MODEL = models().withExistingParent(getBlockModelString(block.getId()), "minecraft:block/cube_bottom_top")
                .texture("bottom", BOTTOM)
                .texture("side", SIDE)
                .texture("top", TOP)
                .texture("particle", SIDE);

        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(MODEL).buildLast());
    }

    private void cross(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {

        final BlockModelBuilder MODEL = models().withExistingParent(getBlockModelString(block.getId()), "minecraft:block/cross")
                .texture("cross", texture)
                .texture("particle", texture);

        simpleBlock(block.get(), ConfiguredModel.builder().modelFile(MODEL).buildLast());
    }

    private void cluster(DeferredHolder<Block, Block> block, ResourceLocation texture)
    {

        final BlockModelBuilder MODEL = models().withExistingParent(getBlockModelString(block.getId()), "minecraft:block/cross")
                .texture("cross", texture)
                .texture("particle", texture);


        VariantBlockStateBuilder builder = getVariantBuilder(block.get());

        builder.partialState()
                .with(SpectrumClusterBlock.FACING, Direction.UP).modelForState().modelFile(MODEL).addModel().partialState()
                .with(SpectrumClusterBlock.FACING, Direction.DOWN).modelForState().modelFile(MODEL).rotationX(180).addModel().partialState()
                .with(SpectrumClusterBlock.FACING, Direction.NORTH).modelForState().modelFile(MODEL).rotationX(90).addModel().partialState()
                .with(SpectrumClusterBlock.FACING, Direction.EAST).modelForState().modelFile(MODEL).rotationY(90).rotationX(90).addModel().partialState()
                .with(SpectrumClusterBlock.FACING, Direction.SOUTH).modelForState().modelFile(MODEL).rotationX(90).rotationY(180).addModel().partialState()
                .with(SpectrumClusterBlock.FACING, Direction.WEST).modelForState().modelFile(MODEL).rotationX(90).rotationY(270).addModel();
    }

    private void bulbBlock(DeferredHolder<Block, CopperBulbBlock> block)
    {

        ResourceLocation blockId = block.getId();
        String namespace = blockId.getNamespace();
        String path = blockId.getPath();

        final ResourceLocation baseTexture = ResourceLocation.fromNamespaceAndPath(namespace, "block/" + path);
        final ResourceLocation baseLitTexture = ResourceLocation.fromNamespaceAndPath(namespace, "block/" + path + "_lit");
        final ResourceLocation poweredTexture = ResourceLocation.fromNamespaceAndPath(namespace, "block/" + path + "_powered");
        final ResourceLocation poweredLitTexture = ResourceLocation.fromNamespaceAndPath(namespace, "block/" + path + "_powered_lit");

        ModelFile baseModel = this.models().cubeAll(namespace + ":block/" + path, baseTexture);
        ModelFile baseLitModel = this.models().cubeAll(namespace + ":block/" + path + "_lit", baseLitTexture);
        ModelFile poweredModel = this.models().cubeAll(namespace + ":block/" + path + "_powered", poweredTexture);
        ModelFile poweredLitModel = this.models().cubeAll(namespace + ":block/" + path + "_powered_lit", poweredLitTexture);

        this.getVariantBuilder(block.get())
                .partialState().with(CopperBulbBlock.LIT, false).with(CopperBulbBlock.POWERED, false).addModels(new ConfiguredModel(baseModel))
                .partialState().with(CopperBulbBlock.LIT, true).with(CopperBulbBlock.POWERED, false).addModels(new ConfiguredModel(baseLitModel))
                .partialState().with(CopperBulbBlock.LIT, false).with(CopperBulbBlock.POWERED, true).addModels(new ConfiguredModel(poweredModel))
                .partialState().with(CopperBulbBlock.LIT, true).with(CopperBulbBlock.POWERED, true).addModels(new ConfiguredModel(poweredLitModel));
    }

    private void barrelBlock(DeferredHolder<Block, Block> block, SpectrumWood wood)
    {
        this.getVariantBuilder(block.get()).forAllStates((blockState ->
        {

            ResourceLocation texturePlank = TextureUtil.getPlanksTexture(wood);
            ResourceLocation textureSmooth = TextureUtil.getStrippedLogTexture(wood);

            String barrelModelLocation = "tfc:block/barrel";
            String sideBarrelModelLocation = "tfc:block/barrel_side";
            String sideRackBarrelModelLocation = "tfc:block/barrel_side_rack";

            String sealedBarrelModelLocation = "tfc:block/barrel_sealed";
            String sealedSideBarrelModelLocation = "tfc:block/barrel_side_sealed";
            String sealedSideRackBarrelModelLocation = "tfc:block/barrel_side_sealed_rack";


            boolean isRacked = blockState.getValue(TFCBlockStateProperties.RACK);
            boolean isSealed = blockState.getValue(TFCBlockStateProperties.SEALED);
            Direction facing = blockState.getValue(TFCBlockStateProperties.FACING_NOT_DOWN);
            ModelFile model;
            int yRot;


            String baseModelLocation = getBlockModelString(block.getId());
            // for example "modpack:block/wood/barrel/white"

            ModelFile openModel = createModel(baseModelLocation, barrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            ModelFile sideOpenModel = createModel(baseModelLocation + "_side", sideBarrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            ModelFile sideRackOpenModel = createModel(baseModelLocation + "_side_rack", sideRackBarrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            ModelFile sealedModel = createModel(baseModelLocation + "_sealed", sealedBarrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            ModelFile sideSealedModel = createModel(baseModelLocation + "_sealed_side", sealedSideBarrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            ModelFile sideRackSealedModel = createModel(baseModelLocation + "_sealed_side_rack", sealedSideRackBarrelModelLocation)
                    .texture("particle", texturePlank)
                    .texture("planks", texturePlank)
                    .texture("sheet", textureSmooth);

            if (facing == Direction.UP)
            {
                if (isSealed)
                {
                    model = sealedModel;
                }
                else
                {
                    model = openModel;
                }
            }
            else
            {
                // if not up, then is sideways.
                if (isRacked)
                {
                    if (isSealed)
                    {
                        model = sideRackSealedModel;
                    }
                    else
                    {
                        model = sideRackOpenModel;
                    }
                }
                else
                {
                    if (isSealed)
                    {
                        model = sideSealedModel;
                    }
                    else
                    {
                        model = sideOpenModel;
                    }
                }
            }

            switch (facing)
            {
                case WEST -> yRot = 180;
                case SOUTH -> yRot = 90;
                case NORTH -> yRot = 270;
                default -> yRot = 0;
            }

            return ConfiguredModel.builder().modelFile(model).rotationY(yRot).build();
        }));
    }


    private void fluidBlock(DeferredHolder<Block, LiquidBlock> block)
    {

        ResourceLocation blockId = block.getId();
        String namespace = blockId.getNamespace();
        String path = blockId.getPath();

        simpleBlock(block.get(), models().getBuilder(namespace + ":block/" + path).texture("particle", thickFluidFlowTexture));
    }

    private void cubeAllWithAlternate(DeferredHolder<Block, Block> block, ResourceLocation texture, ResourceLocation altTexture)
    {

        ResourceLocation blockId = block.getId();
        String namespace = blockId.getNamespace();
        String path = blockId.getPath();

        ConfiguredModel model = new ConfiguredModel(this.models().cubeAll(namespace + ":block/" + path, texture));
        ConfiguredModel altModel = new ConfiguredModel(this.models().cubeAll(namespace + ":block/" + path + "_alt", altTexture));

        this.getVariantBuilder(block.get()).partialState().addModels(model, altModel);
    }

    private void createCasingMachine(DeferredHolder<Block, Block> block, ResourceLocation texture, ResourceLocation sideTexture)
    {
        ConfiguredModel model = new ConfiguredModel(
            models().withExistingParent("block/" + block.getId().getPath(), "block/cube")
                .texture("west", sideTexture)
                .texture("north", sideTexture)
                .texture("south", sideTexture)
                .texture("east", sideTexture)
                .texture("up", texture)
                .texture("down", texture)
                .texture("particle", texture)
        );

        this.getVariantBuilder(block.get()).partialState().setModels(model);
    }
    //endregion
}
