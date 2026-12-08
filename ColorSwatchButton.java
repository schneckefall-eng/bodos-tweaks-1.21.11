package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.theme.Theme;
import de.bodo.bodostweaks.theme.ThemeRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;

import java.util.function.Consumer;

/**
 * Kleines Farbfeld zum Auswaehlen eines Designs.
 * Achtung: In ButtonWidget gibt es einen inneren Typ "Text", deshalb wird
 * net.minecraft.text.Text hier voll ausgeschrieben.
 */
public class ColorSwatchButton extends ButtonWidget {
	private final Theme theme;

	public ColorSwatchButton(int x, int y, int size, Theme theme, Consumer<Theme> onPick) {
		super(x, y, size, size, net.minecraft.text.Text.empty(),
			button -> onPick.accept(theme), DEFAULT_NARRATION_SUPPLIER);
		this.theme = theme;
		this.setTooltip(Tooltip.of(net.minecraft.text.Text.translatable(theme.translationKey())));
	}

	@Override
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		int x = getX();
		int y = getY();
		int w = getWidth();
		int h = getHeight();

		int top = theme.accent;
		int bottom = theme.bgBottom | 0xFF000000;
		for (int i = 0; i < h; i++) {
			context.fill(x, y + i, x + w, y + i + 1, ThemeRenderer.lerp(top, bottom, (float) i / h));
		}

		boolean selected = Theme.current() == theme;
		int border = selected ? 0xFFFFFFFF : (this.isHovered() ? 0xFFDDDDDD : 0xB0000000);
		int t = selected ? 2 : 1;
		context.fill(x, y, x + w, y + t, border);
		context.fill(x, y + h - t, x + w, y + h, border);
		context.fill(x, y, x + t, y + h, border);
		context.fill(x + w - t, y, x + w, y + h, border);
	}
}
