package de.bodo.bodostweaks.mixin;

import de.bodo.bodostweaks.DropGuard;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Zentrale Stelle fuer alle Klicks in Inventaren und Containern.
 * Blockiert "Q ueber einem Slot" (THROW) fuer geschuetzte Items.
 * slotId < 0 (Ablegen ausserhalb des Fensters per Linksklick) bleibt erlaubt.
 */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
	@Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
	private void bodostweaks$blockThrow(int syncId, int slotId, int button, SlotActionType actionType,
										PlayerEntity player, CallbackInfo ci) {
		if (actionType != SlotActionType.THROW || slotId < 0) return;

		ScreenHandler handler = player.currentScreenHandler;
		if (handler == null || handler.syncId != syncId || slotId >= handler.slots.size()) return;

		if (DropGuard.shouldBlock(handler.slots.get(slotId).getStack())) {
			ci.cancel();
		}
	}
}
