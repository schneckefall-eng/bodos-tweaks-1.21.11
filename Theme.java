package de.bodo.bodostweaks.theme;

import de.bodo.bodostweaks.config.ModConfig;

/** Farbdesigns fuer das Menue. Alle Farben sind ARGB. */
public enum Theme {
	//     key         accent      bgTop       bgBottom    panel       cell        blockedFill blockedBorder
	OCEAN("ocean",     0xFF4FC3F7, 0xCC041C3A, 0xCC0B7A9E, 0xE0051A33, 0x3033B5E5, 0x90FF7A59, 0xFFFF9E80),
	FOREST("forest",   0xFF7BE07B, 0xCC06200F, 0xCC1F7A3A, 0xE0071A0C, 0x3066DD66, 0x90E8B83A, 0xFFFFD866),
	LAVA("lava",       0xFFFF8A3D, 0xCC2A0606, 0xCC9A3206, 0xE0200808, 0x30FF9955, 0x90FFD23F, 0xFFFFF176),
	AMETHYST("amethyst", 0xFFC792EA, 0xCC150A2E, 0xCC6A2FA0, 0xE0120A24, 0x30C792EA, 0x90FF5C8A, 0xFFFF80AB),
	CLASSIC("classic", 0xFFFFFFFF, 0xB0101010, 0xB0383838, 0xE0141414, 0x30FFFFFF, 0x80FF2020, 0xFFFF3030);

	public final String key;
	public final int accent;
	public final int bgTop;
	public final int bgBottom;
	public final int panel;
	public final int cell;
	public final int blockedFill;
	public final int blockedBorder;

	Theme(String key, int accent, int bgTop, int bgBottom, int panel, int cell, int blockedFill, int blockedBorder) {
		this.key = key;
		this.accent = accent;
		this.bgTop = bgTop;
		this.bgBottom = bgBottom;
		this.panel = panel;
		this.cell = cell;
		this.blockedFill = blockedFill;
		this.blockedBorder = blockedBorder;
	}

	public String translationKey() {
		return "bodostweaks.theme." + key;
	}

	public static Theme byName(String name) {
		if (name != null) {
			for (Theme theme : values()) {
				if (theme.name().equalsIgnoreCase(name)) return theme;
			}
		}
		return OCEAN;
	}

	public static Theme current() {
		return byName(ModConfig.INSTANCE.theme);
	}
}
