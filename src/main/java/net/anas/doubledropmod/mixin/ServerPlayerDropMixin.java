package net.anas.doubledropmod.mixin;

import net.anas.doubledropmod.DoubleDropConfig;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class ServerPlayerDropMixin {

    @Inject(
            method = "drop(Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/util/Prediction;)Lnet/minecraft/world/entity/item/ItemEntity;",
            at = @At("RETURN")
    )
    private void doubleManualDrop(ItemStack stack, boolean retainOwnership, Prediction prediction,
                                  CallbackInfoReturnable<ItemEntity> cir) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        ItemEntity dropped = cir.getReturnValue();
        int multiplier = DoubleDropConfig.INSTANCE.dropMultiplier;
        if (dropped == null || dropped.isRemoved() || player.isShiftKeyDown() || multiplier <= 1) return;

        ItemStack item = dropped.getItem();
        int stackLimit = item.getMaxStackSize();
        if (item.isEmpty() || item.getCount() > stackLimit) return;

        int total = item.getCount() * multiplier;
        int first = Math.min(total, stackLimit);
        dropped.setItem(item.copyWithCount(first));
        for (int remaining = total - first; remaining > 0; remaining -= stackLimit) {
            ItemStack portion = item.copyWithCount(Math.min(remaining, stackLimit));
            ItemEntity extra = player.createItemStackToDrop(portion, false, retainOwnership);
            if (extra != null) player.level().addFreshEntity(extra);
        }
    }
}
