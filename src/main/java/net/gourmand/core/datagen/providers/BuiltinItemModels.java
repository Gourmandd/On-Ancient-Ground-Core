package net.gourmand.core.datagen.providers;

import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.blocks.OreDeposit;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.rock.RockCategory;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.MoldItem;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.data.DummyFluidContainerModel;
import net.gourmand.core.util.TextureUtil;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.loaders.DynamicFluidContainerModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.internal.versions.neoforge.NeoForgeVersion;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Locale;
import java.util.Objects;

public class BuiltinItemModels extends ItemModelProvider
{

    public BuiltinItemModels(PackOutput output, ExistingFileHelper existingFileHelper)
    {
        super(output, AncientGroundCore.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels()
    {
        generateOre();
        generateMetal();
        generateRock();
        generateWood();
        generateGemstones();
        generateCeramics();
        generateMisc();
    }

    private void generateOre()
    {
        for (CoreOres oreType : CoreOres.values())
        {
            if (!oreType.hasBlock())
            {
                simpleBlock(CoreBlocks.BASIC_ORES.get(oreType));
                simpleItem(CoreItems.ORES.get(oreType).get().asItem(), ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "item/ore/" + oreType.getSerializedName()));
            }

            for (Rock rockType : Rock.values())
            {
                if (!oreType.isGraded() && oreType.hasBlock())
                {
                    simpleBlock(CoreBlocks.ORES.get(rockType).get(oreType));
                }

                for (CoreOres.Grade grade : CoreOres.Grade.values())
                {
                    if (oreType.isGraded())
                    {
                        simpleBlock(CoreBlocks.GRADED_ORES.get(rockType).get(oreType).get(grade));

                        simpleItem(CoreItems.GRADED_ORES.get(oreType).get(grade).get().asItem(), ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "item/ore/" + grade.toString().toLowerCase(Locale.ROOT) + "_" + oreType.getSerializedName()));
                    }
                }

                if (oreType.isGraded())
                {
                    simpleItem(CoreBlocks.SMALL_ORES.get(oreType).get().asItem(), ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "item/ore/small_" + oreType.getSerializedName()));
                }
            }

            for (CoreRocks rockType : CoreRocks.values())
            {
                if (rockType.hasOres())
                {
                    if (!oreType.isGraded() && oreType.hasBlock())
                    {
                        simpleBlock(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(oreType));
                    }

                    for (CoreOres.Grade grade : CoreOres.Grade.values())
                    {
                        if (oreType.isGraded())
                        {
                            simpleBlock(CoreBlocks.CUSTOM_ROCK_GRADED_ORES.get(rockType).get(oreType).get(grade));
                        }
                    }
                }
            }
        }

        for (Ore oreType : Ore.values())
        {
            for (CoreRocks rockType : CoreRocks.values())
            {
                if (rockType.hasOres())
                {
                    if (!oreType.isGraded() && oreType.hasBlock())
                    {
                        simpleBlock(CoreBlocks.CUSTOM_ROCK_TFC_ORES.get(rockType).get(oreType));
                    }

                    for (CoreOres.Grade grade : CoreOres.Grade.values())
                    {
                        if (oreType.isGraded())
                        {
                            simpleBlock(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES.get(rockType).get(oreType).get(grade));
                        }
                    }
                }
            }
        }

        for (CoreRocks rock : CoreRocks.values())
        {
            for (OreDeposit ore : OreDeposit.values())
            {
                if (rock.hasOres())
                {
                    simpleBlock(CoreBlocks.ORE_DEPOSITS.get(rock).get(ore));
                }
            }
        }

        // not tied to the item itself, it's referenced in the deposit data definition.
        for (OreDeposit ore : OreDeposit.values())
        {
            for (CoreRocks rock : CoreRocks.values())
            {
                if (rock.hasOres())
                {
                    ResourceLocation texture = Objects.requireNonNull(TextureUtil.getRockTexture(rock, Rock.BlockType.GRAVEL));
                    String oreId = ore.name().toLowerCase(Locale.ROOT);
                    String rockId = rock.getSerializedName();

                    this.getBuilder("%s:item/pan/%s/%s_full".formatted(AncientGroundCore.MOD_ID, oreId, rockId))
                            .parent(new ModelFile.UncheckedModelFile("tfc:item/pan/full"))
                            .texture("material", texture);

                    this.getBuilder("%s:item/pan/%s/%s_half".formatted(AncientGroundCore.MOD_ID, oreId, rockId))
                            .parent(new ModelFile.UncheckedModelFile("tfc:item/pan/half"))
                            .texture("material", texture);
                }
            }
        }
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            for (Metal.ItemType itemType : Metal.ItemType.values())
            {
                if (itemType.has(metalType.getLikeMetal()))
                {
                    simpleItem(CoreItems.METAL_ITEMS.get(metalType).get(itemType).get(), getItemModelLocation(CoreItems.METAL_ITEMS.get(metalType).get(itemType).getId()));
                }
            }

            simpleBlock(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK));
            simpleBlock(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_STAIRS));
            simpleBlock(CoreBlocks.METALS.get(metalType).get(Metal.BlockType.BLOCK_SLAB));
        }

        /*
        Stream.of(CoreMetals.BlockType.values()).forEach(type -> {
            Stream.of(CoreMetals.MetalType.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    simpleBlock(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(type));
                }
            });

            Stream.of(Metal.values()).forEach(metal -> {
                if (type.hasMetal(metal)){
                    simpleBlock(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(type));
                }
            });
        });
         */
    }

    private void generateRock()
    {
        // rock blocks.
        for (CoreRocks rockType : CoreRocks.values())
        {
            for (Rock.BlockType blockType : Rock.BlockType.values())
            {
                if (blockType.hasVariants() && rockType.hasVariant(blockType) && generateMossyVariant(blockType, rockType))
                {
                    simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(blockType));
                    simpleBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).stair());
                    simpleBlock(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).slab());
                    wallInventory(getItemModelString(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(blockType).wall().getId()), TextureUtil.getRockTexture(rockType, blockType));
                }
            }

            simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED));
            simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL));
            simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT), ResourceLocation.parse(getBlockModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT).getId()) + "/base"));
            simpleItem(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE).get().asItem(), getItemModelLocation(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE).getId()));
            mossyLooseItem(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE), rockType);
            simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE), ResourceLocation.parse(getBlockModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SPIKE).getId()) + "_base"));
            simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.ROPE_ANCHOR));

            if (rockType.hasVariants())
            {
                simpleBlock(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED));
                pressurePlate(getItemModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE).getId()), TextureUtil.getRockTexture(rockType, Rock.BlockType.PRESSURE_PLATE));
                buttonInventory(getItemModelString(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON).getId()), TextureUtil.getRockTexture(rockType, Rock.BlockType.BUTTON));
            }

            simpleItem(CoreItems.BRICKS.get(rockType).get(), getItemModelLocation(CoreItems.BRICKS.get(rockType).getId()));

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                simpleBlock(CoreBlocks.MAGMA_BLOCKS.get(rockType));
            }

            simpleBlock(CoreBlocks.INFESTED_ROCK.get(rockType));
        }

        for (Rock rockType : Rock.values())
        {
            simpleBlock(CoreBlocks.INFESTED_TFC_ROCK.get(rockType));
        }
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {

            supportBlockItem(CoreItems.SUPPORTS.get(woodType).get(), woodType);

            simpleItem(CoreItems.LUMBER.get(woodType).get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/wood/lumber/" + woodType.getSerializedName()));
            simpleItem(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG).get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/wood/twig/" + woodType.getSerializedName()));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SCRIBING_TABLE));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SEWING_TABLE));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.LOOM));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SHELF));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TOOL_RACK));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.CRATE));
            simpleBlock(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SLUICE), getBlockModelLocation(AncientGroundCore.MOD_ID, CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SLUICE).getId().getPath() + "_lower"));
            simpleItem(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SAPLING).get().asItem(), TextureUtil.getSaplingTexture(woodType));

            // barrel item
            DeferredHolder<Block, Block> block = CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL);

            ResourceLocation locationOpened = ResourceLocation.fromNamespaceAndPath(block.getId().getNamespace(), block.getId().getPath());
            ResourceLocation locationSealed = ResourceLocation.fromNamespaceAndPath(block.getId().getNamespace(), block.getId().getPath() + "_sealed");

            ModelFile modelSealed = new ModelFile.ExistingModelFile(getBlockModelLocation(locationSealed), existingFileHelper);

            withExistingParent(getItemModelString(block.getId()), getBlockModelLocation(locationOpened)).override()
                    .predicate(ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "sealed"), 1.0f)
                    .model(modelSealed);
        }

        CoreBlocks.SPECTRUM_WOOD_BOARDS.forEach((wood, block) -> simpleBlock(block));
        CoreBlocks.TFC_WOOD_BOARDS.forEach((wood, block) -> simpleBlock(block));
        CoreBlocks.AFC_WOOD_BOARDS.forEach((wood, block) -> simpleBlock(block));

        CoreBlocks.SPECTRUM_WOOD_SHUTTERS.forEach((wood, block) -> simpleItem(block.get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/wood/shutter/" + wood.getSerializedName())));
        CoreBlocks.TFC_WOOD_SHUTTERS.forEach((wood, block) -> simpleItem(block.get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/wood/shutter/" + wood.getSerializedName())));
        CoreBlocks.AFC_WOOD_SHUTTERS.forEach((wood, block) -> simpleItem(block.get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/wood/shutter/" + wood.getSerializedName())));

    }

    private void generateGemstones()
    {
        for (CoreGemstones gemType : CoreGemstones.values())
        {
            for (CoreGemstones.GemstoneBlocks blockType : CoreGemstones.GemstoneBlocks.values())
            {

                final DeferredHolder<Block, Block> BLOCK = CoreBlocks.GEMSTONE_BLOCKS.get(gemType).get(blockType);

                switch (blockType)
                {
                    case BLOCK, BUDDING_BLOCK, PILLAR, POWDER_BLOCK -> simpleBlock(BLOCK);
                    case CLUSTER -> itemModel(BLOCK.get().asItem(),
                            getBlockModelLocation(BLOCK.getId().getNamespace(), BLOCK.getId().getPath()), "spectrum:templates_item/cluster"
                    );
                    case LARGE_CLUSTER -> itemModel(BLOCK.get().asItem(),
                            getBlockModelLocation(BLOCK.getId().getNamespace(), BLOCK.getId().getPath()), "spectrum:templates_item/large_bud"
                    );
                    case MEDIUM_CLUSTER -> itemModel(BLOCK.get().asItem(),
                            getBlockModelLocation(BLOCK.getId().getNamespace(), BLOCK.getId().getPath()), "spectrum:templates_item/medium_bud"
                    );
                    case SMALL_CLUSTER -> itemModel(BLOCK.get().asItem(),
                            getBlockModelLocation(BLOCK.getId().getNamespace(), BLOCK.getId().getPath()), "spectrum:templates_item/small_bud"
                    );
                }
            }

            for (CoreGemstones.GemstoneItems itemType : CoreGemstones.GemstoneItems.values())
            {
                simpleItem(CoreItems.GEMSTONE_ITEMS.get(gemType).get(itemType).get(), itemTexture(CoreItems.GEMSTONE_ITEMS.get(gemType).get(itemType)));
            }
        }
    }

    private void generateCeramics()
    {
        for (CoreClay clayType : CoreClay.values())
        {
            for (CoreClay.ItemType itemType : CoreClay.ItemType.values())
            {
                if (!clayType.hasReducedSet() && itemType == CoreClay.ItemType.CLAY_BALL)
                {
                    simpleItem(CoreItems.CERAMICS.get(clayType).get(itemType).get(), getItemModelLocation(CoreItems.CERAMICS.get(clayType).get(itemType).getId()));
                }
                if (!(itemType == CoreClay.ItemType.UNFIRED_PAN || itemType == CoreClay.ItemType.JUG || itemType == CoreClay.ItemType.CLAY_BALL))
                {
                    if (itemType == CoreClay.ItemType.UNFIRED_LARGE_VESSEL)
                    {
                        DeferredHolder<Block, Block> block = CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL);
                        withExistingParent(getItemModelString(CoreItems.CERAMICS.get(clayType).get(itemType).getId()), getBlockModelString(block.getId()) + "_item");
                    }
                    else
                    {
                        simpleItem(CoreItems.CERAMICS.get(clayType).get(itemType).get(), getItemModelLocation(CoreItems.CERAMICS.get(clayType).get(itemType).getId()));
                    }
                }

                // the models for the placed items
                if (itemType.hasPlacedModel())
                {
                    switch (itemType)
                    {
                        case JUG -> placedJug(CoreItems.CERAMICS.get(clayType).get(itemType), AncientGroundCore.location("block/ceramic/jug/" + clayType.getSerializedName()), true);
                        case UNFIRED_JUG -> placedJug(CoreItems.CERAMICS.get(clayType).get(itemType), AncientGroundCore.location("block/ceramic/jug/" + clayType.getSerializedName() + "_unfired"), false);
                        case VESSEL -> placedVessel(CoreItems.CERAMICS.get(clayType).get(itemType), AncientGroundCore.location("block/ceramic/small_vessel/" + clayType.getSerializedName()), true);
                        case UNFIRED_VESSEL -> placedVessel(CoreItems.CERAMICS.get(clayType).get(itemType), AncientGroundCore.location("block/ceramic/small_vessel/" + clayType.getSerializedName()), false);
                    }
                }
            }

            for (CoreClay.BlockType blockType : CoreClay.BlockType.values())
            {

                if (blockType.hasClayType(clayType) && blockType.getType() != CoreClay.BlockPartType.VESSEL)
                {
                    simpleBlock(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType));
                }

                if (blockType.getType() == CoreClay.BlockPartType.BLOCK_SET)
                {
                    simpleBlock(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).stair());
                    simpleBlock(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).slab());
                    wallInventory(getItemModelString(CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(blockType).wall().getId()), TextureUtil.getCeramicBlockTexture(blockType, clayType));
                }

                if (blockType.getType() == CoreClay.BlockPartType.VESSEL)
                {
                    DeferredHolder<Block, Block> block = CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(blockType);

                    ResourceLocation locationOpened = ResourceLocation.fromNamespaceAndPath(block.getId().getNamespace(), block.getId().getPath() + "_opened");
                    ResourceLocation locationSealed = ResourceLocation.fromNamespaceAndPath(block.getId().getNamespace(), block.getId().getPath() + "_sealed");

                    ModelFile modelSealed = new ModelFile.ExistingModelFile(getBlockModelLocation(locationSealed), existingFileHelper);

                    withExistingParent(getItemModelString(block.getId()), getBlockModelLocation(locationOpened)).override()
                            .predicate(ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "sealed"), 1.0f)
                            .model(modelSealed);
                }
            }
        }

        for (Metal.ItemType type : Metal.ItemType.values())
        {
            if (type.hasMold() && type != Metal.ItemType.INGOT)
            {
                simpleItem(CoreItems.UNFIRED_FIRE_MOLDS.get(type).get(), itemTexture(CoreItems.UNFIRED_FIRE_MOLDS.get(type)));
                moldItemModel(CoreItems.FIRE_MOLDS.get(type), type);
            }
        }
    }

    private void generateMisc()
    {
        for (DyeColor color : DyeColor.values())
        {
            simpleItem(CoreItems.COLORED_LENS.get(color).get(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/lens/" + color.getSerializedName()));
            simpleItem(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/molten_glass/" + color.getSerializedName()));
            simpleBlock(CoreBlocks.COLOURED_LEAD_GLASS.get(color));
            simpleItem(CoreBlocks.COLOURED_LEAD_GLASS_PANE.get(color).get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":block/lead_glass/" + color.getSerializedName()));
        }

        simpleItem(CoreBlocks.CLEAR_MOLTEN_GLASS.get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":item/molten_glass/clear"));
        simpleBlock(CoreBlocks.CLEAR_LEAD_GLASS);
        simpleItem(CoreBlocks.CLEAR_LEAD_GLASS_PANE.get().asItem(), ResourceLocation.parse(AncientGroundCore.MOD_ID + ":block/lead_glass/clear"));


        simpleBlock(CoreBlocks.PRISMATIC_ICE);
        simpleBlock(CoreBlocks.LEAD_BULB_BLOCK);

        // buckets
        CoreItems.METAL_FLUID_BUCKETS.forEach((metal, holder) -> simpleBucket(holder));

        simpleBucket(CoreItems.CLEAR_GLASS_FLUID_BUCKET);
        CoreItems.COLORED_GLASS_FLUID_BUCKETS.forEach((metal, holder) -> simpleBucket(holder));

        for (CoreSimpleFluids fluid : CoreSimpleFluids.values())
        {
            simpleBucket(CoreItems.SIMPLE_FLUID_BUCKETS.get(fluid));
        }

        for (CoreFoods.General foodType : CoreFoods.General.values())
        {
            simpleItem(CoreItems.FOODS.get(foodType).get(), getItemModelLocation(CoreItems.FOODS.get(foodType).getId()));
        }

        for (CoreFoods.Spectrum foodType : CoreFoods.Spectrum.values())
        {
            simpleItem(CoreItems.SPECTRUM_FOODS.get(foodType).get(), getItemModelLocation(CoreItems.SPECTRUM_FOODS.get(foodType).getId()));
        }

        for (CoreSimpleItems item : CoreSimpleItems.values())
        {
            simpleItem(CoreItems.SIMPLE_ITEMS.get(item).get(), getItemModelLocation(CoreItems.SIMPLE_ITEMS.get(item).getId()));
        }

        simpleItem(CoreItems.BRICK_MOLD.get(), getItemModelLocation(CoreItems.BRICK_MOLD.getId()));

        simpleBlock(CoreBlocks.ANDESITE_MACHINE);
        simpleBlock(CoreBlocks.COPPER_MACHINE);
        simpleBlock(CoreBlocks.BRASS_MACHINE);
    }

    //region methods
    private void simpleBlock(DeferredHolder<Block, ? extends Block> block)
    {
        withExistingParent(getItemModelString(block.getId()), getBlockModelLocation(block.getId()));
    }

    private void simpleBlock(DeferredHolder<Block, ? extends Block> block, ResourceLocation location)
    {
        withExistingParent(getItemModelString(block.getId()), location);
    }

    private void simpleItem(Item item, ResourceLocation texture)
    {
        this.getBuilder(getItemModelString(item)).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", texture);
    }

    private void itemModel(Item item, ResourceLocation texture, String parent)
    {
        itemModel(item, texture, "layer0", parent);
    }

    private void itemModel(Item item, ResourceLocation texture, String texturePath, String parent)
    {
        this.getBuilder(getItemModelString(item)).parent(new ModelFile.UncheckedModelFile(parent)).texture(texturePath, texture);
    }

    private ResourceLocation itemTexture(DeferredHolder<Item, Item> item)
    {
        return ResourceLocation.fromNamespaceAndPath(item.getId().getNamespace(), "item/" + item.getId().getPath());
    }

    private ResourceLocation blockTexture(DeferredHolder<Block, Block> block)
    {
        return ResourceLocation.fromNamespaceAndPath(block.getId().getNamespace(), "block/" + block.getId().getPath());
    }

    private void supportBlockItem(Item item, SpectrumWood wood)
    {
        ResourceLocation texture = TextureUtil.getStrippedLogTexture(wood);
        ResourceLocation textureTop = TextureUtil.getStrippedLogTopTexture(wood);

        this.getBuilder(getItemModelString(item)).parent(new ModelFile.UncheckedModelFile("tfc:block/wood/support/inventory_vex"))
                .texture("vertical", texture)
                .texture("horizontal", texture)
                .texture("top", textureTop)
                .texture("particle", texture);
    }

    private void mossyLooseItem(DeferredHolder<Block, ? extends Block> block, CoreRocks rock)
    {
        String textureBase = getItemModelString(block.getId()).replace("mossy_", ""); //stuff like this is why this datagen isn't my proudest work
        String textureMossy = (TerraFirmaCraft.MOD_ID + ":item/loose_rock/moss_" + rock.displayCategory().category().getSerializedName()).replace("sedimentary", "sedementary");
        this.getBuilder(getItemModelString(block.getId())).parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", textureBase)
                .texture("layer1", textureMossy);
    }

    private String getItemModelString(ResourceLocation block)
    {
        return block.getNamespace() + ":item/" + block.getPath();
    }

    private ResourceLocation getItemModelLocation(ResourceLocation block)
    {
        return ResourceLocation.fromNamespaceAndPath(block.getNamespace(), "item/" + block.getPath());
    }

    private String getItemModelString(Item item)
    {
        return item.toString().replace(":", ":item/");
    }

    private ResourceLocation getBlockModelLocation(ResourceLocation block)
    {
        return ResourceLocation.fromNamespaceAndPath(block.getNamespace(), "block/" + block.getPath());
    }

    private ResourceLocation getBlockModelLocation(String namespace, String path)
    {
        return ResourceLocation.fromNamespaceAndPath(namespace, "block/" + path);
    }

    private String getBlockModelString(ResourceLocation block)
    {
        return block.getNamespace() + ":block/" + block.getPath();
    }

    private boolean generateMossyVariant(Rock.BlockType type, CoreRocks rock)
    {
        if (type == Rock.BlockType.MOSSY_BRICKS)
        {
            switch (rock)
            {
                case BLACKSLAG, BRECCIA, KOMATIITE, TRAVERTINE, PICRITE_BASALT, NEPHELINITE ->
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

    private void simpleBucket(DeferredHolder<Item, Item> holder)
    {
        if (holder.value() instanceof BucketItem bucket)
        {
            withExistingParent(getItemModelString(holder.get()), ResourceLocation.fromNamespaceAndPath(NeoForgeVersion.MOD_ID, "item/bucket"))
                    .customLoader(DynamicFluidContainerModelBuilder::begin)
                    .fluid(bucket.content);
        }
    }

    private void moldItemModel(DeferredHolder<Item, Item> holder, Metal.ItemType itemType)
    {
        if (holder.value() instanceof MoldItem)
        {
            withExistingParent(getItemModelString(holder.get()), ResourceLocation.fromNamespaceAndPath(NeoForgeVersion.MOD_ID, "item/default"))
                    .texture("base", itemTexture(holder))
                    .texture("fluid", Helpers.identifier("item/ceramic/fired_mold/" + itemType.name().toLowerCase(Locale.ROOT) + "_overlay")) //"tfc:item/ceramic/fired_mold/axe_head_overlay"
                    .customLoader(DummyFluidContainerModel::create);
        }
    }

    private void placedVessel(DeferredHolder<Item, Item> holder, ResourceLocation texture, boolean fired)
    {

        String location = holder.get().toString().replace(":", ":block/");

        if (fired)
        {
            this.getBuilder(location).parent(new ModelFile.UncheckedModelFile("tfc:block/ceramic/small_vessel"))
                    .texture("side", texture)
                    .texture("particle", texture);
        }
        else
        {
            this.getBuilder(location).parent(new ModelFile.UncheckedModelFile("tfc:block/ceramic/small_vessel_unfired"))
                    .texture("side", texture)
                    .texture("particle", texture);
        }
    }

    private void placedJug(DeferredHolder<Item, Item> holder, ResourceLocation texture, boolean fired)
    {
        String location = holder.get().toString().replace(":", ":block/");

        if (fired)
        {
            this.getBuilder(location).parent(new ModelFile.UncheckedModelFile("tfc:block/ceramic/jug"))
                    .texture("0", texture)
                    .texture("particle", texture);
        }
        else
        {
            this.getBuilder(location).parent(new ModelFile.UncheckedModelFile("tfc:block/ceramic/unfired_jug"))
                    .texture("0", texture)
                    .texture("particle", texture);
        }
    }
    //endregion
}
