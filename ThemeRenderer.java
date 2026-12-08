package de.bodo.bodostweaks.theme;

import net.minecraft.client.gui.DrawContext;

/** Zeichnet Hintergrund, Wellen und Panels im aktuellen Design (nur mit fill()). */
public final class ThemeRenderer {
	private ThemeRenderer() {}

	public static int lerp(int a, int b, float f) {
		int aa = (a >>> 24) & 255, ar = (a >> 16) & 255, ag = (a >> 8) & 255, ab = a & 255;
		int ba = (b >>> 24) & 255, br = (b >> 16) & 255, bg = (b >> 8) & 255, bb = b & 255;
		int ra = (int) (aa + (ba - aa) * f);
		int rr = (int) (ar + (br - ar) * f);
		int rg = (int) (ag + (bg - ag) * f);
		int rb = (int) (ab + (bb - ab) * f);
		return (ra << 24) | (rr << 16) | (rg << 8) | rb;
	}

	/** Farbverlauf ueber den ganzen Bildschirm plus langsam bewegte Wellen unten. */
	public static void background(DrawContext context, int width, int height) {
		Theme theme = Theme.current();
		int step = 3;
		for (int y = 0; y < height; y += step) {
			float f = (float) y / Math.max(1, height);
			context.fill(0, y, width, Math.min(height, y + step), lerp(theme.bgTop, theme.bgBottom, f));
		}
		waves(context, width, height, theme);
	}

	private static void waves(DrawContext context, int width, int height, Theme theme) {
		double phase = System.currentTimeMillis() / 900.0;
		for (int layer = 0; layer < 3; layer++) {
			int baseY = height - 18 - layer * 14;
			int alpha = 0x38 - layer * 0x0C;
			int color = (theme.accent & 0x00FFFFFF) | (alpha << 24);
			for (int x = 0; x < width; x += 3) {
				double s = Math.sin(x / (38.0 + layer * 17) + phase * (1 + layer * 0.35) + layer * 1.7);
				int y = baseY + (int) Math.round(s * (5 - layer));
				context.fill(x, y, x + 3, y + 2, color);
			}
		}
	}

	/** Dunkles Panel mit Rahmen in der Akzentfarbe. */
	public static void panel(DrawContext context, int x, int y, int w, int h) {
		Theme theme = Theme.current();
		context.fill(x, y, x + w, y + h, theme.panel);
		context.fill(x, y, x + w, y + 1, theme.accent);
		context.fill(x, y + h - 1, x + w, y + h, theme.accent);
		context.fill(x, y, x + 1, y + h, theme.accent);
		context.fill(x + w - 1, y, x + w, y + h, theme.accent);
	}
}
