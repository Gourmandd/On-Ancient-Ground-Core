package net.gourmand.core.util.modData;

import net.gourmand.core.util.CoreHelpers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.Locale;
import java.util.function.Supplier;

public class FarmersDelightData
{
    public enum Meals implements StringRepresentable
    {
        TOMATO_SAUCE(ModItems.TOMATO_SAUCE, true),
        COOKED_RICE(ModItems.COOKED_RICE, true),

        FRIED_RICE(ModItems.FRIED_RICE, true),
        VEGETABLE_NOODLES(ModItems.VEGETABLE_NOODLES, true),
        MUSHROOM_RICE(ModItems.MUSHROOM_RICE, true),
        GRILLED_SALMON(ModItems.GRILLED_SALMON, true),
        SQUID_INK_PASTA(ModItems.SQUID_INK_PASTA, true),
        RATATOUILLE(ModItems.RATATOUILLE, true),
        STEAK_AND_POTATOES(ModItems.STEAK_AND_POTATOES, true),
        ROASTED_MUTTON_CHOPS(ModItems.ROASTED_MUTTON_CHOPS, true),
        BACON_AND_EGGS(ModItems.BACON_AND_EGGS, true),
        PASTA_WITH_MEATBALLS(ModItems.PASTA_WITH_MEATBALLS, true),
        PASTA_WITH_MUTTON_CHOP(ModItems.PASTA_WITH_MUTTON_CHOP, true),

        DOG_FOOD(ModItems.DOG_FOOD, true),

        BONE_BROTH(ModItems.BONE_BROTH, true),
        FISH_STEW(ModItems.FISH_STEW, true),
        BEEF_STEW(ModItems.BEEF_STEW, true),
        BAKED_COD_STEW(ModItems.BAKED_COD_STEW, true),
        NOODLE_SOUP(ModItems.NOODLE_SOUP, true),
        CHICKEN_SOUP(ModItems.CHICKEN_SOUP, true),
        PUMPKIN_SOUP(ModItems.PUMPKIN_SOUP, true),
        VEGETABLE_SOUP(ModItems.VEGETABLE_SOUP, true),

        //feast full block
        STUFFED_PUMPKIN_BLOCK(ModItems.STUFFED_PUMPKIN_BLOCK, true),
        HONEY_GLAZED_HAM_BLOCK(ModItems.HONEY_GLAZED_HAM_BLOCK, true),
        SHEPHERDS_PIE_BLOCK(ModItems.SHEPHERDS_PIE_BLOCK, true),
        RICE_ROLL_MEDLEY_BLOCK(ModItems.RICE_ROLL_MEDLEY_BLOCK, true),
        ROAST_CHICKEN_BLOCK(ModItems.ROAST_CHICKEN_BLOCK, true),
        GLEAMING_SALAD_BLOCK(ModItems.GLEAMING_SALAD_BLOCK, true),

        //feast item
        STUFFED_PUMPKIN(ModItems.STUFFED_PUMPKIN, true),
        HONEY_GLAZED_HAM(ModItems.HONEY_GLAZED_HAM, true),
        SHEPHERDS_PIE(ModItems.SHEPHERDS_PIE, true),
        ROAST_CHICKEN(ModItems.ROAST_CHICKEN, true),
        GLEAMING_SALAD(ModItems.GLEAMING_SALAD, true);

        private final Supplier<Item> item;
        private final String serializedName;
        private final boolean isUpright;

        Meals(Supplier<Item> item)
        {
            this(item, false);
        }

        Meals(Supplier<Item> item, boolean isUpright)
        {
            this.item = item;
            this.serializedName = name().toLowerCase(Locale.ROOT);
            this.isUpright = isUpright;
        }

        public boolean isUpright()
        {
            return isUpright;
        }

        public Item getItem()
        {
            return item.get();
        }

        public ResourceKey<Item> getKey()
        {
            return CoreHelpers.getItemKey(getItem());
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }
    }

    public enum Foods implements StringRepresentable
    {
        MILK_BOTTLE(ModItems.MILK_BOTTLE, true);

        private final Supplier<Item> item;
        private final String serializedName;
        private final boolean isUpright;

        Foods(Supplier<Item> item)
        {
            this(item, false);
        }

        Foods(Supplier<Item> item, boolean isUpright)
        {
            this.item = item;
            this.serializedName = name().toLowerCase(Locale.ROOT);
            this.isUpright = isUpright;
        }

        public Item getItem()
        {
            return item.get();
        }

        public ResourceKey<Item> getKey()
        {
            return CoreHelpers.getItemKey(getItem());
        }

        public boolean isUpright()
        {
            return isUpright;
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }
    }
}
