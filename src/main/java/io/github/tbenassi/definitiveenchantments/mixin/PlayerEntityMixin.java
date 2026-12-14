package io.github.tbenassi.definitiveenchantments.mixin;

import io.github.tbenassi.definitiveenchantments.enchantment.ModEnchantments;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {

    @Inject(method = "getProjectile", at = @At("RETURN"), cancellable = true)
    private void definitiveEnchantments_endlessQuiver(ItemStack weapon, CallbackInfoReturnable<ItemStack> cir) {
        if (!cir.getReturnValue().isEmpty()) {
            return;
        }

        Player self = (Player) (Object) this;
        boolean hasEnchant = self.level().registryAccess()
                .lookup(Registries.ENCHANTMENT)
                .flatMap(registry -> registry.get(ModEnchantments.ENDLESS_QUIVER))
                .map(entry -> EnchantmentHelper.getItemEnchantmentLevel(entry, weapon) > 0)
                .orElse(false);

        if (hasEnchant) {
            cir.setReturnValue(new ItemStack(Items.ARROW));
        }
    }
}
