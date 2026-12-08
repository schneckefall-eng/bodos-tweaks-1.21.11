package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.config.ModConfig;
import de.bodo.bodostweaks.theme.Theme;
import de.bodo.bodostweaks.theme.ThemeRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Hauptseite im Mod Menu: Schalter, Drop Tweaks, FPS Boost und Design-Auswahl. */
public class TweaksMainScreen extends Screen {
	private static final int PANEL_W = 250;
	private static final int PANEL_H = 218;

	private final Screen parent;

	public TweaksMainScreen(Screen parent) {
		super(Text.translatable("bodostweaks.title"));
		this.parent = parent;
	}

	private int panelX() {
		return (this.width - PANEL_W) / 2;
	}

	private int panelY() {
		return Math.max(8, (this.height - PANEL_H) / 2);
	}

	private static Text onOff(boolean value) {
		return Text.translatable(value ? "bodostweaks.on" : "bodostweaks.off");
	}

	private static Text enabledLabel() {
		return Text.translatable("bodostweaks.option.enabled", onOff(ModConfig.INSTANCE.enabled));
	}

	private static Text hintLabel() {
		return Text.translatable("bodostweaks.option.show_hint", onOff(ModConfig.INSTANCE.showHint));
	}

	@Override
	protected void init() {
		int px = panelX();
		int py = panelY();
		int bx = px + 15;
		int bw = PANEL_W - 30;

		this.addDrawableChild(ButtonWidget.builder(enabledLabel(), button -> {
			ModConfig.INSTANCE.enabled = !ModConfig.INSTANCE.enabled;
			button.setMessage(enabledLabel());
		}).dimensions(bx, py + 34, bw, 20).build());

		this.addDrawableChild(ButtonWidget.builder(hintLabel(), button -> {
			ModConfig.INSTANCE.showHint = !ModConfig.INSTANCE.showHint;
			button.setMessage(hintLabel());
		}).dimensions(bx, py + 58, bw, 20).build());

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("bodostweaks.drop_tweaks"), button -> {
			this.client.setScreen(new DropTweaksScreen(this));
		}).dimensions(bx, py + 86, bw, 20).build());

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("bodostweaks.perf.button"), button -> {
			this.client.setScreen(new PerformanceScreen(this));
		}).dimensions(bx, py + 110, bw, 20).build());

		// Design-Auswahl: eine Reihe Farbfelder
		Theme[] themes = Theme.values();
		int size = 22;
		int gap = 8;
		int total = themes.length * size + (themes.length - 1) * gap;
		int sx = px + (PANEL_W - total) / 2;
		for (int i = 0; i < themes.length; i++) {
			this.addDrawableChild(new ColorSwatchButton(sx + i * (size + gap), py + 156, size, themes[i],
				picked -> ModConfig.INSTANCE.theme = picked.name()));
		}

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> this.close())
			.dimensions(bx, py + 188, bw, 20).build());
	}

	@Override
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		super.renderBackground(context, mouseX, mouseY, deltaTicks);
		ThemeRenderer.background(context, this.width, this.height);
		int px = panelX();
		int py = panelY();
		ThemeRenderer.panel(context, px, py, PANEL_W, PANEL_H);
		context.fill(px + 12, py + 25, px + PANEL_W - 12, py + 26, Theme.current().accent);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		super.render(context, mouseX, mouseY, deltaTicks);
		Theme theme = Theme.current();
		int py = panelY();
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, py + 9, theme.accent);
		context.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("bodostweaks.design"),
			this.width / 2, py + 142, 0xFFFFFFFF);
	}

	@Override
	public void close() {
		this.client.setScreen(this.parent);
	}

	@Override
	public void removed() {
		ModConfig.save();
	}
}
