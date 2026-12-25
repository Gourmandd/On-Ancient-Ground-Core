package net.gourmand.core.util.modData;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.violetmoon.quark.base.Quark;
import org.violetmoon.quark.content.building.module.IndustrialPaletteModule;
import org.violetmoon.quark.content.building.module.MidoriModule;
import org.violetmoon.quark.content.building.module.MoreStoneVariantsModule;
import org.violetmoon.quark.content.world.module.NewStoneTypesModule;

public class QuarkData {
    public static class References
    {
        public static class Blocks
        {
            // is quark really built on duct tape and dreams?
            public static final Block LIMESTONE_STONE_BRICKS = MoreStoneVariantsModule.blocks.get(15);
            public static final Block JASPER_STONE_BRICKS = MoreStoneVariantsModule.blocks.get(18);
            public static final Block SHALE_STONE_BRICKS = MoreStoneVariantsModule.blocks.get(21);

            public static final Block LIMESTONE = NewStoneTypesModule.limestoneBlock;
            public static final Block JASPER = NewStoneTypesModule.jasperBlock;
            public static final Block SHALE = NewStoneTypesModule.shaleBlock;

            public static final Block MIDORI_BLOCK = MidoriModule.blocks.getFirst();

            public static final ResourceLocation LIMESTONE_LOCATION = Quark.asResource("limestone");
            public static final ResourceLocation JASPER_LOCATION = Quark.asResource("jasper");
            public static final ResourceLocation SHALE_LOCATION = Quark.asResource("shale");

            public static final Block IRON_LADDER = IndustrialPaletteModule.blocks.get(3);
        }
    }
}
