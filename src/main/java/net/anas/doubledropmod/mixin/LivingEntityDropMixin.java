package net.anas.doubledropmod.mixin;

import net.anas.doubledropmod.DoubleDropConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityDropMixin {

    @Unique
    private static final int DROP_MULTIPLIER = 2;

    @Inject(
            method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;",
            at = @At("HEAD")
    )
    private void doubleManualDrop(ItemStack stack, boolean dropAround, boolean retainOwnership,
                                  CallbackInfoReturnable<ItemEntity> cir) {
        if (((Object) this) instanceof Player && !stack.isEmpty()) {
            stack.setCount(stack.getCount() * DoubleDropConfig.INSTANCE.dropMultiplier);
        }
    }
}