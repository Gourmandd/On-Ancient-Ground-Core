package net.gourmand.core.registry.category;

import net.minecraft.util.StringRepresentable;

import java.util.Locale;

public enum CoreSimpleFluids implements StringRepresentable
{
    GARUM(0x321C0B),
    SHALE_CLAY_SLURRY(0x4E4664),
    FILTERED_SHALE_CLAY_SLURRY(0x746D89);

    private final String serializedName;
    private final int color;

    CoreSimpleFluids(int fluidColor)
    {
        serializedName = name().toLowerCase(Locale.ROOT);
        color = fluidColor;
    }

    @Override
    public String getSerializedName()
    {
        return serializedName;
    }

    public int getColor()
    {
        return color;
    }
}
