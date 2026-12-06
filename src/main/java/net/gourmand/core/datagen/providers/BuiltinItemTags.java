package net.gourmand.core.datagen.providers;

import architectspalette.core.registry.APBlocks;
import architectspalette.core.registry.APTags;
import com.eerussianguy.firmalife.common.items.FLFood;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.items.Spice;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.GroundcoverBlockType;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.crop.Crop;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.rock.RockCategory;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.datagen.Accessors;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;
import org.violetmoon.quark.base.Quark;
import rbasamoyai.createbigcannons.index.CBCBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class BuiltinItemTags extends TagsProvider<Item> implements Accessors
{
    final TagKey<Item> SHIMMERSTONE_ORES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "shimmerstone_ores"));
    final TagKey<Item> AZURITE_ORES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "azurite_ores"));
    final TagKey<Item> UPRIGHT_ON_BELT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("create", "upright_on_belt"));

    private final ExistingFileHelper.IResourceType resourceType;

    public BuiltinItemTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.ITEM, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
        this.resourceType = new ExistingFileHelper.ResourceType(PackType.SERVER_DATA, ".json", Registries.tagsDirPath(registryKey));
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider)
    {
        generateMetal();
        generateOre();
        generateRock();
        generateWood();
        generateGemstones();
        generateNature();
        generateColors();
        generateCeramics();
        generateGlass();
        generateFood();
        generateMisc();
        generateMultiblock();
    }

    private void generateMetal()
    {
        tag(CoreTags.Items.BELLS).add(getKey(TFCBlocks.BRASS_BELL.asItem())).add(getKey(TFCBlocks.BRONZE_BELL.asItem())).add(getKey(Blocks.BELL));

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(Tags.Items.INGOTS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).getKey());
            tag(TFCTags.Items.DOUBLE_INGOTS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT).getKey());
            tag(TFCTags.Items.SHEETS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET).getKey());
            tag(TFCTags.Items.DOUBLE_SHEETS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET).getKey());
            tag(Tags.Items.RODS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).getKey());

            tag(CoreTags.Items.METAL_DOUBLE_INGOTS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT).getKey());
            tag(CoreTags.Items.METAL_SHEETS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET).getKey());
            tag(CoreTags.Items.METAL_DOUBLE_SHEETS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET).getKey());
        }

        CategoryUtil.getTFCToolMetals().forEach(metal ->
                CategoryUtil.getTFCToolHeads().forEach(tool -> tag(CoreTags.Items.TOOL_HEADS.get(tool)).add(TFCItems.METAL_ITEMS.get(metal).get(tool).holder().getKey()))
        );

        tag(CoreTags.Items.INGOTS_IRON).addTag(CoreTags.Items.TFC_METAL_INGOTS.get(Metal.WROUGHT_IRON));
        tag(CoreTags.Items.RODS_IRON).addTag(CoreTags.Items.TFC_METAL_RODS.get(Metal.WROUGHT_IRON));
        for (Metal metalType : Metal.values())
        {
            if (Metal.ItemType.INGOT.has(metalType) && Metal.ItemType.ROD.has(metalType))
            {
                tag(CoreTags.Items.TFC_METAL_INGOTS.get(metalType)).replace().add(TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).key());
                tag(CoreTags.Items.TFC_METAL_RODS.get(metalType)).replace().add(TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).key());
            }
        }

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(CoreTags.Items.CORE_METAL_INGOTS.get(metalType)).replace().add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).getKey());
            tag(CoreTags.Items.CORE_METAL_RODS.get(metalType)).replace().add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).getKey());
        }

        tag(Tags.Items.STORAGE_BLOCKS_COPPER).remove(getKey(Blocks.COPPER_BLOCK));
        tag(Tags.Items.STORAGE_BLOCKS_GOLD).remove(getKey(Blocks.GOLD_BLOCK));
        tag(CoreTags.Items.STORAGE_BLOCKS_CAST_IRON).remove(CBCBlocks.CAST_IRON_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_STEEL).remove(CBCBlocks.STEEL_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_BRONZE).remove(CBCBlocks.BRONZE_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_BRASS).remove(AllBlocks.BRASS_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_ZINC).remove(AllBlocks.ZINC_BLOCK.getId());

        tag(TFCTags.Items.TOOLS_KNIFE)
                .remove(getKey(ModItems.NETHERITE_KNIFE.get()))
                .remove(getKey(ModItems.DIAMOND_KNIFE.get()))
                .remove(getKey(ModItems.GOLDEN_KNIFE.get()))
                .remove(getKey(ModItems.IRON_KNIFE.get()))
                .remove(getKey(ModItems.FLINT_KNIFE.get()));


        tag(Tags.Items.INGOTS)
                .remove(getKey(Items.GOLD_INGOT))
                .remove(getKey(Items.IRON_INGOT))
                .remove(getKey(Items.COPPER_INGOT))
                .remove(AllItems.BRASS_INGOT.getKey())
                .remove(AllItems.ZINC_INGOT.getKey())
                .remove(AllItems.ANDESITE_ALLOY.getKey());
    }

    private void generateOre()
    {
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
            // if it's an ore such as bituminous coal
            if (!oreType.hasBlock())
            {
                this.tag(Tags.Items.ORES).add(getKey(CoreBlocks.BASIC_ORES.get(oreType)));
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

        for (Rock rockType : Rock.values())
        {
            this.tag(AZURITE_ORES).add(getKey(CoreBlocks.ORES.get(rockType).get(CoreOres.AZURITE)));
            this.tag(SHIMMERSTONE_ORES).add(getKey(CoreBlocks.ORES.get(rockType).get(CoreOres.SHIMMERSTONE)));
        }

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                this.tag(AZURITE_ORES).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.AZURITE)));
                this.tag(SHIMMERSTONE_ORES).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.SHIMMERSTONE)));
                add(CoreBlocks.ORE_DEPOSITS.get(rockType), List.of(TFCTags.Items.ORE_DEPOSITS));
            }
        }

        tag(CoreTags.Items.DUSTS_SULFUR).add(TFCItems.ORE_POWDERS.get(Ore.SULFUR).key());

        tag(Tags.Items.GEMS_DIAMOND).replace().add(TFCItems.GEMS.get(Ore.DIAMOND).key());
        tag(Tags.Items.GEMS_EMERALD).replace().add(TFCItems.GEMS.get(Ore.EMERALD).key());
        tag(Tags.Items.GEMS_LAPIS).replace().add(TFCItems.GEMS.get(Ore.LAPIS_LAZULI).key());

        for (Ore oreType : Ore.values())
        {
            if (oreType.isGem())
            {
                tag(CoreTags.Items.GEMS).replace().add(TFCItems.GEMS.get(oreType).key());
            }
        }
    }

    private void generateRock()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {

            this.tag(Tags.Items.COBBLESTONES_NORMAL).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE)));
            this.tag(Tags.Items.COBBLESTONES_MOSSY).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE)));

            this.tag(TFCTags.Items.STONES_HARDENED).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED)));

            this.tag(Tags.Items.STONES).add(getKey(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).value()));

            this.tag(Tags.Items.COBBLESTONES)
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE)))
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE)));

            this.tag(ItemTags.STAIRS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).stair()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).stair()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).stair()));

            this.tag(ItemTags.SLABS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).slab()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).slab()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).slab()));

            this.tag(ItemTags.WALLS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).wall()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).wall()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).wall()));

            this.tag(ItemTags.STONE_BRICKS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS)));
            this.tag(TFCTags.Items.AQUEDUCTS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT)));
            this.tag(Tags.Items.GRAVELS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL)));

            this.tag(TFCTags.Items.STONES_LOOSE)
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE)))
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE)));

            if (rockType.hasVariants())
            {
                this.tag(ItemTags.STONE_BRICKS)
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BRICKS)))
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS)))
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED)));

                this.tag(TFCTags.Items.STONES_SMOOTH).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SMOOTH)));

                this.tag(ItemTags.STAIRS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).stair()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).stair()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).stair()));

                this.tag(ItemTags.SLABS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).slab()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).slab()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).slab()));

                this.tag(ItemTags.WALLS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).wall()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).wall()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).wall()));

                this.tag(TFCTags.Items.STONES_PRESSURE_PLATES).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE)));

                this.tag(ItemTags.STONE_BUTTONS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON)));
                this.tag(ItemTags.BUTTONS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON)));
            }

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                this.tag(CoreTags.Items.MAGMA_BLOCKS).add(getKey(CoreBlocks.MAGMA_BLOCKS.get(rockType)));
            }
        }

        tag(Tags.Items.COBBLESTONES_DEEPSLATE).remove(getKey(Blocks.COBBLED_DEEPSLATE)).add(getKey(CoreBlocks.ROCK_BLOCKS.get(CoreRocks.NEPHELINITE).get(Rock.BlockType.COBBLE)));
        tag(Tags.Items.COBBLESTONES_INFESTED).remove(getKey(Blocks.INFESTED_COBBLESTONE));
        tag(Tags.Items.COBBLESTONES_MOSSY).remove(getKey(Blocks.MOSSY_COBBLESTONE));
        tag(Tags.Items.COBBLESTONES_NORMAL).remove(getKey(Blocks.COBBLESTONE));

        for (Rock rockType : Rock.values())
        {
            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(CoreTags.Items.MAGMA_BLOCKS).add(getKey(TFCBlocks.MAGMA_BLOCKS.get(rockType).asItem()));
            }
        }

        tag(Tags.Items.STONES)
                .remove(getKey(APBlocks.MYONITE.get()))
                .remove(getKey(Blocks.DIORITE))
                .remove(getKey(Blocks.ANDESITE))
                .remove(getKey(Blocks.GRANITE))
                .remove(getKey(Blocks.TUFF))
                .remove(getKey(SpectrumBlocks.SHALE_CLAY.get()))
                .remove(getKey(SpectrumBlocks.PYRITE.get()))
                .remove(Quark.asResource("myalite"))
                .remove(Quark.asResource("permafrost"));
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            this.tag(TFCTags.Items.LUMBER).add(getKey(CoreItems.LUMBER.get(woodType).get()));

            this.tag(TFCTags.Items.TWIGS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));
            this.tag(TFCTags.Items.CAN_BE_LIT_ON_TORCH).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));
            this.tag(Tags.Items.RODS_WOODEN).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));

            this.tag(TFCTags.Items.SUPPORT_BEAMS).add(getKey(CoreItems.SUPPORTS.get(woodType).get()));
            this.tag(TFCTags.Items.SCRIBING_TABLES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SCRIBING_TABLE)));
            this.tag(TFCTags.Items.SEWING_TABLES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SEWING_TABLE)));
            this.tag(TFCTags.Items.LOOMS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.LOOM)));
            this.tag(TFCTags.Items.TOOL_RACKS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TOOL_RACK)));
            this.tag(TFCTags.Items.SLUICES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SLUICE)));
            this.tag(TFCTags.Items.BARRELS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL)));
            this.tag(TFCTags.Items.MINECART_HOLDABLE).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL)));
        }

        add(CoreBlocks.SPECTRUM_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));
        add(CoreBlocks.TFC_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));
        add(CoreBlocks.AFC_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));

        tag(Tags.Items.CHESTS_WOODEN).remove(getKey(Blocks.CHEST)).remove(getKey(Blocks.TRAPPED_CHEST));
        tag(Tags.Items.CHESTS_TRAPPED).remove(getKey(Blocks.TRAPPED_CHEST));
    }

    private void generateGemstones()
    {
        //TODO: add relevant gemstone related tags, ie: clusters, budding blocks.
    }

    private void generateCeramics()
    {
        for (CoreClay clayType : CoreClay.values())
        {
            for (CoreClay.ItemType itemType : CoreClay.ItemType.values())
            {
                if (itemType.getType() == CoreClay.ItemPartType.UNFIRED_MOLD && itemType != CoreClay.ItemType.INGOT)
                {
                    this.tag(TFCTags.Items.UNFIRED_MOLDS).add(CoreItems.CERAMICS.get(clayType).get(itemType).getKey());
                    this.tag(CoreTags.Items.CLAY_RECYCLING_5.get(clayType)).add(CoreItems.CERAMICS.get(clayType).get(itemType).getKey());
                }
            }

            this.tag(CoreTags.Items.CLAY_BRICKS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BRICK).getKey());
            this.tag(Tags.Items.BRICKS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.BRICK).getKey());

            this.tag(TFCTags.Items.VESSELS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.VESSEL).getKey());
            this.tag(CoreTags.Items.UNFIRED_VESSELS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_VESSEL).getKey());
            this.tag(TFCTags.Items.UNFIRED_VESSELS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_VESSEL).getKey());
            this.tag(TFCTags.Items.FLUID_ITEM_INGREDIENT_EMPTY_CONTAINERS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.JUG).getKey());
            this.tag(UPRIGHT_ON_BELT).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.JUG).getKey());

            this.tag(TFCTags.Items.LARGE_VESSELS)
                    .add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_LARGE_VESSEL).getKey())
                    .add(getKey(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL)));

            this.tag(TFCTags.Items.FIRED_VESSELS).add(getKey(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL)));
            this.tag(TFCTags.Items.UNFIRED_LARGE_VESSELS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_LARGE_VESSEL).getKey());

            this.tag(CoreTags.Items.CLAY_RECYCLING_5.get(clayType)).add(
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_VESSEL).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_JUG).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_POT).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_SPINDLE_HEAD).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_PAN).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BLOWPIPE).getKey()
            );

            this.tag(CoreTags.Items.CLAY_RECYCLING_1.get(clayType)).add(
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BRICK).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BOWL).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_FLOWER_POT).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.INGOT).getKey()
            );

            this.tag(TFCTags.Items.UNFIRED_POTTERY).add(
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BRICK).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BOWL).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_FLOWER_POT).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_VESSEL).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_JUG).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_POT).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_SPINDLE_HEAD).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_PAN).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_BLOWPIPE).getKey(),
                    CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.UNFIRED_LARGE_VESSEL).getKey()
            );

            if (!clayType.hasReducedSet())
            {
                this.tag(CoreTags.Items.CLAY_BALLS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.CLAY_BALL).getKey());
            }
        }

        this.tag(CoreTags.Items.UNFIRED_VESSELS).add(TFCItems.UNFIRED_VESSEL.key());

        for (DyeColor color : DyeColor.values())
        {
            this.tag(CoreTags.Items.UNFIRED_VESSELS).add(TFCItems.UNFIRED_GLAZED_VESSELS.get(color).key());
        }

        for (Metal.ItemType itemType: Metal.ItemType.values())
        {
            if (itemType.hasMold() && itemType != Metal.ItemType.INGOT)
            {
                this.tag(TFCTags.Items.UNFIRED_MOLDS).add(CoreItems.UNFIRED_FIRE_MOLDS.get(itemType).getKey());
                this.tag(TFCTags.Items.FIRED_MOLDS).add(CoreItems.FIRE_MOLDS.get(itemType).getKey());
            }
        }

        this.tag(CoreTags.Items.KAOLIN_CLAYS)
                .add(getKey(TFCBlocks.KAOLIN_CLAY_GRASS.asItem()))
                .add(getKey(TFCBlocks.WHITE_KAOLIN_CLAY.asItem()))
                .add(getKey(TFCBlocks.PINK_KAOLIN_CLAY.asItem()))
                .add(getKey(TFCBlocks.RED_KAOLIN_CLAY.asItem()));

        tag(CoreTags.Items.CLAY_BALLS)
                .add(getKey(Items.CLAY_BALL))
                .add(TFCItems.FIRE_CLAY.key())
                .add(TFCItems.KAOLIN_CLAY.key());

        tag(CoreTags.Items.CLAY_BRICKS).add(TFCItems.UNFIRED_BRICK.key());
    }

    private void generateNature()
    {
        add(CoreBlocks.FRUIT_TREE_LEAVES, List.of(ItemTags.LEAVES));
        add(CoreBlocks.FRUIT_TREE_SAPLINGS, List.of(ItemTags.SAPLINGS));
        add(CoreBlocks.WILD_CROPS, List.of(TFCTags.Items.WILD_CROPS));

        tag(Tags.Items.CROPS_BEETROOT).replace().add(TFCItems.FOOD.get(Food.BEET).key());
        tag(CoreTags.Items.CROPS_BELL_PEPPER).replace()
                .add(TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).key());
        tag(CoreTags.Items.CROPS_CABBAGE).replace().add(TFCItems.FOOD.get(Food.CABBAGE).key());
        tag(Tags.Items.CROPS_CACTUS).replace().add(TFCItems.CACTUS_WOOD.key());
        tag(Tags.Items.CROPS_COCOA_BEAN).replace().add(FLItems.FOODS.get(FLFood.COCOA_BEANS).key());
        tag(CoreTags.Items.CROPS_GRAIN).replace().addTag(CoreTags.Items.FOODS_GRAIN);
        tag(Tags.Items.CROPS_MELON).replace().add(getKey(TFCBlocks.MELON.asItem()));
        tag(CoreTags.Items.CROPS_ONION).replace().add(TFCItems.FOOD.get(Food.ONION).key());
        tag(Tags.Items.CROPS_POTATO).replace()
                .add(TFCItems.FOOD.get(Food.POTATO).key())
                .add(TFCItems.FOOD.get(Food.BAKED_POTATO).key());
        tag(Tags.Items.CROPS_PUMPKIN).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));
        tag(CoreTags.Items.CROPS_RICE).replace()
                .add(TFCItems.FOOD.get(Food.RICE_GRAIN).key())
                .add(TFCItems.FOOD.get(Food.RICE_FLOUR).key())
                .add(TFCItems.FOOD.get(Food.COOKED_RICE).key());
        tag(Tags.Items.CROPS_SUGAR_CANE).replace().add(TFCItems.FOOD.get(Food.SUGARCANE).key());
        tag(CoreTags.Items.CROPS_TOMATO).replace().add(TFCItems.FOOD.get(Food.TOMATO).key());
        tag(Tags.Items.CROPS_WHEAT).replace()
                .add(TFCItems.FOOD.get(Food.WHEAT_GRAIN).key())
                .add(TFCItems.FOOD.get(Food.WHEAT_FLOUR).key());

        tag(Tags.Items.PUMPKINS).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));

        tag(CoreTags.Items.STRAW).replace().add(TFCItems.STRAW.key());

        tag(Tags.Items.PUMPKINS_NORMAL).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));
        tag(Tags.Items.SEEDS_WHEAT).replace().add(TFCItems.CROP_SEEDS.get(Crop.WHEAT).key());
        tag(Tags.Items.SEEDS_PUMPKIN).replace().add(TFCItems.CROP_SEEDS.get(Crop.PUMPKIN).key());
        tag(Tags.Items.SEEDS_MELON).replace().add(TFCItems.CROP_SEEDS.get(Crop.MELON).key());
        tag(Tags.Items.SEEDS_BEETROOT).replace().add(TFCItems.CROP_SEEDS.get(Crop.BEET).key());
        tag(CoreTags.Items.SEEDS_COCOA).replace().add(FLItems.FOODS.get(FLFood.COCOA_BEANS).key());

        tag(CoreTags.Items.KELP).replace()
                .add(getKey(TFCBlocks.PLANTS.get(Plant.LEAFY_KELP).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.WINGED_KELP).get()));

        tag(Tags.Items.SEEDS)
                .remove(getKey(Items.WHEAT_SEEDS))
                .remove(getKey(Items.BEETROOT_SEEDS))
                .remove(getKey(Items.PUMPKIN_SEEDS))
                .remove(getKey(Items.MELON_SEEDS))
                .remove(getKey(Items.CARROT))
                .remove(getKey(Items.POTATO))
                .remove(getKey(ModItems.CABBAGE_SEEDS.get()))
                .remove(getKey(ModItems.TOMATO_SEEDS.get()))
                .remove(getKey(ModItems.RICE.get()))
                //ugly to have the whole thing here, but both FD and RD have a "ModItems" class...
                .remove(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BEANS.getKey())
                .remove(com.phantomwing.rusticdelight.item.ModItems.COTTON_SEEDS.getKey())
                .remove(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SEEDS.getKey());
    }

    private void generateColors()
    {
        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BLACK))
                .add(getKey(Items.WITHER_ROSE))
                .add(getKey(Items.INK_SAC))
                .add(TFCItems.ORES.get(Ore.BITUMINOUS_COAL).key())
                .add(TFCItems.POWDERS.get(Powder.CHARCOAL).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.YELLOW))
                .add(TFCItems.ORE_POWDERS.get(Ore.LIMONITE).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.CALENDULA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.DANDELION).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MEADS_MILKWEED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.GOLDENROD).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_YELLOW).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.DESERT_FLAME).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.YELLOW_WATER_LILY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.ELEGANT_SUNBURST_LICHEN).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.YELLOW_SAXIFRAGE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BUTTERCUP).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SUNFLOWER).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.WHITE))
                .add(getKey(Items.BONE_MEAL))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.HOUSTONIA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.LILY_OF_THE_VALLEY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.EDELWEISS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.OXEYE_DAISY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BEACHGRASS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PRIMROSE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_WHITE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TRILLIUM).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SPANISH_MOSS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_WHITE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.WHITE_WATER_LILY).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.RED))
                .add(TFCItems.ORE_POWDERS.get(Ore.HEMATITE).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.GUZMANIA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.POPPY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.ROSE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_RED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TROPICAL_MILKWEED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_RED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.VRIESEA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.ANTHURIUM).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BLOOD_LILY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.HELICONIA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.KANGAROO_PAW).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TANK_BROMELIAD).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.KINNIKINNICK).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.PURPLE))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.ALLIUM).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BLACK_ORCHID).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PEROVSKIA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BLUE_GINGER).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PICKERELWEED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.HEATHER).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PURPLE_WATER_LILY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SHAWIASH).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.PINK))
                .add(getKey(SpectrumBlocks.SWEET_PEA.get()))
                .add(TFCItems.POWDERS.get(Powder.KAOLINITE).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.FOXGLOVE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SACRED_DATURA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_PINK).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_PINK).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.HIBISCUS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.LOTUS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MAIDEN_PINK).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MOSS_CAMPION).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.RAMUNDA).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.ORANGE))
                .add(getKey(SpectrumBlocks.APRICOTTI.get()))
                .add(TFCItems.ORE_POWDERS.get(Ore.SYLVITE).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.NATIVE_COPPER).key())
                .add(getKey(Blocks.TORCHFLOWER))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BUTTERFLY_MILKWEED).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.CANNA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.QANTU).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PALASH).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.NASTURTIUM).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.STRELITZIA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_ORANGE).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.WATER_CANNA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MARIGOLD).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.FLAME_VINE).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.MAGENTA))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.ATHYRIUM_FERN).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MORNING_GLORY).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PULSATILLA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.LILAC).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SILVER_SPURFLOWER).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.AZALEA).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIME))
                .add(getKey(TFCBlocks.SEA_PICKLE.get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MOSS).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIGHT_GRAY))
                .add(TFCItems.ORE_POWDERS.get(Ore.NATIVE_SILVER).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.SPHALERITE).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.YUCCA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SILVER_BROMELIAD).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIGHT_BLUE))
                .add(getKey(Blocks.PITCHER_PLANT));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.GREEN))
                .add(TFCItems.ORE_POWDERS.get(Ore.MALACHITE).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.BISMUTHINITE).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BARREL_CACTUS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.REINDEER_LICHEN).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SILKEN_PINCUSHION_CACTUS).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PRICKLY_PEAR).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PRICKLY_PEAR_PURPLE).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.GRAY))
                .add(TFCItems.ORE_POWDERS.get(Ore.MAGNETITE).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.CASSITERITE).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.TETRAHEDRITE).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.CYAN))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.LABRADOR_TEA).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SAPPHIRE_TOWER).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.MOUNTAIN_HULLWORT).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.PENWORTEL).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BROWN))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.SARGASSUM).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.FIELD_HORSETAIL).get()))
                .add(TFCItems.ORE_POWDERS.get(Ore.GARNIERITE).key())
                .add(TFCItems.ORES.get(Ore.LIGNITE).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BLUE))
                .add(TFCItems.ORE_POWDERS.get(Ore.GRAPHITE).key())
                .add(TFCItems.ORE_POWDERS.get(Ore.LAPIS_LAZULI).key())
                .add(getKey(TFCBlocks.PLANTS.get(Plant.BLUE_ORCHID).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.GRAPE_HYACINTH).get()))
                .add(getKey(TFCBlocks.PLANTS.get(Plant.CORNFLOWER).get()));
    }

    private void generateGlass()
    {
        this.tag(CoreTags.Items.MOLTEN_GLASS).add(getKey(CoreBlocks.CLEAR_MOLTEN_GLASS.get()));
        add(CoreBlocks.COLORED_MOLTEN_GLASS, List.of(CoreTags.Items.MOLTEN_GLASS));

        this.tag(CoreTags.Items.LEAD_GLASS).add(getKey(CoreBlocks.CLEAR_LEAD_GLASS.get()));
        add(CoreBlocks.COLOURED_LEAD_GLASS, List.of(CoreTags.Items.LEAD_GLASS));

        this.tag(CoreTags.Items.LEAD_GLASS_PANES).add(getKey(CoreBlocks.CLEAR_LEAD_GLASS_PANE.get()));
        add(CoreBlocks.COLOURED_LEAD_GLASS_PANE, List.of(CoreTags.Items.LEAD_GLASS_PANES));

        tag(TFCTags.Items.BOWL_POWDERS).add(AllItems.POWDERED_OBSIDIAN.getKey());

        tag(CoreTags.Items.GLASS_PANES_CHEAP).replace()
                .add(getKey(Blocks.GLASS_PANE))
                .add(getKey(Blocks.RED_STAINED_GLASS_PANE))
                .add(getKey(Blocks.PINK_STAINED_GLASS_PANE))
                .add(getKey(Blocks.WHITE_STAINED_GLASS_PANE))
                .add(getKey(Blocks.ORANGE_STAINED_GLASS_PANE))
                .add(getKey(Blocks.YELLOW_STAINED_GLASS_PANE))
                .add(getKey(Blocks.GREEN_STAINED_GLASS_PANE))
                .add(getKey(Blocks.CYAN_STAINED_GLASS_PANE))
                .add(getKey(Blocks.BLUE_STAINED_GLASS_PANE))
                .add(getKey(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
                .add(getKey(Blocks.MAGENTA_STAINED_GLASS_PANE))
                .add(getKey(Blocks.PURPLE_STAINED_GLASS_PANE))
                .add(getKey(Blocks.GRAY_STAINED_GLASS_PANE))
                .add(getKey(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
                .add(getKey(Blocks.BLACK_STAINED_GLASS_PANE))
                .add(getKey(Blocks.LIME_STAINED_GLASS_PANE))
                .add(getKey(Blocks.BROWN_STAINED_GLASS_PANE));

        tag(CoreTags.Items.LENS).add(TFCItems.LENS.key());
        for (DyeColor dyeColor : DyeColor.values())
        {
            tag(CoreTags.Items.LENS).add(CoreItems.COLORED_LENS.get(dyeColor).getKey());
        }
    }

    private void generateFood()
    {
        tag(CoreTags.Items.SPICES).addTag(CoreTags.Items.SAVOURY_SPICES).addTag(CoreTags.Items.SWEET_SPICES);

        tag(CoreTags.Items.SAVOURY_SPICES)
                .add(getKey(CauponaData.References.Items.GARUM_SPICE_JAR.value()))
                .add(getKey(CauponaData.References.Items.SAPA_SPICE_JAR.value()))
                .add(getKey(CauponaData.References.Items.VINEGAR_SPICE_JAR.value()))
                .add(getKey(CauponaData.References.Items.ASAFOETIDA_SPICE_JAR.value()))
                .add(FLItems.SPICES.get(Spice.BASIL_LEAVES).key())
                .add(FLItems.SPICES.get(Spice.CHOPPED_CILANTRO).key())
                .add(FLItems.SPICES.get(Spice.ALLSPICE).key())
                .add(FLItems.SPICES.get(Spice.BAY_LEAVES).key())
                .add(FLItems.SPICES.get(Spice.GROUND_CUMIN).key());

        tag(CoreTags.Items.SWEET_SPICES)
                .add(SpectrumItems.MYCEYLON.getKey())
                .add(getKey(CauponaData.References.Items.CHIVES_SPICE_JAR.value()))
                .add(getKey(CauponaData.References.Items.SUGAR_SPICE_JAR.value()))
                .add(FLItems.SPICES.get(Spice.ALLSPICE).key())
                .add(FLItems.SPICES.get(Spice.VANILLA).key())
                .add(FLItems.SPICES.get(Spice.GROUND_CARDAMOM).key());

        tag(CoreTags.Items.FOODS_FOOD_POISONING)
                .addTag(CoreTags.Items.FOODS_RAW_FOWL)
                .addTag(CoreTags.Items.FOODS_DOUGH)
                .remove(getKey(Items.CHICKEN))
                .remove(getKey(ModItems.WHEAT_DOUGH.get()));

        //region Compatibility
        tag(Tags.Items.DRINKS_MILK).remove(getKey(Items.MILK_BUCKET));

        tag(CoreTags.Items.FOODS_COOKED_FISH_COD).replace().addTag(CoreTags.Items.FOODS_COOKED_COD); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_FISH_SALMON).replace().addTag(CoreTags.Items.FOODS_COOKED_SALMON); //compatibility
        tag(CoreTags.Items.FOODS_RAW_FISH_COD).replace().addTag(CoreTags.Items.FOODS_RAW_COD); //compatibility
        tag(CoreTags.Items.FOODS_RAW_FISH_SALMON).replace().addTag(CoreTags.Items.FOODS_RAW_SALMON); //compatibility

        tag(CoreTags.Items.FOODS_COOKED_MEAT_BEEF).replace().addTag(CoreTags.Items.FOODS_COOKED_BEEF); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_CHICKEN).replace().addTag(CoreTags.Items.FOODS_COOKED_CHICKEN); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_MUTTON).replace().addTag(CoreTags.Items.FOODS_COOKED_MUTTON); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_PORK).replace().addTag(CoreTags.Items.FOODS_COOKED_PORK); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_RABBIT).replace().addTag(CoreTags.Items.FOODS_COOKED_RABBIT); //compatibility

        tag(CoreTags.Items.FOODS_RAW_MEAT_BEEF).replace().addTag(CoreTags.Items.FOODS_RAW_BEEF); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_BACON).replace().add(getKey(ModItems.BACON.get())); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_MUTTON).replace().addTag(CoreTags.Items.FOODS_RAW_MUTTON); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_PORK).replace().addTag(CoreTags.Items.FOODS_RAW_PORK); //compatibility

        tag(CoreTags.Items.FOODS_FILLET_FISH).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_COD).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SALMON).key())
                .add(TFCItems.FOOD.get(Food.COOKED_BLUEGILL).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CRAPPIE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_LAKE_TROUT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_LARGEMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SMALLMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TROPICAL_FISH).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CALAMARI).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SHELLFISH).key())
                .add(TFCItems.FOOD.get(Food.COOKED_ARCTIC_CHAR).key())
                .add(TFCItems.FOOD.get(Food.COOKED_BURBOT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_MUKSUN).key())
                .add(TFCItems.FOOD.get(Food.COOKED_NORTHERN_PIKE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_RED_PIRANHA).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SPOTTED_GUDGEON).key())
                .add(TFCItems.FOOD.get(Food.COOKED_PACU).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TILAPIA).key())
                .add(TFCItems.FOOD.get(Food.COOKED_PEACOCK_BASS).key())
                .add(TFCItems.FOOD.get(Food.COD).key())
                .add(TFCItems.FOOD.get(Food.SALMON).key())
                .add(TFCItems.FOOD.get(Food.BLUEGILL).key())
                .add(TFCItems.FOOD.get(Food.CRAPPIE).key())
                .add(TFCItems.FOOD.get(Food.LAKE_TROUT).key())
                .add(TFCItems.FOOD.get(Food.LARGEMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.SMALLMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.TROPICAL_FISH).key())
                .add(TFCItems.FOOD.get(Food.CALAMARI).key())
                .add(TFCItems.FOOD.get(Food.SHELLFISH).key())
                .add(TFCItems.FOOD.get(Food.ARCTIC_CHAR).key())
                .add(TFCItems.FOOD.get(Food.BURBOT).key())
                .add(TFCItems.FOOD.get(Food.MUKSUN).key())
                .add(TFCItems.FOOD.get(Food.NORTHERN_PIKE).key())
                .add(TFCItems.FOOD.get(Food.RED_PIRANHA).key())
                .add(TFCItems.FOOD.get(Food.SPOTTED_GUDGEON).key())
                .add(TFCItems.FOOD.get(Food.PACU).key())
                .add(TFCItems.FOOD.get(Food.TILAPIA).key())
                .add(TFCItems.FOOD.get(Food.PEACOCK_BASS).key());

        tag(CoreTags.Items.FOODS_BEETROOT).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT); //compatibility
        tag(CoreTags.Items.FOODS_CARROT).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT); //compatibility
        tag(CoreTags.Items.FOODS_POTATO).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO); //compatibility
        tag(CoreTags.Items.FOODS_CABBAGE).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_CABBAGE); //compatibility
        tag(CoreTags.Items.FOODS_ONION).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_ONION); //compatibility
        tag(CoreTags.Items.FOODS_TOMATO).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO); //compatibility
        tag(CoreTags.Items.FOODS_BELL_PEPPER).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER); //compatibility
        tag(CoreTags.Items.FOODS_PUMPKIN).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_PUMPKIN); //compatibility

        tag(CoreTags.Items.FOODS_GRAIN_RICE).replace().addTag(CoreTags.Items.FOODS_RICE); //compatibility
        tag(CoreTags.Items.FOODS_BERRY).replace().addTag(CoreTags.Items.FOODS_FRUIT_BERRIES); //compatibility

        tag(CoreTags.Items.FOODS_DOUGH_WHEAT).remove(getKey(ModItems.WHEAT_DOUGH.get())); //compatibility

        tag(CoreTags.Items.FOODS_YELLOW_BELL_PEPPER).replace()
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).key())
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_YELLOW.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_YELLOW.asItem()));
        tag(CoreTags.Items.FOODS_RED_BELL_PEPPER).replace()
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).key())
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_RED.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_RED.asItem()));
        tag(CoreTags.Items.FOODS_GREEN_BELL_PEPPER).replace()
                .add(TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).key())
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_GREEN.asItem()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_GREEN.asItem()));
        //endregion

        //region Vegetables
        tag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT).replace().add(TFCItems.FOOD.get(Food.BEET).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER).replace()
                .add(TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_CABBAGE).replace().addTag(CoreTags.Items.CROPS_CABBAGE);
        tag(CoreTags.Items.FOODS_VEGETABLE_CARROT).replace().add(TFCItems.FOOD.get(Food.CARROT).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_TOMATO).replace().add(TFCItems.FOOD.get(Food.TOMATO).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_ONION).replace().add(TFCItems.FOOD.get(Food.ONION).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_POTATO).replace()
                .add(TFCItems.FOOD.get(Food.POTATO).key())
                .add(TFCItems.FOOD.get(Food.BAKED_POTATO).key());
        tag(CoreTags.Items.FOODS_VEGETABLE_PUMPKIN).replace()
                .add(TFCItems.FOOD.get(Food.PUMPKIN_CHUNKS).key())
                .add(getKey(TFCBlocks.PUMPKIN.get()));

        tag(CoreTags.Items.FOODS_DRIED_KELP).replace().add(TFCItems.FOOD.get(Food.DRIED_KELP).key());
        tag(CoreTags.Items.FOODS_EDIBLE_MUSHROOMS).replace().add(getKey(Items.BROWN_MUSHROOM));
        tag(CoreTags.Items.FOODS_FULL_VEGETABLES)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_ONION)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER)
                .add(TFCItems.FOOD.get(Food.SOYBEAN).key())
                .add(TFCItems.FOOD.get(Food.GREEN_BEAN).key())
                .add(TFCItems.FOOD.get(Food.MAIZE).key());

        tag(CoreTags.Items.FOODS_ROOT_VEGETABLES)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_ONION)
                .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
                .add(TFCItems.FOOD.get(Food.CATTAIL_ROOT).key())
                .add(TFCItems.FOOD.get(Food.TARO_ROOT).key());

        tag(CoreTags.Items.FOODS_VEGETABLE)
                .remove(getKey(ModItems.ONION.get()))
                .remove(getKey(ModItems.TOMATO.get()))
                .remove(getKey(ModItems.CABBAGE.get()))
                .remove(getKey(ModItems.CABBAGE_LEAF.get()))
                .remove(getKey(ModItems.PUMPKIN_SLICE.get()))
                .remove(getKey(Items.POTATO))
                .remove(getKey(Items.CARROT))
                .remove(getKey(Items.BEETROOT))
                .remove(getKey(Items.GOLDEN_CARROT))
                .remove(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey())
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.POTATO_SLICES.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_RED.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_GREEN.asItem()))
                .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_YELLOW.asItem()));

        tag(CoreTags.Items.FOODS_SEAWEED).replace()
                .addTag(CoreTags.Items.FOODS_DRIED_KELP)
                .add(getKey(TFCBlocks.GROUNDCOVER.get(GroundcoverBlockType.SEAWEED).get()));
        //endregion

        //region Grain
        tag(CoreTags.Items.FOODS_BREAD).remove(getKey(Items.BREAD));
        tag(CoreTags.Items.FOODS_BUSHELS).replace()
                .add(TFCItems.FOOD.get(Food.WHEAT).key())
                .add(TFCItems.FOOD.get(Food.OAT).key())
                .add(TFCItems.FOOD.get(Food.RYE).key())
                .add(TFCItems.FOOD.get(Food.RICE).key())
                .add(TFCItems.FOOD.get(Food.BARLEY).key())
                .add(TFCItems.FOOD.get(Food.MAIZE).key())
                .add(getKey(SpectrumBlocks.AMARANTH_BUSHEL.get()));
        tag(CoreTags.Items.FOODS_COOKIES)
                .remove(getKey(Items.COOKIE))
                .add(SpectrumItems.MYCEYLON_COOKIE.getKey());
        tag(CoreTags.Items.FOODS_COOKIE_DOUGH)
                .add(CoreItems.FOODS.get(CoreFoods.General.COFFEE_COOKIE_DOUGH).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.CHERRY_BLOSSOM_COOKIE_DOUGH).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.HONEY_COOKIE_DOUGH).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.SWEET_BERRY_COOKIE_DOUGH).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.MYCEYLON_COOKIE_DOUGH).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.SYRUP_COOKIE_DOUGH).getKey());
        tag(CoreTags.Items.FOODS_CAKE_BASE)
                .add(CoreItems.FOODS.get(CoreFoods.General.CAKE_BASE).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.CHOCOLATE_CAKE_BASE).getKey())
                .add(CoreItems.FOODS.get(CoreFoods.General.HONEY_CAKE_BASE).getKey());
        tag(CoreTags.Items.FOODS_DOUGH)
                .remove(AllItems.DOUGH.getKey())
                .remove(getKey(ModItems.WHEAT_DOUGH.get()));
        tag(CoreTags.Items.FOODS_FLOUR)
                .add(CoreItems.FOODS.get(CoreFoods.General.AMARANTH_FLOUR).getKey())
                .remove(AllItems.WHEAT_FLOUR.getKey()); //TODO: port amaranth flour to mod
        tag(CoreTags.Items.FOODS_RICE)
                .add(TFCItems.FOOD.get(Food.RICE_GRAIN).key())
                .add(TFCItems.FOOD.get(Food.COOKED_RICE).key())
                .add(TFCItems.FOOD.get(Food.RICE_FLOUR).key());
        tag(CoreTags.Items.FOODS_GRAIN).remove(getKey(ModItems.RICE.get()));
        tag(CoreTags.Items.FOODS_MAIZE).add(TFCItems.FOOD.get(Food.MAIZE).key());
        //endregion

        //region Fruits
        tag(CoreTags.Items.FOODS_FRUIT_CHERRY).replace().add(TFCItems.FOOD.get(Food.CHERRY).key()); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES_RED).remove(getKey(Items.SWEET_BERRIES)); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES_GLOW).remove(getKey(Items.GLOW_BERRIES)); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_APPLES).replace()
                .add(TFCItems.FOOD.get(Food.RED_APPLE).key())
                .add(TFCItems.FOOD.get(Food.GREEN_APPLE).key());
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES).replace()
                .add(TFCItems.FOOD.get(Food.BLACKBERRY).key())
                .add(TFCItems.FOOD.get(Food.BLUEBERRY).key())
                .add(TFCItems.FOOD.get(Food.BUNCHBERRY).key())
                .add(TFCItems.FOOD.get(Food.ELDERBERRY).key())
                .add(TFCItems.FOOD.get(Food.CLOUDBERRY).key())
                .add(TFCItems.FOOD.get(Food.CRANBERRY).key())
                .add(TFCItems.FOOD.get(Food.RASPBERRY).key())
                .add(TFCItems.FOOD.get(Food.GOOSEBERRY).key())
                .add(TFCItems.FOOD.get(Food.STRAWBERRY).key())
                .add(TFCItems.FOOD.get(Food.SNOWBERRY).key())
                .add(TFCItems.FOOD.get(Food.WINTERGREEN_BERRY).key())
                .add(FLItems.NIGHTSHADE_BERRY.key())
                .add(CauponaData.References.Items.WOLFBERRIES.key())
                .add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
        tag(CoreTags.Items.FOODS_FRUIT)
                .remove(getKey(Items.MELON_SLICE))
                .remove(getKey(Items.APPLE))
                .remove(getKey(Items.GOLDEN_APPLE))
                .remove(getKey(Items.ENCHANTED_GOLDEN_APPLE))
                .remove(getKey(Items.SWEET_BERRIES))
                .remove(getKey(Items.GLOW_BERRIES))
                .remove(AllItems.HONEYED_APPLE.getKey());
        //endregion

        //region Combined Meats
        tag(CoreTags.Items.FOODS_MEATS).replace().addTag(CoreTags.Items.FOODS_COOKED_MEAT).addTag(CoreTags.Items.FOODS_RAW_MEAT);
        tag(CoreTags.Items.FOODS_RABBIT).replace().addTag(CoreTags.Items.FOODS_COOKED_RABBIT).addTag(CoreTags.Items.FOODS_RAW_RABBIT);
        tag(CoreTags.Items.FOODS_RED_MEAT).replace().addTag(CoreTags.Items.FOODS_COOKED_RED_MEAT).addTag(CoreTags.Items.FOODS_RAW_RED_MEAT);
        tag(CoreTags.Items.FOODS_BEEF).replace().addTag(CoreTags.Items.FOODS_COOKED_BEEF).addTag(CoreTags.Items.FOODS_RAW_BEEF);
        tag(CoreTags.Items.FOODS_PORK).replace().addTag(CoreTags.Items.FOODS_COOKED_PORK).addTag(CoreTags.Items.FOODS_RAW_PORK);
        tag(CoreTags.Items.FOODS_MUTTON).replace().addTag(CoreTags.Items.FOODS_COOKED_MUTTON).addTag(CoreTags.Items.FOODS_RAW_MUTTON);
        tag(CoreTags.Items.FOODS_FOWL).replace().addTag(CoreTags.Items.FOODS_COOKED_FOWL).addTag(CoreTags.Items.FOODS_RAW_FOWL);
        tag(CoreTags.Items.FOODS_CHICKEN).replace().addTag(CoreTags.Items.FOODS_COOKED_CHICKEN).addTag(CoreTags.Items.FOODS_RAW_CHICKEN);
        tag(CoreTags.Items.FOODS_FISH).addTag(CoreTags.Items.FOODS_COOKED_FISH).addTag(CoreTags.Items.FOODS_RAW_FISH);
        tag(CoreTags.Items.FOODS_COD).replace().addTag(CoreTags.Items.FOODS_COOKED_COD).addTag(CoreTags.Items.FOODS_RAW_COD);
        tag(CoreTags.Items.FOODS_SALMON).replace().addTag(CoreTags.Items.FOODS_COOKED_SALMON).addTag(CoreTags.Items.FOODS_RAW_SALMON);
        tag(CoreTags.Items.FOODS_SQUID).replace().addTag(CoreTags.Items.FOODS_COOKED_SQUID).addTag(CoreTags.Items.FOODS_RAW_SQUID);
        //endregion

        //region Cooked Meats
        tag(CoreTags.Items.FOODS_COOKED_MEAT).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_RED_MEAT)
                .addTag(CoreTags.Items.FOODS_COOKED_FOWL);
        tag(CoreTags.Items.FOODS_COOKED_RABBIT).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_RABBIT).key());
        tag(CoreTags.Items.FOODS_COOKED_RED_MEAT).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_MUTTON)
                .addTag(CoreTags.Items.FOODS_COOKED_PORK)
                .addTag(CoreTags.Items.FOODS_COOKED_BEEF)
                .add(TFCItems.FOOD.get(Food.COOKED_HORSE_MEAT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_BEAR).key())
                .add(TFCItems.FOOD.get(Food.COOKED_VENISON).key())
                .add(TFCItems.FOOD.get(Food.COOKED_WOLF).key())
                .add(TFCItems.FOOD.get(Food.COOKED_HYENA).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CHEVON).key())
                .add(TFCItems.FOOD.get(Food.COOKED_GRAN_FELINE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TURTLE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_ARMADILLO).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CAMELIDAE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_BISON).key());
        tag(CoreTags.Items.FOODS_COOKED_BEEF).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_BEEF).key())
                .add(getKey(ModItems.BEEF_PATTY.get()));
        tag(CoreTags.Items.FOODS_COOKED_PORK).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_PORK).key())
                .add(FLItems.FOODS.get(FLFood.COOKED_BACON).key())
                .add(getKey(ModItems.COOKED_BACON.get()));
        tag(CoreTags.Items.FOODS_COOKED_MUTTON).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_MUTTON).key())
                .add(getKey(ModItems.COOKED_MUTTON_CHOPS.get()));
        tag(CoreTags.Items.FOODS_COOKED_FOWL).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_CHICKEN)
                .add(TFCItems.FOOD.get(Food.COOKED_PHEASANT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TURKEY).key())
                .add(TFCItems.FOOD.get(Food.COOKED_DUCK).key())
                .add(TFCItems.FOOD.get(Food.COOKED_GROUSE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_PEAFOWL).key());
        tag(CoreTags.Items.FOODS_COOKED_CHICKEN).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_CHICKEN).key())
                .add(getKey(ModItems.COOKED_CHICKEN_CUTS.get()));
        tag(CoreTags.Items.FOODS_COOKED_FISH).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_COD)
                .addTag(CoreTags.Items.FOODS_COOKED_SALMON)
                .add(TFCItems.FOOD.get(Food.COOKED_BLUEGILL).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CRAPPIE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_LAKE_TROUT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_LARGEMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SMALLMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TROPICAL_FISH).key())
                .add(TFCItems.FOOD.get(Food.COOKED_CALAMARI).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SHELLFISH).key())
                .add(TFCItems.FOOD.get(Food.COOKED_ARCTIC_CHAR).key())
                .add(TFCItems.FOOD.get(Food.COOKED_BURBOT).key())
                .add(TFCItems.FOOD.get(Food.COOKED_MUKSUN).key())
                .add(TFCItems.FOOD.get(Food.COOKED_NORTHERN_PIKE).key())
                .add(TFCItems.FOOD.get(Food.COOKED_RED_PIRANHA).key())
                .add(TFCItems.FOOD.get(Food.COOKED_SPOTTED_GUDGEON).key())
                .add(TFCItems.FOOD.get(Food.COOKED_PACU).key())
                .add(TFCItems.FOOD.get(Food.COOKED_TILAPIA).key())
                .add(TFCItems.FOOD.get(Food.COOKED_PEACOCK_BASS).key())
                .add(getKey(ModItems.COOKED_COD_SLICE.get()))
                .add(getKey(ModItems.COOKED_SALMON_SLICE.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI_SLICE.get()));
        tag(CoreTags.Items.FOODS_COOKED_COD).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_COD).key());
        tag(CoreTags.Items.FOODS_COOKED_SALMON).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_SALMON).key());
        tag(CoreTags.Items.FOODS_COOKED_SQUID).replace()
                .add(TFCItems.FOOD.get(Food.COOKED_CALAMARI).key())
                .add(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI_SLICE.getKey());
        //endregion

        //region Raw Meats
        tag(CoreTags.Items.FOODS_RAW_MEAT)
                .addTag(CoreTags.Items.FOODS_RAW_RED_MEAT)
                .addTag(CoreTags.Items.FOODS_RAW_FOWL)
                .remove(getKey(Items.BEEF))
                .remove(getKey(Items.CHICKEN))
                .remove(getKey(Items.MUTTON))
                .remove(getKey(Items.PORKCHOP))
                .remove(getKey(Items.RABBIT));
        tag(CoreTags.Items.FOODS_RAW_RABBIT).replace()
                .add(TFCItems.FOOD.get(Food.RABBIT).key());
        tag(CoreTags.Items.FOODS_RAW_RED_MEAT).replace()
                .addTag(CoreTags.Items.FOODS_RAW_MUTTON)
                .addTag(CoreTags.Items.FOODS_RAW_PORK)
                .addTag(CoreTags.Items.FOODS_RAW_BEEF)
                .add(TFCItems.FOOD.get(Food.HORSE_MEAT).key())
                .add(TFCItems.FOOD.get(Food.BEAR).key())
                .add(TFCItems.FOOD.get(Food.VENISON).key())
                .add(TFCItems.FOOD.get(Food.WOLF).key())
                .add(TFCItems.FOOD.get(Food.HYENA).key())
                .add(TFCItems.FOOD.get(Food.CHEVON).key())
                .add(TFCItems.FOOD.get(Food.GRAN_FELINE).key())
                .add(TFCItems.FOOD.get(Food.TURTLE).key())
                .add(TFCItems.FOOD.get(Food.ARMADILLO).key())
                .add(TFCItems.FOOD.get(Food.CAMELIDAE).key())
                .add(TFCItems.FOOD.get(Food.BISON).key());
        tag(CoreTags.Items.FOODS_RAW_BEEF).replace()
                .add(TFCItems.FOOD.get(Food.BEEF).key())
                .add(getKey(ModItems.MINCED_BEEF.get()));
        tag(CoreTags.Items.FOODS_RAW_PORK).replace()
                .add(TFCItems.FOOD.get(Food.PORK).key())
                .add(FLItems.FOODS.get(FLFood.BACON).key())
                .add(getKey(ModItems.BACON.get()));
        tag(CoreTags.Items.FOODS_RAW_MUTTON).replace()
                .add(TFCItems.FOOD.get(Food.MUTTON).key())
                .add(getKey(ModItems.MUTTON_CHOPS.get()));
        tag(CoreTags.Items.FOODS_RAW_FOWL).replace()
                .addTag(CoreTags.Items.FOODS_CHICKEN)
                .add(TFCItems.FOOD.get(Food.PHEASANT).key())
                .add(TFCItems.FOOD.get(Food.TURKEY).key())
                .add(TFCItems.FOOD.get(Food.DUCK).key())
                .add(TFCItems.FOOD.get(Food.GROUSE).key())
                .add(TFCItems.FOOD.get(Food.PEAFOWL).key());
        tag(CoreTags.Items.FOODS_RAW_CHICKEN).replace()
                .add(TFCItems.FOOD.get(Food.CHICKEN).key())
                .add(getKey(ModItems.CHICKEN_CUTS.get()));
        tag(CoreTags.Items.FOODS_RAW_FISH).replace()
                .addTag(CoreTags.Items.FOODS_COD)
                .addTag(CoreTags.Items.FOODS_SALMON)
                .add(TFCItems.FOOD.get(Food.BLUEGILL).key())
                .add(TFCItems.FOOD.get(Food.CRAPPIE).key())
                .add(TFCItems.FOOD.get(Food.LAKE_TROUT).key())
                .add(TFCItems.FOOD.get(Food.LARGEMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.SMALLMOUTH_BASS).key())
                .add(TFCItems.FOOD.get(Food.TROPICAL_FISH).key())
                .add(TFCItems.FOOD.get(Food.CALAMARI).key())
                .add(TFCItems.FOOD.get(Food.SHELLFISH).key())
                .add(TFCItems.FOOD.get(Food.ARCTIC_CHAR).key())
                .add(TFCItems.FOOD.get(Food.BURBOT).key())
                .add(TFCItems.FOOD.get(Food.MUKSUN).key())
                .add(TFCItems.FOOD.get(Food.NORTHERN_PIKE).key())
                .add(TFCItems.FOOD.get(Food.RED_PIRANHA).key())
                .add(TFCItems.FOOD.get(Food.SPOTTED_GUDGEON).key())
                .add(TFCItems.FOOD.get(Food.PACU).key())
                .add(TFCItems.FOOD.get(Food.TILAPIA).key())
                .add(TFCItems.FOOD.get(Food.PEACOCK_BASS).key())
                .add(getKey(ModItems.COD_SLICE.get()))
                .add(getKey(ModItems.SALMON_SLICE.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.CALAMARI.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_SLICE.get()))
                .add(SpectrumItems.KOI.getKey())
                .add(SpectrumItems.CRAWFISH.getKey());
        tag(CoreTags.Items.FOODS_RAW_COD).replace()
                .add(TFCItems.FOOD.get(Food.COD).key());
        tag(CoreTags.Items.FOODS_RAW_SALMON).replace()
                .add(TFCItems.FOOD.get(Food.SALMON).key());
        tag(CoreTags.Items.FOODS_RAW_SQUID).replace()
                .add(TFCItems.FOOD.get(Food.CALAMARI).key())
                .add(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_SLICE.getKey());
        //endregion

        tag(CoreTags.Items.HEATABLE_FOODS)
                .add(SpectrumItems.LIZARD_MEAT.getKey())
                .add(TFCItems.FOOD.get(Food.MAIZE).key())
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).key())
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).key())
                .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BEANS.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.getKey())
                .addTag(CoreTags.Items.FOODS_COOKIE_DOUGH)
                .addTag(CoreTags.Items.FOODS_CAKE_BASE);
        for (CoreFoods.Spectrum foodType : CoreFoods.Spectrum.values())
        {
            tag(CoreTags.Items.HEATABLE_FOODS).add(CoreItems.SPECTRUM_FOODS.get(foodType).getKey());
        }

        tag(CoreTags.Items.BASIC_FOODS)
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_SCONE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_LUCKY_ROLL).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_HONEY_PASTRY).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_JARAMEL_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_SALTED_JARAMEL_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_ASHEN_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_WEEPING_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_WHISPY_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_PUFF_TART).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_JARAMEL_TRIFLE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_SALTED_JARAMEL_TRIFLE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_MONSTER_TRIFLE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_DEMON_TRIFLE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_MYCEYLON_APPLE_PIE).getKey())
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_MYCEYLON_PUMPKIN_PIE).getKey())
                //dynamic foods
                .add(CoreItems.SPECTRUM_FOODS.get(CoreFoods.Spectrum.RAW_TRIPLE_MEAT_POT_PIE).getKey())
                .add(SpectrumItems.BODACIOUS_BERRY_BAR.getKey())
                .add(SpectrumItems.TRIPLE_MEAT_POT_PIE.getKey())
                .add(SpectrumItems.TRIPLE_MEAT_POT_STEW.getKey())
                .add(SpectrumItems.DRAGONBONE_BROTH.getKey())
                .add(SpectrumItems.BAGNUN.getKey())
                .add(SpectrumItems.BANYASH.getKey())
                .add(SpectrumItems.BERLINER.getKey())
                .add(SpectrumItems.CHAUVE_SOURIS_AU_VIN.getKey())
                .add(SpectrumItems.CRAWFISH_COCKTAIL.getKey())
                .add(SpectrumItems.FISHCAKE.getKey())
                .add(SpectrumItems.HARE_ROAST.getKey())
                .add(SpectrumItems.MEATLOAF.getKey())
                .add(SpectrumItems.MEATLOAF_SANDWICH.getKey())
                .add(SpectrumItems.MELLOW_SHALLOT_SOUP.getKey())
                .add(SpectrumItems.PEACHES_FLAMBE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_ROLL.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_ROLL.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BRAISED_BEEF.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRUIT_BEIGNET.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_SANDWICH.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_GREEN.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_RED.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_YELLOW.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_CHEESECAKE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_CHEESECAKE_SLICE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_CHEESECAKE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_CHEESECAKE_SLICE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.CHOCOLATE_COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.DARK_COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.HONEY_COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.MILK_COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_COFFEE.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_MUSHROOMS.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_DUMPLINGS.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_DOUGH.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_CALAMARI.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_CHICKEN.getKey())
                .add(com.phantomwing.rusticdelight.item.ModItems.SPRING_ROLLS.getKey());
    }

    private void generateMisc()
    {
        this.tag(Tags.Items.HIDDEN_FROM_RECIPE_VIEWERS).add(CoreItems.ORES.get(CoreOres.ANTHRACITE).getKey());

        tag(Tags.Items.SANDS)
                .remove(getKey(Blocks.SAND.asItem()))
                .remove(getKey(Blocks.RED_SAND.asItem()));
    }

    private void generateMultiblock()
    {
        addMultiBlockOre(Ore.NATIVE_COPPER, List.of(Rock.ANDESITE, Rock.BASALT, Rock.RHYOLITE, Rock.DACITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.MALACHITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.DOLOMITE, Rock.MARBLE));
        addMultiBlockOre(Ore.TETRAHEDRITE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, Rock.PHYLLITE, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));

        addMultiBlockOre(CoreOres.GALENA, List.of(Rock.LIMESTONE, Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));

        addMultiBlockOre(Ore.NATIVE_GOLD, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE));
        addMultiBlockOre(Ore.NATIVE_SILVER, List.of(Rock.GRANITE, Rock.DIORITE, Rock.SCHIST, Rock.GNEISS, CoreRocks.PERIDOTITE, CoreRocks.KOMATIITE));

        addMultiBlockOre(Ore.CASSITERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.GARNIERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE));

        addMultiBlockOre(Ore.HEMATITE, List.of(Rock.ANDESITE, Rock.BASALT, Rock.RHYOLITE, Rock.DACITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.MAGNETITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));
        addMultiBlockOre(Ore.LIMONITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

        addMultiBlockOre(Ore.BISMUTHINITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE));
        addMultiBlockOre(Ore.SPHALERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE));

        addMultiBlockOre(Ore.LIGNITE, TFCBlocks.LIGNITE.get());
        addMultiBlockOre(Ore.BITUMINOUS_COAL, TFCBlocks.BITUMINOUS_COAL.get());
        addMultiBlockOre(CoreOres.ANTHRACITE, CoreBlocks.BASIC_ORES.get(CoreOres.ANTHRACITE).get());

        addMultiBlockOre(CoreOres.BAUXITE, CoreBlocks.BASIC_ORES.get(CoreOres.BAUXITE).get());
        addMultiBlockOre(CoreOres.METEORIC_IRON, CoreBlocks.BASIC_ORES.get(CoreOres.METEORIC_IRON).get());
        addMultiBlockOre(CoreOres.QUARTZ, CoreBlocks.BASIC_ORES.get(CoreOres.QUARTZ).get());

        addMultiBlockOre(Ore.SULFUR, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, Rock.PHYLLITE, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));
        addMultiBlockOre(Ore.SALTPETER, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));
        addMultiBlockOre(Ore.SYLVITE, List.of(Rock.CHERT, Rock.CLAYSTONE, Rock.SHALE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE));
        addMultiBlockOre(Ore.BORAX, List.of(Rock.CHERT, Rock.CLAYSTONE, Rock.SHALE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE));
        addMultiBlockOre(Ore.HALITE, TFCBlocks.HALITE.get());

        addMultiBlockOre(Ore.CINNABAR, List.of(Rock.GNEISS, Rock.SCHIST, Rock.PHYLLITE, Rock.QUARTZITE, CoreRocks.SERPENTINE, CoreRocks.BLUESCHIST));
        addMultiBlockOre(Ore.CRYOLITE, List.of(Rock.GRANITE, Rock.DIORITE, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE));
        addMultiBlockOre(Ore.GRAPHITE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));

        addMultiBlockOre(Ore.GYPSUM, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

        addMultiBlockOre(Ore.DIAMOND, List.of(Rock.GABBRO));
        addMultiBlockOre(Ore.AMETHYST, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE, Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE));
        addMultiBlockOre(Ore.TOPAZ, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, CoreRocks.SERPENTINE, Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.PYRITE, List.of(Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.EMERALD, List.of(Rock.GRANITE, Rock.GABBRO, Rock.DIORITE, CoreRocks.PERIDOTITE));
        addMultiBlockOre(Ore.RUBY, List.of(Rock.GNEISS, Rock.SCHIST));
        addMultiBlockOre(Ore.SAPPHIRE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, CoreRocks.SERPENTINE, Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(Ore.LAPIS_LAZULI, List.of(Rock.LIMESTONE, Rock.MARBLE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE));
        addMultiBlockOre(Ore.OPAL, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

    }

    //region Methods
    protected void addMultiBlockOre(CoreOres ore, Block block)
    {
        this.tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(block));
    }

    protected void addMultiBlockOre(Ore ore, Block block)
    {
        this.tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(block));
    }

    protected void addMultiBlockOre(CoreOres ore, List<RegistryRock> rocks)
    {

        for (RegistryRock rock : rocks)
        {
            if (rock instanceof CoreRocks)
            {
                if (ore.isGraded())
                {
                    this.tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    this.tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rock).get(ore).get()));
                }
            }
            if (rock instanceof Rock)
            {
                if (ore.isGraded())
                {
                    this.tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    this.tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.ORES.get(rock).get(ore)));
                }
            }
        }
    }

    protected void addMultiBlockOre(Ore ore, List<RegistryRock> rocks)
    {

        for (RegistryRock rock : rocks)
        {
            if (rock instanceof CoreRocks)
            {
                if (ore.isGraded())
                {
                    this.tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    this.tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_TFC_ORES.get(rock).get(ore).get()));
                }
            }
            if (rock instanceof Rock)
            {
                if (ore.isGraded())
                {
                    this.tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(TFCBlocks.GRADED_ORES.get(rock).get(ore).get(Ore.Grade.RICH).get()));
                }
                else
                {
                    this.tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(TFCBlocks.ORES.get(rock).get(ore).get()));
                }
            }
        }
    }

    protected void add(Map<?, DeferredHolder<Block, Block>> map, List<TagKey<Item>> tags)
    {
        for (DeferredHolder<Block, ?> block : map.values())
        {
            for (TagKey<Item> tag : tags)
            {
                this.tag(tag).add(getKey(block));
            }
        }
    }

    protected ResourceKey<Item> getKey(DeferredHolder<Block, ? extends Block> block)
    {
        return block.get().asItem().builtInRegistryHolder().key();
    }

    protected ResourceKey<Item> getKey(Block block)
    {
        return block.asItem().builtInRegistryHolder().key();
    }

    protected ResourceKey<Item> getKey(Item item)
    {
        return item.builtInRegistryHolder().key();
    }

    private <T1 extends RegistryRock, T2> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        DeferredHolder<Block, Block> block = map.get(rock).get(ore);
        this.tag(Tags.Items.ORES).add(getKey(block));
    }

    private <T1 extends RegistryRock, T2, T3 extends CoreOres.Grade> void addGradedOreTags(Map<T1, Map<T2, Map<T3, DeferredHolder<Block, Block>>>> map, T2 ore, T1 rock)
    {

        for (CoreOres.Grade grade : CoreOres.Grade.values())
        {
            DeferredHolder<Block, Block> block = map.get(rock).get(ore).get(grade);
            this.tag(Tags.Items.ORES).add(getKey(block));
        }
    }
    //endregion
}
