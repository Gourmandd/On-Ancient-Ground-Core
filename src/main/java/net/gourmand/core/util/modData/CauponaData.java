package net.gourmand.core.util.modData;

import com.eerussianguy.firmalife.common.items.FLItems;
import com.teammoeg.caupona.CPMain;
import com.teammoeg.caupona.CPTags;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.registry.category.CoreTags;
import net.gourmand.core.util.CoreHelpers;
import net.minecraft.core.Holder;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

import static net.gourmand.core.util.CoreHelpers.notRotten;

public class CauponaData
{
    public enum Aspic implements StringRepresentable
    {
        NETTLE_SOUP,
        MUSHROOM_SOUP,
        BISQUE,
        BORSCHT,
        STOCK,
        SEAWEED_SOUP,
        STRACCIATELLA,
        VEGETABLE_SOUP,
        EGG_DROP_SOUP,
        FISH_SOUP,
        GOULASH,
        MEAT_SOUP,
        POULTRY_SOUP,
        PUMPKIN_SOUP;

        private final String serializedName;

        Aspic()
        {
            serializedName = name().toLowerCase(Locale.ROOT);
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }

        public Holder.Reference<Item> getAspicItem()
        {
            return CoreHelpers.getItemReference(CPMain.MODID, getSerializedName() + "_aspic");
        }

        public Holder.Reference<Fluid> getAspicFluid()
        {
            return CoreHelpers.getFluidReference(CPMain.MODID, getSerializedName());
        }
    }

    public enum Soup implements StringRepresentable
    {
        ACQUACOTTA(SoupBase.STOCK, List.of(Ingredients.BREAD, Ingredients.BREAD, Ingredients.BREAD, Ingredients.VEGETABLES)),
        BISQUE(SoupBase.STOCK, List.of(Ingredients.CRUSTACEANS, Ingredients.CRUSTACEANS, Ingredients.CRUSTACEANS, Ingredients.VEGETABLES)),
        BORSCHT(SoupBase.STOCK, List.of(Ingredients.BEET, Ingredients.BEET, Ingredients.BEET, Ingredients.VEGETABLES)),
        BORSCHT_CREAM(SoupBase.SCALDED_MILK, List.of(Ingredients.BEET, Ingredients.BEET, Ingredients.BEET, Ingredients.VEGETABLES)),
        CONGEE(SoupBase.STOCK, List.of(Ingredients.RICE, Ingredients.RICE, Ingredients.RICE, Ingredients.VEGETABLES)),
        CREAM_OF_MEAT_SOUP(SoupBase.SCALDED_MILK, List.of(Ingredients.RED_MEAT, Ingredients.RED_MEAT, Ingredients.RED_MEAT, Ingredients.VEGETABLES)),
        CREAM_OF_MUSHROOM_SOUP(SoupBase.SCALDED_MILK, List.of(Ingredients.EDIBLE_MUSHROOMS, Ingredients.EDIBLE_MUSHROOMS, Ingredients.EDIBLE_MUSHROOMS, Ingredients.VEGETABLES)),
        CUSTARD(SoupBase.SCALDED_MILK, List.of(Ingredients.EGG, Ingredients.EGG , Ingredients.EGG, Ingredients.EGG, Ingredients.SWEETENERS), false),
        EGG_DROP_SOUP(SoupBase.STOCK, List.of(Ingredients.EGG, Ingredients.EGG, Ingredients.EGG, Ingredients.VEGETABLES)),
        EGG_TONGSUI(SoupBase.NAIL_SOUP, List.of(Ingredients.EGG, Ingredients.EGG, Ingredients.EGG, Ingredients.SWEETENERS, Ingredients.SWEETENERS), false),
        FISH_CHOWDER(SoupBase.SCALDED_MILK, List.of(Ingredients.FISH, Ingredients.FISH, Ingredients.FISH, Ingredients.VEGETABLES)),
        FISH_SOUP(SoupBase.STOCK, List.of(Ingredients.FISH, Ingredients.FISH, Ingredients.FISH, Ingredients.VEGETABLES)),
        FRICASSEE(SoupBase.STOCK, List.of(Ingredients.FOWL, Ingredients.FOWL, Ingredients.FOWL, Ingredients.VEGETABLES)),
        GOJI_TONGSUI(SoupBase.STOCK, List.of(Ingredients.WOLFBERRIES, Ingredients.WOLFBERRIES, Ingredients.SWEETENERS, Ingredients.SWEETENERS, Ingredients.SWEETENERS), false),
        GOULASH(SoupBase.STOCK, List.of(Ingredients.BEEF, Ingredients.BEEF, Ingredients.BEEF, Ingredients.VEGETABLES)),
        GRUEL(SoupBase.NAIL_SOUP, List.of(Ingredients.FLOUR, Ingredients.FLOUR, Ingredients.FLOUR, Ingredients.FLOUR, Ingredients.SWEETENERS), false),
        MEAT_SOUP(SoupBase.STOCK, List.of(Ingredients.RED_MEAT, Ingredients.RED_MEAT, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        MUSHROOM_SOUP(SoupBase.STOCK, List.of(Ingredients.EDIBLE_MUSHROOMS, Ingredients.EDIBLE_MUSHROOMS, Ingredients.EDIBLE_MUSHROOMS, Ingredients.VEGETABLES)),
        //NETTLE_SOUP,
        OKROSHKA(SoupBase.STOCK, List.of(Ingredients.ICE_SHAVINGS, Ingredients.RED_MEAT, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        PORRIDGE(SoupBase.SCALDED_MILK, List.of(Ingredients.FRUIT, Ingredients.GRAIN, Ingredients.GRAIN, Ingredients.GRAIN, Ingredients.SWEETENERS), false),
        POULTRY_SOUP(SoupBase.STOCK, List.of(Ingredients.FOWL, Ingredients.FOWL, Ingredients.FOWL, Ingredients.VEGETABLES)),
        PUMPKIN_SOUP(SoupBase.STOCK, List.of(Ingredients.PUMPKIN, Ingredients.PUMPKIN, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        PUMPKIN_SOUP_CREAM(SoupBase.SCALDED_MILK, List.of(Ingredients.PUMPKIN, Ingredients.PUMPKIN, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        RICE_PUDDING(SoupBase.SCALDED_MILK, List.of(Ingredients.RICE, Ingredients.RICE, Ingredients.RICE, Ingredients.SWEETENERS, Ingredients.SWEETENERS), false),
        SEAWEED_SOUP(SoupBase.STOCK, List.of(Ingredients.SEAWEED, Ingredients.SEAWEED, Ingredients.SEAWEED, Ingredients.VEGETABLES)),
        STRACCIATELLA(SoupBase.STOCK, List.of(Ingredients.EGG, Ingredients.EGG, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        UKHA(SoupBase.NAIL_SOUP, List.of(Ingredients.FISH, Ingredients.ROOT_VEGETABLES, Ingredients.ROOT_VEGETABLES, Ingredients.VEGETABLES)),
        VEGETABLE_CHOWDER(SoupBase.SCALDED_MILK, List.of(Ingredients.ROOT_VEGETABLES, Ingredients.VEGETABLES, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        VEGETABLE_SOUP(SoupBase.STOCK, List.of(Ingredients.ROOT_VEGETABLES, Ingredients.VEGETABLES, Ingredients.VEGETABLES, Ingredients.VEGETABLES)),
        WALNUT_SOUP(SoupBase.SCALDED_MILK, List.of(Ingredients.GRAIN, Ingredients.SWEETENERS, Ingredients.SWEETENERS, Ingredients.WALNUT, Ingredients.WALNUT), false),
        SCALDED_MILK(SoupBase.MILK, List.of(Ingredients.SALT), false),
        STOCK(SoupBase.MILK, List.of(Ingredients.MEAT, Ingredients.VEGETABLES), true),
        NAIL_SOUP(SoupBase.WATER, List.of(Ingredients.SALT), false),;

        private final String serializedName;
        private final List<Ingredient> ingredients;
        private final SoupBase base;
        private final Holder.Reference<Fluid> holder;

        Soup(SoupBase base, List<Ingredient> ingredients)
        {
            this(base, ingredients, true);
        }

        Soup(SoupBase base, List<Ingredient> ingredients, boolean isSpiced)
        {
            // List is immutable.
            ArrayList<Ingredient> inputs = new ArrayList<>(ingredients);
            if (isSpiced)
            {
                inputs.add(Ingredients.SAVOURY_SPICES);
            }

            this.serializedName = name().toLowerCase(Locale.ROOT);
            this.base = base;
            this.ingredients = inputs;
            this.holder = CoreHelpers.getFluidReference(CPMain.MODID, serializedName);
        }

        public SizedFluidIngredient getBase()
        {
            return base.getBase();
        }

        public Holder.Reference<Fluid> getFluid()
        {
            return holder;
        }

        public List<Ingredient> getIngredients()
        {
            return ingredients;
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }
    }

    public enum Meals implements StringRepresentable, MealType
    {
        SEARED_POULTRY(List.of(Ingredients.FOWL, Ingredients.FOWL, Ingredients.CABBAGE, Ingredients.ONION, Ingredients.SALT)),
        SEARED_FILLET(List.of(Ingredients.FISH, Ingredients.FISH, Ingredients.CABBAGE, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_VEGETABLES(List.of(Ingredients.VEGETABLES, Ingredients.VEGETABLES, Ingredients.VEGETABLES, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_SEAFOOD(List.of(Ingredients.FISH, Ingredients.FISH, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_ROOTS(List.of(Ingredients.ROOT_VEGETABLES, Ingredients.ROOT_VEGETABLES, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_MUSHROOMS(List.of(Ingredients.EDIBLE_MUSHROOMS, Ingredients.EDIBLE_MUSHROOMS, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_MEAT(List.of(Ingredients.RED_MEAT, Ingredients.RED_MEAT, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_GREENS(List.of(Ingredients.CABBAGE, Ingredients.CABBAGE, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        SAUTEED_BEEF(List.of(Ingredients.BEEF, Ingredients.BEEF, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT)),
        HUEVOS_PERICOS(List.of(Ingredients.EGG, Ingredients.EGG, Ingredients.TOMATO, Ingredients.ONION, Ingredients.SALT));

        private final String serializedName;
        private final List<Ingredient> ingredients;
        private final Holder.Reference<Item> holder;
        private static final int COOKING_TIME = 200;
        private static final float COOKING_EXPERIENCE = 2.0f;

        Meals(List<Ingredient> ingredients)
        {
            this.serializedName = name().toLowerCase(Locale.ROOT);
            this.ingredients = ingredients;
            this.holder = CoreHelpers.getItemReference(CPMain.MODID, serializedName);
        }

        public Holder.Reference<Item> getResultItem()
        {
            return holder;
        }

        public Supplier<Item> getContainer()
        {
            return () -> Items.BOWL;
        }

        public int getCookingTime()
        {
            return COOKING_TIME;
        }

        public float getCookingExperience()
        {
            return COOKING_EXPERIENCE;
        }

        public List<Ingredient> getIngredients()
        {
            return ingredients;
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }
    }

    public static class References
    {
        public static class Items
        {
            public static final Holder.Reference<Item> LATERES = getItemReference("lateres");
            public static final Holder.Reference<Item> CLAY_CISTERN = getItemReference("clay_cistern");
            public static final Holder.Reference<Item> CLAY_PORTABLE_BRAZIER = getItemReference("clay_portable_brazier");

            public static final Holder.Reference<Item> WOLFBERRY_LEAVES = getItemReference("fresh_wolfberry_leaves");
            public static final Holder.Reference<Item> WOLFBERRIES = getItemReference("wolfberries");
            public static final Holder.Reference<Item> WALNUT = getItemReference("walnut");
            public static final Holder.Reference<Item> GARUM_SPICE_JAR = getItemReference("garum_spice_jar");
            public static final Holder.Reference<Item> SAPA_SPICE_JAR = getItemReference("sapa_spice_jar");
            public static final Holder.Reference<Item> VINEGAR_SPICE_JAR = getItemReference("vinegar_spice_jar");
            public static final Holder.Reference<Item> ASAFOETIDA_SPICE_JAR = getItemReference("asafoetida_spice_jar");
            public static final Holder.Reference<Item> CHIVES_SPICE_JAR = getItemReference("chives_spice_jar");
            public static final Holder.Reference<Item> SUGAR_SPICE_JAR = getItemReference("sugar_spice_jar");
        }

        public static class Fluids
        {
            // The Soup enum also has these three.
            // but we want a reference to these to construct the SoupBase enum needed to then construct to Soup enum.
            public static final Holder.Reference<Fluid> SCALDED_MILK = getFluidReference("scalded_milk");
            public static final Holder.Reference<Fluid> STOCK = getFluidReference("stock");
            public static final Holder.Reference<Fluid> NAIL_SOUP = getFluidReference("nail_soup");

            public static final Holder.Reference<Fluid> BONE_GELATIN = getFluidReference("bone_gelatin");
        }

        public static class Blocks
        {
            public static final Holder.Reference<Block> WOLF_STATUE = getBlockReference("wolf_statue");

            public static final Holder.Reference<Block> WALNUT_SAPLING = getBlockReference("walnut_sapling");
            public static final Holder.Reference<Block> FIG_SAPLING = getBlockReference("fig_sapling");
            public static final Holder.Reference<Block> WOLFBERRY_SAPLING = getBlockReference("wolfberry_sapling");

            public static final Holder.Reference<Block> FIG_LOG = getBlockReference("fig_log");
            public static final Holder.Reference<Block> WOLFBERRY_LOG = getBlockReference("wolfberry_log");

            public static final Holder.Reference<Block> WALNUT_PLANKS = getBlockReference("walnut_planks");
            public static final Holder.Reference<Block> WALNUT_LOG = getBlockReference("walnut_log");
            public static final Holder.Reference<Block> STRIPPED_WALNUT_LOG = getBlockReference("stripped_walnut_log");
            public static final Holder.Reference<Block> WALNUT_WOOD = getBlockReference("walnut_wood");
            public static final Holder.Reference<Block> STRIPPED_WALNUT_WOOD = getBlockReference("stripped_walnut_wood");
        }

        private static Holder.Reference<Block> getBlockReference(String path)
        {
            return CoreHelpers.getBlockReference(CPMain.MODID, path);
        }

        private static Holder.Reference<Item> getItemReference(String path)
        {
            return CoreHelpers.getItemReference(CPMain.MODID, path);
        }

        private static Holder.Reference<Fluid> getFluidReference(String path)
        {
            return CoreHelpers.getFluidReference(CPMain.MODID, path);
        }
    }

    private enum SoupBase
    {
        SCALDED_MILK(FluidIngredient.of(References.Fluids.SCALDED_MILK.value())),
        STOCK(FluidIngredient.of(References.Fluids.STOCK.value())),
        NAIL_SOUP(FluidIngredient.of(References.Fluids.NAIL_SOUP.value())),
        WATER(FluidIngredient.of(Fluids.WATER)),
        MILK(FluidIngredient.tag(Tags.Fluids.MILK));

        private final SizedFluidIngredient base;

        SoupBase(FluidIngredient base)
        {
            this.base = new SizedFluidIngredient(base, 1000);
        }

        public SizedFluidIngredient getBase()
        {
            return base;
        }
    }

    public interface MealType extends StringRepresentable
    {
        Holder.Reference<Item> getResultItem();

        Supplier<Item> getContainer();

        int getCookingTime();

        float getCookingExperience();

        List<Ingredient> getIngredients();
    }

    private static class Ingredients
    {
        public static Ingredient BREAD = notRotten(Ingredient.of(Tags.Items.FOODS_BREAD));
        public static Ingredient VEGETABLES = notRotten(Ingredient.of(CoreTags.Items.FOODS_FULL_VEGETABLES));
        public static Ingredient ROOT_VEGETABLES = notRotten(Ingredient.of(CoreTags.Items.FOODS_ROOT_VEGETABLES));
        public static Ingredient CRUSTACEANS = notRotten(Ingredient.of(CPTags.Items.CRUSTACEANS));
        public static Ingredient BEET = notRotten(Ingredient.of(TFCItems.FOOD.get(Food.BEET)));
        public static Ingredient CABBAGE = notRotten(Ingredient.of(TFCItems.FOOD.get(Food.CABBAGE)));
        public static Ingredient ONION = notRotten(Ingredient.of(TFCItems.FOOD.get(Food.ONION)));
        public static Ingredient TOMATO = notRotten(Ingredient.of(TFCItems.FOOD.get(Food.TOMATO)));
        public static Ingredient RICE = notRotten(Ingredient.of(CoreTags.Items.FOODS_RICE));
        public static Ingredient RED_MEAT = notRotten(Ingredient.of(CoreTags.Items.FOODS_RED_MEAT));
        public static Ingredient EDIBLE_MUSHROOMS = notRotten(Ingredient.of(CoreTags.Items.FOODS_EDIBLE_MUSHROOMS));
        public static Ingredient EGG = notRotten(Ingredient.of(Items.EGG));
        public static Ingredient SWEETENERS = notRotten(Ingredient.of(TFCTags.Items.SWEETENERS));
        public static Ingredient FISH = notRotten(Ingredient.of(CoreTags.Items.FOODS_FISH));
        public static Ingredient FOWL = notRotten(Ingredient.of(CoreTags.Items.FOODS_FOWL));
        public static Ingredient BEEF = notRotten(Ingredient.of(CoreTags.Items.FOODS_BEEF));
        public static Ingredient FLOUR = notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR));
        public static Ingredient FRUIT = notRotten(Ingredient.of(Tags.Items.FOODS_FRUIT));
        public static Ingredient PUMPKIN = notRotten(Ingredient.of(CoreTags.Items.FOODS_PUMPKIN));
        public static Ingredient GRAIN = notRotten(Ingredient.of(CoreTags.Items.FOODS_GRAIN));
        public static Ingredient WALNUT = notRotten(Ingredient.of(References.Items.WALNUT.value()));
        public static Ingredient WOLFBERRIES = notRotten(Ingredient.of(References.Items.WOLFBERRIES.value()));
        public static Ingredient ICE_SHAVINGS = Ingredient.of(FLItems.ICE_SHAVINGS);
        public static Ingredient SEAWEED = Ingredient.of(CoreTags.Items.FOODS_SEAWEED);
        public static Ingredient SAVOURY_SPICES = notRotten(Ingredient.of(CoreTags.Items.SAVOURY_SPICES));
        public static Ingredient SALT = Ingredient.of(TFCItems.POWDERS.get(Powder.SALT));
        public static Ingredient MEAT = notRotten(Ingredient.of(CoreTags.Items.FOODS_MEATS));
    }
}
