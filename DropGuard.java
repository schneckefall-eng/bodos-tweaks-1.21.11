package de.bodo.bodostweaks;

import de.bodo.bodostweaks.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class DropGuard {
	private DropGuard() {}

	/** true = Drop dieses Stacks soll blockiert werden (zeigt ggf. den Hinweis). */
	public static boolean shouldBlock(ItemStack stack) {
		ModConfig cfg = ModConfig.INSTANCE;
		if (!cfg.isProtected(stack)) return false;

		if (cfg.showHint) {
			MinecraftClient client = MinecraftClient.getInstance();
			if (client.inGameHud != null) {
				client.inGameHud.setOverlayMessage(Text.translatable("bodostweaks.blocked", stack.getName()), false);
			}
		}
		return true;
	}
}
