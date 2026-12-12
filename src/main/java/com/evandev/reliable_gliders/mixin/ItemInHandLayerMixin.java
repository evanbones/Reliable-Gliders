package com.evandev.reliable_gliders.mixin;

//? if <26.1 {
import com.evandev.reliable_gliders.api.GlidingState;
import com.evandev.reliable_gliders.client.HeldGliderRender;
import com.evandev.reliable_gliders.registry.ModItems;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandLayer.class)
public class ItemInHandLayerMixin {

    @WrapOperation(method = "render*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getMainHandItem()Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack reliableGliders$injectMainHand(LivingEntity instance, Operation<ItemStack> original) {
        ItemStack stack = original.call(instance);
        HeldGliderRender.active = instance instanceof Player player && GlidingState.isGliding(player);
        if (instance instanceof Player player && GlidingState.isGliding(player) && !reliableGliders$holdingGlider(player) && stack.isEmpty()) {
            return reliableGliders$wornGlider(player);
        }
        return stack;
    }

    @WrapOperation(method = "render*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getOffhandItem()Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack reliableGliders$injectOffHand(LivingEntity instance, Operation<ItemStack> original) {
        ItemStack stack = original.call(instance);
        if (instance instanceof Player player && GlidingState.isGliding(player) && !reliableGliders$holdingGlider(player)) {
            return player.getMainHandItem().isEmpty() ? ItemStack.EMPTY : reliableGliders$wornGlider(player);
        }
        return stack;
    }

    @Unique
    private static boolean reliableGliders$holdingGlider(Player player) {
        return player.getMainHandItem().is(ModItems.GLIDER) || player.getOffhandItem().is(ModItems.GLIDER);
    }

    @Unique
    private static ItemStack reliableGliders$wornGlider(Player player) {
        ItemStack gliderStack = GlidingState.getGliderStack(player);
        return gliderStack.isEmpty() ? new ItemStack(ModItems.GLIDER) : gliderStack;
    }
}
//?}
