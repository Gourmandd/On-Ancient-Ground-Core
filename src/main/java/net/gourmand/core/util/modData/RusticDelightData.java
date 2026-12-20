package net.gourmand.core.util.modData;

import com.phantomwing.rusticdelight.item.ModItems;
import net.gourmand.core.util.CoreHelpers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.function.Supplier;

public class RusticDelightData
{
    public enum Meals implements StringRepresentable
    {
        //cheesecake
        SYRUP_CHEESECAKE(ModItems.SYRUP_CHEESECAKE, true),
        CHERRY_BLOSSOM_CHEESECAKE(ModItems.CHERRY_BLOSSOM_CHEESECAKE, true),

        SWEET_SALAD(ModItems.SWEET_SALAD, true),
        BELL_PEPPER_PASTA(ModItems.BELL_PEPPER_PASTA, true),
        FRIED_CHICKEN(ModItems.FRIED_CHICKEN, true),
        FRIED_CALAMARI(ModItems.FRIED_CALAMARI, true),
        FRIED_MUSHROOMS(ModItems.FRIED_MUSHROOMS, true),
        COFFEE_BRAISED_BEEF(ModItems.COFFEE_BRAISED_BEEF, true),

        //feast blocks
        PANCAKES(ModItems.PANCAKES, true),
        CHOCOLATE_PANCAKES(ModItems.CHOCOLATE_PANCAKES, true),
        CHERRY_BLOSSOM_PANCAKES(ModItems.CHERRY_BLOSSOM_PANCAKES, true),
        VEGETABLE_PANCAKES(ModItems.VEGETABLE_PANCAKES, true),
        PUMPKIN_PANCAKES(ModItems.PUMPKIN_PANCAKES, true),
        RICE_ROLL_ROYAL(ModItems.RICE_ROLL_ROYALE, true);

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
