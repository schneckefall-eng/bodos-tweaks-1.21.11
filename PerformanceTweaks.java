package de.bodo.bodostweaks.perf;

import de.bodo.bodostweaks.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ParticlesMode;

/** Setzt Minecraft-Grafikoptionen auf ein Profil und kann die alten Werte wiederherstellen. */
public final class PerformanceTweaks {
	private PerformanceTweaks() {}

	public static PerformanceProfile active() {
		try {
			return PerformanceProfile.valueOf(ModConfig.INSTANCE.perfProfile);
		} catch (Exception e) {
			return null;
		}
	}

	public static boolean hasBackup() {
		return ModConfig.INSTANCE.perfBackup != null;
	}

	public static void apply(PerformanceProfile profile) {
		GameOptions o = MinecraftClient.getInstance().options;
		ModConfig cfg = ModConfig.INSTANCE;
		if (cfg.perfBackup == null) {
			cfg.perfBackup = backup(o);
		}
		o.getViewDistance().setValue(profile.viewDistance);
		o.getSimulationDistance().setValue(profile.simulationDistance);
		o.getEntityDistanceScaling().setValue(profile.entityDistance);
		o.getParticles().setValue(profile.particles);
		o.getCloudRenderMode().setValue(profile.clouds);
		o.getEntityShadows().setValue(profile.entityShadows);
		o.getBiomeBlendRadius().setValue(profile.biomeBlend);
		o.getAo().setValue(profile.ao);
		cfg.perfProfile = profile.name();
		ModConfig.save();
	}

	public static void restore() {
		ModConfig cfg = ModConfig.INSTANCE;
		ModConfig.PerfBackup b = cfg.perfBackup;
		if (b == null) return;
		GameOptions o = MinecraftClient.getInstance().options;
		o.getViewDistance().setValue(b.viewDistance);
		o.getSimulationDistance().setValue(b.simulationDistance);
		o.getEntityDistanceScaling().setValue(b.entityDistance);
		try {
			o.getParticles().setValue(ParticlesMode.valueOf(b.particles));
		} catch (Exception ignored) {
		}
		try {
			o.getCloudRenderMode().setValue(CloudRenderMode.valueOf(b.clouds));
		} catch (Exception ignored) {
		}
		o.getEntityShadows().setValue(b.entityShadows);
		o.getBiomeBlendRadius().setValue(b.biomeBlend);
		o.getAo().setValue(b.ao);
		cfg.perfBackup = null;
		cfg.perfProfile = "OFF";
		ModConfig.save();
	}

	private static ModConfig.PerfBackup backup(GameOptions o) {
		ModConfig.PerfBackup b = new ModConfig.PerfBackup();
		b.viewDistance = o.getViewDistance().getValue();
		b.simulationDistance = o.getSimulationDistance().getValue();
		b.entityDistance = o.getEntityDistanceScaling().getValue();
		b.particles = o.getParticles().getValue().name();
		b.clouds = o.getCloudRenderMode().getValue().name();
		b.entityShadows = o.getEntityShadows().getValue();
		b.biomeBlend = o.getBiomeBlendRadius().getValue();
		b.ao = o.getAo().getValue();
		return b;
	}
}
