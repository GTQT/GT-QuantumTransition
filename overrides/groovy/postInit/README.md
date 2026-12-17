# GTQT GroovyScript `postInit` Entry

All official GT-QuantumTransition pack tweaks are solidified in Java mods:
- **`GTQTPackCompat`**: general modpack crafting bans/cleanups, IronChest, Biomes O' Plenty, ProjectRed, Chisel, Xtones, Tinkers' Construct, misc tech mods, client tooltips, and runtime HEI/JEI visibility (`PackJeiPlugin`).
- **`Pollution`** (`config/pollution.cfg` -> `general.packcompatswitch.enablePackMagicCompat=true`): Botania, Blood Magic, and Thaumcraft pack progression overrides.

Because both mods execute strictly **before** GroovyScript `postInit` (and `PackJeiPlugin` hides items at runtime before GroovyScript's JEI hook), this directory is the clean official entry point for user and server-admin recipe overrides, additions, HEI adjustments, and custom tooltips.

## Getting Started

1. Place your `.groovy` scripts in `groovy/postInit/` (or subdirectories such as `groovy/postInit/custom/`).
2. Add `// SIDE: CLIENT` at line 1 of any client-only script (HEI/JEI visibility or `ItemTooltipEvent`) so dedicated servers skip it cleanly.
3. Follow GroovyScript 1.5.0 path rules: names may only use ASCII letters, digits, and underscores, and **must start with a letter** (e.g., `Example01AddCrafting.groovy`).
4. Apply changes:
   - **Singleplayer**: hot-reload `postInit` scripts in-game with `/gs reload` (or `/gs reload --entire-jei` for full HEI/JEI refresh).
   - **Dedicated servers**: GroovyScript 1.5.0 rejects multiplayer `/gs reload` to avoid desync; sync common scripts to both server and client and restart both sides.

See `docs/groovy-examples/` in the pack repository for 8 tested, runnable override examples (`Example01AddCrafting.groovy` through `Example08CustomTooltip.groovy`).
