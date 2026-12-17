# GTQT GroovyScript `preInit` Entry

All official GT-QuantumTransition pack recipes, JEI/HEI visibility rules, tooltips, and magic progression tweaks are solidified in Java mods (`GTQTPackCompat` and `Pollution`, with `B:enablePackMagicCompat=true` in `config/pollution.cfg`).

This directory is intentionally kept clean as the official GroovyScript user customization entry for `preInit` scripts (for example, custom GregTech material events or early content registration).

## Script Naming Rules

GroovyScript 1.5.0 validates script paths with `FileUtil.validateScriptPath`:
- File and folder names may only contain ASCII letters, digits, and underscores (`[a-zA-Z0-9_]`).
- Every file and folder name **must start with a letter** (for example, `MyMaterials.groovy`, not `01_materials.groovy`).

For runnable post-init override examples covering vanilla crafting, `gtqtpackcompat:*` overrides, GregTech/GTQTCore/Pollution/DrTech RecipeMaps, Tinkers' Construct, HEI unhiding, and client tooltips, see `docs/groovy-examples/` in the pack repository.
