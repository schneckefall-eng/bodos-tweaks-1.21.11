package de.bodo.bodostweaks.mixin;

import de.bodo.bodostweaks.DropGuard;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Blockiert die Drop-Taste (Q / Strg+Q) im normalen Spiel fuer geschuetzte Items. */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
	@Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
	private void bodostweaks$blockDrop(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
		ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
		ItemStack stack = self.getMainHandStack();
		if (DropGuard.shouldBlock(stack)) {
			cir.setReturnValue(false);
		}
	}
}
