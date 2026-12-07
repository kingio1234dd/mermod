# Mermod 4.0.2 -> Minecraft 26.3 (Fabric), first-pass port

Status: UNTESTED. It was edited without being able to compile or run Minecraft.
Expect compile errors, mostly in the rendering code. Send the build log back and they get fixed one round at a time.

## What changed
- Single Fabric-only project (Architectury + NeoForge removed), Java 25, Loom 1.17, Gradle 9.6, Fabric API 0.161.0+26.3
- Registries use vanilla Registry.register + Fabric API creative tab events
- Config is now config/mermod.json (old .toml settings are not carried over)
- Recipe serializer rewritten for the 26.1+ RecipeSerializer record

## Removed for now (need 26.3 versions of these mods)
- Trinkets accessory slot (necklace works in the chest slot)
- Cloth Config / Mod Menu config screen
- Figura and Iris compatibility

## Build
Option A (no setup): upload this folder to a new GitHub repo, open the Actions tab, run "Build Mermod jar", download the "mermod-jar" artifact. Use the jar WITHOUT "-sources".
Option B (local): install JDK 25, then run `./gradlew build` (Windows: `gradlew.bat build`). The jar appears in build/libs/.

Mermod is MPL-2.0 (c) ThatPreston; this port keeps the same license.
