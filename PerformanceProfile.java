package de.bodo.bodostweaks.perf;

import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.ParticlesMode;

/** Vorgefertigte Grafik-Einstellungen fuer mehr FPS. */
public enum PerformanceProfile {
	//        key         sicht sim  entity  partikel                  wolken                  schatten biome ao
	BALANCED("balanced",  12,   10,  1.0,    ParticlesMode.DECREASED,  CloudRenderMode.FAST,   true,    3,    true),
	BOOST("boost",         8,    6,  0.75,   ParticlesMode.DECREASED,  CloudRenderMode.OFF,    false,   1,    false),
	MAX("max",             6,    5,  0.5,    ParticlesMode.MINIMAL,    CloudRenderMode.OFF,    false,   0,    false);

	public final String key;
	public final int viewDistance;
	public final int simulationDistance;
	public final double entityDistance;
	public final ParticlesMode particles;
	public final CloudRenderMode clouds;
	public final boolean entityShadows;
	public final int biomeBlend;
	public final boolean ao;

	PerformanceProfile(String key, int viewDistance, int simulationDistance, double entityDistance,
					   ParticlesMode particles, CloudRenderMode clouds, boolean entityShadows,
					   int biomeBlend, boolean ao) {
		this.key = key;
		this.viewDistance = viewDistance;
		this.simulationDistance = simulationDistance;
		this.entityDistance = entityDistance;
		this.particles = particles;
		this.clouds = clouds;
		this.entityShadows = entityShadows;
		this.biomeBlend = biomeBlend;
		this.ao = ao;
	}

	public String translationKey() {
		return "bodostweaks.perf.profile." + key;
	}

	public String tooltipKey() {
		return "bodostweaks.perf.tip." + key;
	}
}
