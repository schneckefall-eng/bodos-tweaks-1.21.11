package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.perf.PerformanceProfile;
import de.bodo.bodostweaks.perf.PerformanceTweaks;
import de.bodo.bodostweaks.theme.Theme;
import de.bodo.bodostweaks.theme.ThemeRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** FPS-Boost: Profile fuer leichtere Grafikeinstellungen mit einem Klick. */
public class PerformanceScreen extends Screen {
	private static final int PANEL_W = 250;
	private static final int PANEL_H = 200;

	private final Screen parent;
	private final List<ButtonWidget> profileButtons = new ArrayList<>();
	private ButtonWidget restoreButton;

	public PerformanceScreen(Screen parent) {
		super(Text.translatable("bodostweaks.perf.title"));
		this.parent = parent;
	}

	private int panelX() {
		return (this.width - PANEL_W) / 2;
	}

	private int panelY() {
		return Math.max(8, (this.height - PANEL_H) / 2);
	}

	private static Text profileLabel(PerformanceProfile profile) {
		Text name = Text.translatable(profile.translationKey());
		if (PerformanceTweaks.active() == profile) {
			return Text.empty().append(name).append(Text.translatable("bodostweaks.perf.active"));
		}
		return name;
	}

	private void refreshButtons() {
		PerformanceProfile[] profiles = PerformanceProfile.values();
		for (int i = 0; i < profiles.length; i++) {
			this.profileButtons.get(i).setMessage(profileLabel(profiles[i]));
		}
		this.restoreButton.active = PerformanceTweaks.hasBackup();
	}

	@Override
	protected void init() {
		int px = panelX();
		int py = panelY();
		int bx = px + 15;
		int bw = PANEL_W - 30;

		this.profileButtons.clear();
		PerformanceProfile[] profiles = PerformanceProfile.values();
		for (int i = 0; i < profiles.length; i++) {
			PerformanceProfile profile = profiles[i];
			ButtonWidget button = ButtonWidget.builder(profileLabel(profile), b -> {
				PerformanceTweaks.apply(profile);
				refreshButtons();
			}).dimensions(bx, py + 62 + i * 24, bw, 20)
				.tooltip(Tooltip.of(Text.translatable(profile.tooltipKey()))).build();
			this.profileButtons.add(button);
			this.addDrawableChild(button);
		}

		this.restoreButton = ButtonWidget.builder(Text.translatable("bodostweaks.perf.restore"), b -> {
			PerformanceTweaks.restore();
			refreshButtons();
		}).dimensions(bx, py + 142, bw, 20).build();
		this.addDrawableChild(this.restoreButton);

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), b -> this.close())
			.dimensions(bx, py + 170, bw, 20).build());

		refreshButtons();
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
		int py = panelY();
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, py + 9, Theme.current().accent);
		context.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("bodostweaks.perf.desc1"),
			this.width / 2, py + 34, 0xFFCCCCCC);
		context.drawCenteredTextWithShadow(this.textRenderer, Text.translatable("bodostweaks.perf.desc2"),
			this.width / 2, py + 46, 0xFFCCCCCC);
	}

	@Override
	public void close() {
		this.client.setScreen(this.parent);
	}
}
