# GTQT GroovyScript Override Examples

These 8 runnable GroovyScript 1.5.0 examples demonstrate how users and server administrators can extend or override GT-QuantumTransition after official pack compat (`GTQTPackCompat` and `Pollution`) has solidified into Java.

Copy any desired `Example*.groovy` file into `groovy/postInit/` (in the pack instance or `overrides/groovy/postInit/`):
- **Singleplayer**: hot-reload `postInit` scripts in-game with `/gs reload` (or `/gs reload --entire-jei` when changing HEI/JEI visibility or recipes).
- **Dedicated servers**: GroovyScript 1.5.0 disables multiplayer `/gs reload` to avoid desync; sync common scripts to both server and client and restart both sides.
- **Client-only scripts** (HEI/JEI visibility or `ItemTooltipEvent`): keep `// SIDE: CLIENT` on line 1 so dedicated servers skip them cleanly.

> **Naming Rule (`FileUtil.validateScriptPath`)**: Every GroovyScript folder and filename must start with an ASCII letter and contain only `[a-zA-Z0-9_]` (for example, `Example01AddCrafting.groovy`, not `01_add_crafting.groovy`).

| File | Side | What It Demonstrates |
| :--- | :--- | :--- |
| `Example01AddCrafting.groovy` | Common | Adding a new vanilla shaped crafting recipe (`crafting.addShaped`). |
| `Example02OverridePackCrafting.groovy` | Common | Removing an official `gtqtpackcompat:ironchest/iron_chest` recipe by exact `ResourceLocation` and registering a user replacement. |
| `Example03GtRecipemap.groovy` | Common | Adding a GregTech CEu machine recipe via `recipemap('assembler')`. |
| `Example04GtqtCustomRecipemap.groovy` | Common | Using `GTQTCore` custom RecipeMaps & Builders: `recipemap('chemical_plant')` (`.tired(int)`, `.catalyst(ItemStack)`) and `recipemap('precise_assembler')` (`.tired(int)`, `.CWUt(int)`). |
| `Example05MagicAndFoodProperties.groovy` | Common | Using `Pollution` (`recipemap('magic_chemical_reactor')` + `MagicRecipeProperties.manaPerTick` / `visPerCraft`) and `DrTech` (`recipemap('baking_oven')` `.temperature(int)` & `recipemap('electric_baking_oven')` `.setTemp(int)`). |
| `Example06TconstructOverride.groovy` | Common | Overriding a `GTQTPackCompat` Tinkers' Construct smeltery melting recipe (`tconstruct:clear_glass`) via `mods.tconstruct.melting`. |
| `Example07JeiUnhideOverride.groovy` | Client (`// SIDE: CLIENT`) | Un-hiding `forestry:apatite` (hidden at runtime by `GTQTPackCompat`'s `PackJeiPlugin`) via `mods.jei.ingredient.add(...)` and verifying live HEI presence safely with `===`. |
| `Example08CustomTooltip.groovy` | Client (`// SIDE: CLIENT`) | Registering a `/gs reload`-safe `ItemTooltipEvent` listener using pre-resolved `Item` + `===` (zero MetaClass lookup on arbitrary items). |
