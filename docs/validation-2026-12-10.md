# Validation — 2026-12-10

Environment: Minecraft 1.21.11, Forge 61.2.4, Java 21, Windows.

## Build

`gradlew.bat --offline clean build`
completed successfully. All 23 standalone durability checks passed. The JAR
contains the mod classes, metadata, pack metadata and both language files; it
contains no MDK sample classes or verification classes.

Artifact: `build/libs/moris-durability-alert-1.0.0.jar`.

## Runtime observations

The development client launched and created the expected client TOML config.
In the local ModTest world, with the game language set to Japanese:

- Main hand diamond pickaxe, 156 / 1561 remaining: yellow warning.
- Offhand shield, 16 / 336 remaining: red warning with the critical label.
- Head diamond helmet, 13 / 363 remaining: red warning.
- All three warnings appeared together with icons, localized slot and item
  names, and correct remaining / maximum values.
- Selecting an empty hotbar slot removed only the main hand warning. Armor
  and offhand warnings remained.
- The panel rendered both in the initial window and after the window was
  maximized.

The user was interacting with the game, so automation stopped and the client
was left running. F1, English text, live repairs, custom settings, every armor
slot, and multiplayer compatibility were not manually exercised. Numeric
repair transitions and custom thresholds are covered by the standalone checks.

Development-account authentication errors from online session / Realms services
were present; local world loading and HUD rendering succeeded.
