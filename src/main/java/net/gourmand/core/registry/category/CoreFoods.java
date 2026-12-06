package net.gourmand.core.registry.category;

import com.mrh0.createaddition.index.CABlocks;
import com.phantomwing.rusticdelight.item.ModItems;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.gourmand.core.registry.CoreItems;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.function.Supplier;

import static de.dafuqs.spectrum.registries.SpectrumItems.*;
import static vectorwing.farmersdelight.common.registry.ModItems.HONEY_COOKIE;
import static vectorwing.farmersdelight.common.registry.ModItems.SWEET_BERRY_COOKIE;

public class CoreFoods
{
    public enum General implements StringRepresentable, BakedGood
    {
        BRIE,
        RAW_PASTA_DOUGH,
        AMARANTH_FLOUR,

        MYCEYLON_COOKIE_DOUGH(MYCEYLON_COOKIE::toStack),
        SWEET_BERRY_COOKIE_DOUGH(()-> SWEET_BERRY_COOKIE.get().getDefaultInstance()),
        HONEY_COOKIE_DOUGH(()-> HONEY_COOKIE.get().getDefaultInstance()),
        SYRUP_COOKIE_DOUGH(ModItems.SYRUP_COOKIE::toStack),
        CHERRY_BLOSSOM_COOKIE_DOUGH(ModItems.CHERRY_BLOSSOM_COOKIE::toStack),
        COFFEE_COOKIE_DOUGH(ModItems.COFFEE_COOKIE::toStack),

        HONEY_CAKE_BASE(CABlocks.HONEY_CAKE::asStack),
        CHOCOLATE_CAKE_BASE(CABlocks.CHOCOLATE_CAKE::asStack),
        CAKE_BASE(()-> TFCBlocks.CAKE.asItem().getDefaultInstance());

        private final String serializedName;
        private final Supplier<ItemStack> bakedItem; //ItemStack.EMPTY if cannot be baked

        General()
        {
            this(()-> ItemStack.EMPTY);
        }

        General(Supplier<ItemStack> item)
        {
            serializedName = name().toLowerCase(Locale.ROOT);
            bakedItem = item;
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }

        @Override
        public boolean isBakedGood()
        {
            return !bakedItem.get().equals(ItemStack.EMPTY);
        }

        @Override
        public ItemStack getBakedGood()
        {
            return bakedItem.get();
        }

        @Override
        public ItemStack getRawGood()
        {
            return CoreItems.FOODS.get(this).get().getDefaultInstance();
        }
    }

    public enum Spectrum implements StringRepresentable, BakedGood
    {
        RAW_JARAMEL_TRIFLE(JARAMEL_TRIFLE::toStack),
        RAW_SALTED_JARAMEL_TRIFLE(SALTED_JARAMEL_TRIFLE::toStack),
        RAW_DEMON_TRIFLE(DEMON_TRIFLE::toStack),
        RAW_MONSTER_TRIFLE(MONSTER_TRIFLE::toStack),

        RAW_SCONE(SCONE::toStack),
        RAW_LUCKY_ROLL(LUCKY_ROLL::toStack),
        RAW_HONEY_PASTRY(HONEY_PASTRY::toStack),
        RAW_CREAM_PASTRY(CREAM_PASTRY::toStack),
        RAW_TRIPLE_MEAT_POT_PIE(TRIPLE_MEAT_POT_PIE::toStack),
        RAW_RABBIT_CREAM_PIE(RABBIT_CREAM_PIE::toStack),
        RAW_MYCEYLON_PUMPKIN_PIE(MYCEYLON_PUMPKIN_PIE::toStack),
        RAW_MYCEYLON_APPLE_PIE(MYCEYLON_APPLE_PIE::toStack),

        RAW_JARAMEL_TART(JARAMEL_TART::toStack),
        RAW_SALTED_JARAMEL_TART(SALTED_JARAMEL_TART::toStack),
        RAW_ASHEN_TART(ASHEN_TART::toStack),
        RAW_WEEPING_TART(WEEPING_TART::toStack),
        RAW_WHISPY_TART(WHISPY_TART::toStack),
        RAW_PUFF_TART(PUFF_TART::toStack);

        private final String serializedName;
        private final Supplier<ItemStack> bakedItem; //ItemStack.EMPTY if cannot be baked

        Spectrum()
        {
            this(()-> ItemStack.EMPTY);
        }

        Spectrum(Supplier<ItemStack> item)
        {
            serializedName = name().toLowerCase(Locale.ROOT);
            bakedItem = item;
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }

        @Override
        public boolean isBakedGood()
        {
            return !bakedItem.get().equals(ItemStack.EMPTY);
        }

        @Override
        public ItemStack getBakedGood()
        {
            return bakedItem.get();
        }

        @Override
        public ItemStack getRawGood()
        {
            return CoreItems.SPECTRUM_FOODS.get(this).get().getDefaultInstance();
        }
    }

    public interface BakedGood
    {
        boolean isBakedGood();

        ItemStack getBakedGood();

        ItemStack getRawGood();
    }
}