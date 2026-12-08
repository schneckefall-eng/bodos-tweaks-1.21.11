package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.config.ModConfig;
import de.bodo.bodostweaks.theme.Theme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

/**
 * Ein Feld im Item-Raster. Zeigt ein Item, rot markiert = gesperrt. Wird wiederverwendet.
 * Achtung: In ButtonWidget gibt es einen inneren Typ namens "Text", deshalb wird
 * net.minecraft.text.Text hier immer voll ausgeschrieben.
 */
public class ItemToggleButton extends ButtonWidget {
	private ItemStack stack = ItemStack.EMPTY;
	private Identifier id;

	public ItemToggleButton(int x, int y, int size, Consumer<ItemToggleButton> onToggle) {
		super(x, y, size, size, net.minecraft.text.Text.empty(),
			button -> onToggle.accept((ItemToggleButton) button), DEFAULT_NARRATION_SUPPLIER);
	}

	public void setEntry(ItemStack stack, Identifier id) {
		this.stack = stack;
		this.id = id;
		this.visible = true;
		refreshTooltip();
	}

	public void clearEntry() {
		this.stack = ItemStack.EMPTY;
		this.id = null;
		this.visible = false;
		this.setTooltip(null);
	}

	public Identifier getId() {
		return id;
	}

	public void refreshTooltip() {
		if (id == null) return;
		boolean blocked = ModConfig.INSTANCE.isBlocked(id);
		net.minecraft.text.Text status = net.minecraft.text.Text
			.translatable(blocked ? "bodostweaks.tooltip.blocked" : "bodostweaks.tooltip.free")
			.formatted(blocked ? Formatting.RED : Formatting.GREEN);
		net.minecraft.text.Text tooltip = net.minecraft.text.Text.empty()
			.append(stack.getName())
			.append(net.minecraft.text.Text.literal("\n" + id).formatted(Formatting.GRAY))
			.append(net.minecraft.text.Text.literal("\n"))
			.append(status);
		this.setTooltip(Tooltip.of(tooltip));
	}

	@Override
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		if (id == null) return;

		int x = getX();
		int y = getY();
		int w = getWidth();
		int h = getHeight();
		boolean blocked = ModConfig.INSTANCE.isBlocked(id);

		Theme theme = Theme.current();
		context.fill(x, y, x + w, y + h, blocked ? theme.blockedFill : theme.cell);
		context.drawItem(stack, x + (w - 16) / 2, y + (h - 16) / 2);

		int c = blocked ? theme.blockedBorder : (this.isHovered() ? 0xFFFFFFFF : 0);
		if (c != 0) {
			context.fill(x, y, x + w, y + 1, c);
			context.fill(x, y + h - 1, x + w, y + h, c);
			context.fill(x, y, x + 1, y + h, c);
			context.fill(x + w - 1, y, x + w, y + h, c);
		}
	}
}
