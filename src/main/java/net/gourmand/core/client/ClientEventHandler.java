package net.gourmand.core.client;

import net.dries007.tfc.client.IGhostBlockHandler;
import net.dries007.tfc.client.TFCColors;
import net.dries007.tfc.client.extensions.FluidRendererExtension;
import net.dries007.tfc.client.model.ContainedFluidModel;
import net.dries007.tfc.client.render.blockentity.LoomBlockEntityRenderer;
import net.dries007.tfc.client.render.blockentity.PlacedItemBlockEntityRenderer;
import net.dries007.tfc.client.render.blockentity.SluiceBlockEntityRenderer;
import net.dries007.tfc.client.render.blockentity.ToolRackBlockEntityRenderer;
import net.dries007.tfc.common.blocks.OreDeposit;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.component.TFCComponents;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlockEntities;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.CoreKeyBindings;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.model.DynamicFluidContainerModel;
import net.neoforged.neoforge.fluids.FluidType;

import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static net.dries007.tfc.client.ClientEventHandler.*;
import static net.dries007.tfc.common.blocks.wood.Wood.BlockType.*;

public class ClientEventHandler
{
    private static final ResourceLocation SEALED = Helpers.identifier("sealed");

    public static void init(IEventBus modEventBus, ModContainer modContainer)
    {
        modEventBus.addListener(ClientEventHandler::registerColorHandlerBlocks);
        modEventBus.addListener(ClientEventHandler::clientSetup);
        modEventBus.addListener(ClientEventHandler::registerColorHandlerItems);
        modEventBus.addListener(ClientEventHandler::registerEntityRenderers);
        modEventBus.addListener(ClientEventHandler::registerExtensions);
        modEventBus.addListener(ClientEventHandler::registerKeyBindings);
        modEventBus.addListener(ClientEventHandler::registerSpecialModels);
    }

    private static void registerExtensions(RegisterClientExtensionsEvent event)
    {
        CoreFluids.METALS.forEach((metal, holder) ->
        {
            if (!metal.hasOtherFluid())
            {
                registerMoltenFluid(event, metal.getColor(), holder.getType());
            }
        });

        event.registerFluidType(new FluidRendererExtension(TFCFluids.ALPHA_MASK | 0xD4FBFB, MOLTEN_STILL, MOLTEN_FLOW, null, null), CoreFluids.CLEAR_GLASS.getType());
        CoreFluids.COLORED_GLASS.forEach((color, holder) -> registerMoltenFluid(event, color.getTextureDiffuseColor(), holder.getType()));

        for (CoreSimpleFluids fluid : CoreSimpleFluids.values())
        {
            registerWaterFluid(event, fluid.getColor(), CoreFluids.SIMPLE_FLUIDS.get(fluid).getType());
        }
    }

    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(CoreBlockEntities.LOOM.get(), ctx -> new LoomBlockEntityRenderer());
        event.registerBlockEntityRenderer(CoreBlockEntities.SLUICE.get(), ctx -> new SluiceBlockEntityRenderer());
        event.registerBlockEntityRenderer(CoreBlockEntities.TOOL_RACK.get(), ctx -> new ToolRackBlockEntityRenderer());
        event.registerBlockEntityRenderer(CoreBlockEntities.SHELF.get(), ctx -> new PlacedItemBlockEntityRenderer<>());
    }

    public static void registerKeyBindings(RegisterKeyMappingsEvent event)
    {
        event.register(CoreKeyBindings.OPEN_MODPACK_GUIDE);
        event.register(CoreKeyBindings.OPEN_TFC_GUIDE);
    }

    @SuppressWarnings("deprecation")
    public static void clientSetup(FMLClientSetupEvent event)
    {

        final RenderType solid = RenderType.solid();
        final RenderType cutout = RenderType.cutout();
        final RenderType cutoutMipped = RenderType.cutoutMipped();
        final RenderType translucent = RenderType.translucent();
        final Predicate<RenderType> ghostBlock = rt -> rt == cutoutMipped || rt == Sheets.translucentCullBlockSheet();

        CoreBlocks.METALS.values().forEach(map -> map.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout)));

        CoreBlocks.CROPS.values().forEach(reg ->
        {
            if (reg.get() instanceof IGhostBlockHandler)
            {
                ItemBlockRenderTypes.setRenderLayer(reg.get(), ghostBlock);
            }
            else
            {
                ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout);
            }
        });

        CoreBlocks.DEAD_CROPS.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout));

        CoreBlocks.DEAD_CROPS.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout));
        CoreBlocks.WILD_CROPS.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout));

        CoreBlocks.SPREADING_BUSHES.values().forEach(bush -> ItemBlockRenderTypes.setRenderLayer(bush.get(), cutoutMipped));
        CoreBlocks.SPREADING_CANES.values().forEach(bush -> ItemBlockRenderTypes.setRenderLayer(bush.get(), cutoutMipped));
        CoreBlocks.STATIONARY_BUSHES.values().forEach(bush -> ItemBlockRenderTypes.setRenderLayer(bush.get(), cutoutMipped));
        CoreBlocks.FRUIT_TREE_LEAVES.values().forEach(leaves -> ItemBlockRenderTypes.setRenderLayer(leaves.get(), cutoutMipped));
        CoreBlocks.FRUIT_TREE_SAPLINGS.values().forEach(leaves -> ItemBlockRenderTypes.setRenderLayer(leaves.get(), cutout));
        CoreBlocks.FRUIT_TREE_POTTED_SAPLINGS.values().forEach(leaves -> ItemBlockRenderTypes.setRenderLayer(leaves.get(), cutout));

        CoreBlocks.ORES.values().forEach(map ->
                map.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout))
        );
        CoreBlocks.GRADED_ORES.values().forEach(map ->
                map.values().forEach(inner -> inner.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout)))
        );

        CoreBlocks.CUSTOM_ROCK_ORES.values().forEach(map ->
                map.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout))
        );
        CoreBlocks.CUSTOM_ROCK_GRADED_ORES.values().forEach(map ->
                map.values().forEach(inner -> inner.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout))));

        CoreBlocks.CUSTOM_ROCK_TFC_ORES.values().forEach(map ->
                map.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout))
        );

        CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES.values().forEach(map ->
                map.values().forEach(inner -> inner.values().forEach(reg -> ItemBlockRenderTypes.setRenderLayer(reg.get(), cutout)))
        );

        CoreBlocks.DEEPER_DOWN_WOODS.values().forEach(map ->
        {
            ItemBlockRenderTypes.setRenderLayer(map.get(SCRIBING_TABLE).get(), cutout);
            ItemBlockRenderTypes.setRenderLayer(map.get(SEWING_TABLE).get(), cutout);
        });

        for (CoreRocks rock : CoreRocks.values())
        {
            for (Rock.BlockType type : Rock.BlockType.values())
            {
                if (makeMossyVariantCutout(type, rock))
                {
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.ROCK_BLOCKS.get(rock).get(type).get(), cutoutMipped);
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.ROCK_DECORATIONS.get(rock).get(type).slab().get(), cutoutMipped);
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.ROCK_DECORATIONS.get(rock).get(type).stair().get(), cutoutMipped);
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.ROCK_DECORATIONS.get(rock).get(type).wall().get(), cutoutMipped);
                }
            }

            if (rock.hasOres())
            {
                for (OreDeposit ore : OreDeposit.values())
                {
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.ORE_DEPOSITS.get(rock).get(ore).get(), cutoutMipped);
                }
            }
        }

        for (CoreGemstones gemType : CoreGemstones.values())
        {
            for (CoreGemstones.GemstoneBlocks blockType : CoreGemstones.GemstoneBlocks.values())
            {
                if (blockType.isCluster())
                {
                    ItemBlockRenderTypes.setRenderLayer(CoreBlocks.GEMSTONE_BLOCKS.get(gemType).get(blockType).get(), cutoutMipped);
                }
            }
        }

        ItemBlockRenderTypes.setRenderLayer(CoreBlocks.CLEAR_LEAD_GLASS.get(), translucent);
        ItemBlockRenderTypes.setRenderLayer(CoreBlocks.CLEAR_LEAD_GLASS_PANE.get(), translucent);
        for (DyeColor color : DyeColor.values())
        {
            ItemBlockRenderTypes.setRenderLayer(CoreBlocks.COLOURED_LEAD_GLASS.get(color).get(), translucent);
            ItemBlockRenderTypes.setRenderLayer(CoreBlocks.COLOURED_LEAD_GLASS_PANE.get(color).get(), translucent);
        }

        for (SpectrumWood wood : SpectrumWood.values())
        {
            ItemBlockRenderTypes.setRenderLayer(CoreBlocks.DEEPER_DOWN_WOODS.get(wood).get(SAPLING).get(), cutoutMipped);
            ItemBlockRenderTypes.setRenderLayer(CoreBlocks.DEEPER_DOWN_WOODS.get(wood).get(BARREL).get(), cutoutMipped);

            registerSealedProperty(CoreBlocks.DEEPER_DOWN_WOODS.get(wood).get(BARREL).get(), TFCComponents.CONTENTS);
        }

        for (CoreClay clayType : CoreClay.values())
        {
            registerSealedProperty(CoreBlocks.CERAMIC_BLOCKS.get(clayType).get(CoreClay.BlockType.LARGE_VESSEL).get(), TFCComponents.CONTENTS);
        }
    }

    public static void registerColorHandlerBlocks(RegisterColorHandlersEvent.Block event)
    {

        final BlockColor grassColor = (state, level, pos, tintIndex) -> TFCColors.getGrassColor(pos, tintIndex);

        CoreBlocks.WILD_CROPS.forEach((crop, reg) -> event.register(grassColor, reg.get()));

        for (DyeColor color : DyeColor.values())
        {
            final BlockColor glassColor = (state, level, pos, tintIndex) -> color.getTextureDiffuseColor();
            event.register(glassColor, CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get());
        }

        final BlockColor clearGlassColor = (state, level, pos, tintIndex) -> 14611449;
        event.register(clearGlassColor, CoreBlocks.CLEAR_MOLTEN_GLASS.get());
    }

    private static void registerColorHandlerItems(RegisterColorHandlersEvent.Item event)
    {

        final ItemColor grassColor = (stack, tintIndex) -> TFCColors.getGrassColor(null, tintIndex);

        CoreBlocks.WILD_CROPS.values().forEach((block) -> event.register(grassColor, block.get().asItem()));

        for (CoreClay clay : CoreClay.values())
        {
            event.register(ContainedFluidModel.COLOR, CoreItems.CERAMICS.get(clay).get(CoreClay.ItemType.JUG).get());
        }

        event.register(ContainedFluidModel.COLOR, CoreItems.GLASS_MOLD.get(), CoreItems.GLASS_PANE_MOLD.get(), CoreItems.WROUGHT_IRON_BUCKET.get());

        for (Metal.ItemType itemType : Metal.ItemType.values())
        {
            if (itemType.hasMold() && itemType != Metal.ItemType.INGOT)
            {
                event.register(ContainedFluidModel.COLOR, CoreItems.FIRE_MOLDS.get(itemType).get());
            }
        }

        // buckets
        CoreFluids.METALS.forEach((metal, holder) ->
        {
            event.register(new DynamicFluidContainerModel.Colors(), holder.getSource().getBucket());
        });

        event.register(new DynamicFluidContainerModel.Colors(), CoreFluids.CLEAR_GLASS.getSource().getBucket());
        CoreFluids.COLORED_GLASS.forEach((color, holder) ->
        {
            event.register(new DynamicFluidContainerModel.Colors(), holder.getSource().getBucket());
        });

        for (CoreSimpleFluids fluid : CoreSimpleFluids.values())
        {
            event.register(new DynamicFluidContainerModel.Colors(), CoreFluids.SIMPLE_FLUIDS.get(fluid).getSource().getBucket());
        }
    }

    public static void registerSpecialModels(ModelEvent.RegisterAdditional event)
    {
        for (OreDeposit ore : OreDeposit.values())
        {
            for (CoreRocks rock : CoreRocks.values())
            {
                if (rock.hasOres())
                {
                    String oreId = ore.name().toLowerCase(Locale.ROOT);
                    String rockId = rock.getSerializedName();

                    event.register(ModelResourceLocation.standalone(AncientGroundCore.location("item/pan/%s/%s_full".formatted(oreId, rockId))));
                    event.register(ModelResourceLocation.standalone(AncientGroundCore.location("item/pan/%s/%s_half".formatted(oreId, rockId))));
                }
            }
        }
    }

    private static boolean makeMossyVariantCutout(Rock.BlockType type, CoreRocks rock)
    {
        if (type == Rock.BlockType.MOSSY_BRICKS)
        {
            return (rock != CoreRocks.ARGILLITE) || !(rock.hasVariants());
        }
        if (type == Rock.BlockType.MOSSY_COBBLE)
        {
            return (rock == CoreRocks.BLACKSLAG) || (rock == CoreRocks.NEPHELINITE);
        }
        return false;
    }

    private static <T> void registerSealedProperty(ItemLike item, Supplier<? extends DataComponentType<T>> type)
    {
        registerSealedProperty(item, type, t -> true);
    }

    private static <T> void registerSealedProperty(ItemLike item, Supplier<? extends DataComponentType<T>> type, Predicate<T> predicate)
    {
        ItemProperties.register(item.asItem(), SEALED, (stack, level, entity, unused) -> stack.has(type) && predicate.test(stack.get(type)) ? 1.0f : 0f);
    }

    private static void registerMoltenFluid(RegisterClientExtensionsEvent event, int colour, FluidType fluidType)
    {
        event.registerFluidType(new FluidRendererExtension(TFCFluids.ALPHA_MASK | colour, MOLTEN_STILL, MOLTEN_FLOW, null, null), fluidType);
    }

    private static void registerWaterFluid(RegisterClientExtensionsEvent event, int colour, FluidType fluidType)
    {
        event.registerFluidType(new FluidRendererExtension(TFCFluids.ALPHA_MASK | colour, WATER_STILL, WATER_FLOW, null, null), fluidType);
    }
}
