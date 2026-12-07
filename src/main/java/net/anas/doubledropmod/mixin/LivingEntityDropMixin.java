package net.anas.doubledropmod.mixin;

import net.anas.doubledropmod.DoubleDropConfig;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityDropMixin {

    @Inject(
            method = "drop(Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/util/Prediction;)Lnet/minecraft/world/entity/item/ItemEntity;",
            at = @At("HEAD")
    )
    private void doubleManualDrop(ItemStack stack, boolean retainOwnership, Prediction prediction,
                                  CallbackInfoReturnable<ItemEntity> cir) {
        if (((Object) this) instanceof ServerPlayer && !stack.isEmpty()) {
            stack.setCount(stack.getCount() * DoubleDropConfig.INSTANCE.dropMultiplier);
        }
    }
}
