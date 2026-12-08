# BoDo's Tweaks (Fabric, Minecraft 1.21.11)

Ausgewaehlte Items lassen sich nicht mit der Drop-Taste (Q / Strg+Q) droppen,
weder in der Hand noch ueber einem Inventar-Slot. Man muss sie per Linksklick
aus dem Inventar ziehen.

## Benutzen
1. Fertige `bodostweaks-1.3.0.jar` in den `mods`-Ordner legen (Fabric 1.21.11).
2. Spiel starten -> Mod Menu -> BoDo's Tweaks -> Konfigurieren.
3. "Drop Tweaks" oeffnen, Items anklicken (markiert = gesperrt). Suchfeld und Seiten-Buttons helfen beim Finden.
4. Im Hauptmenue unter "Design" ein Farbdesign waehlen (Ozean, Wald, Lava, Amethyst, Klassisch).

Es werden keine weiteren Mods benoetigt ausser Mod Menu, um das Menue zu oeffnen.
Gespeichert wird in `config/bodostweaks.json`.

## Jar bauen
Variante A (mit Java 21 + Gradle):
  - Gradle-Wrapper aus der Fabric-Vorlage (fabricmc.net/develop/template) kopieren
    (gradlew, gradlew.bat, Ordner gradle/) oder `gradle wrapper --gradle-version 9.2.1`
  - `./gradlew build` -> `build/libs/bodostweaks-1.3.0.jar`

Variante B (ohne Installation): Projekt in ein GitHub-Repository hochladen.
  Unter "Actions" -> "build" laeuft der Bau automatisch, die Jar steht dort als Artifact zum Download.

## FPS Boost
Im Hauptmenue gibt es "FPS Boost ...": drei Profile (Ausgewogen, Boost, Maximal) setzen
Sichtweite, Simulationsdistanz, Partikel, Wolken, Schatten usw. auf leichtere Werte.
Die urspruenglichen Werte werden gemerkt und lassen sich wiederherstellen.
