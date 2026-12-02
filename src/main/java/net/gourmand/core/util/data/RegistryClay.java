package net.gourmand.core.util.data;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.material.MapColor;

public interface RegistryClay extends StringRepresentable
{

    MapColor mapColor();

    Rarity getRarity();

    boolean hasReducedSet();
}
