package net.gourmand.core.registry.category;

import net.gourmand.core.registry.CoreItems;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public enum CoreSimpleItems implements StringRepresentable
{
    TORQUE_MECHANISM,
    OSCILLATING_MECHANISM,

    SAW,
    UNFIRED_SHAFT,

    OLIVE_POMACE,
    DRY_OLIVE_POMACE,

    RAW_ALUMINIUM_MIXTURE,
    ALUMINIUM_NUGGET,

    NETTLES,
    HALLOUMI,
    FRIED_HALLOUMI,
    SOFT_CHHURPI,
    HARD_CHHURPI;

    private final String serializedName;

    CoreSimpleItems()
    {
        serializedName = name().toLowerCase(Locale.ROOT);
    }

    @Override
    public @NotNull String getSerializedName()
    {
        return serializedName;
    }

    public ResourceKey<Item> getKey()
    {
        return CoreItems.SIMPLE_ITEMS.get(this).getKey();
    }
}
