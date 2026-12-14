package io.github.tbenassi.definitiveenchantments.enchantment;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public final class ModEnchantments {
    public static final ResourceKey<Enchantment> ENDLESS_QUIVER =
            ResourceKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath("definitive-enchantments", "endless_quiver"));

    private ModEnchantments() {}
}
