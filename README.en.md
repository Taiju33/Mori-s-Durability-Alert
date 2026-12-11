# Mori's Durability Alert

[日本語](README.md) | English

A client-side mod that warns you in the upper-left HUD before your equipment breaks.

- Minecraft **1.21.11** / Forge **61.2.4** / Java **21**
- Monitors helmets, chestplates, leggings, boots, and items held in the main hand and off hand
- **Yellow at 10% or less** remaining durability, **red at 5% or less**
- Displays the equipment slot, item name, and remaining / maximum durability
- Updates as you repair items, switch held items, or unequip gear
- Supports Japanese and English, following the game's language setting
- Ignores items without durability and unbreakable items
- Hides warnings when the HUD is hidden with F1, in spectator mode, or while the player is dead

## Screenshot

![Yellow and red durability warnings for armor and held items in the upper-left HUD](Screenshots/durability-warning.png)

## Installation

**[Download the JAR (v1.0.0)](https://github.com/Taiju33/Mori-s-Durability-Alert/releases/download/v1.0.0/moris-durability-alert-1.0.0.jar)**

You do not need to download or build the source code.
All versions are available on the [Releases page](https://github.com/Taiju33/Mori-s-Durability-Alert/releases).

1. Install Forge 61.2.4 for Minecraft 1.21.11.
2. Place the downloaded `moris-durability-alert-1.0.0.jar` in your game's `mods` folder.
3. Launch the game with Forge. No server-side installation is required.

The `Source code (zip)` / `Source code (tar.gz)` downloads on the Releases page are for developers.
To use the mod, choose the **`.jar` file**.

## Configuration

After the first launch, edit `config/moris_durability_alert-client.toml` in your game folder.
For reliable results, close the game before editing and restart it afterward.

| Setting | Default | Description |
| --- | --- | --- |
| `enabled` | `true` | Enables or disables HUD warnings |
| `warningPercent` | `10` | Remaining durability percentage at or below which yellow warnings appear (0–100). Set to 0 to disable all warnings |
| `criticalPercent` | `5` | Remaining durability percentage at or below which red warnings appear (0–100). Set to 0 to disable red warnings only |
| `horizontalOffset` | `8` | Distance from the left edge (GUI pixels) |
| `verticalOffset` | `8` | Distance from the top edge (GUI pixels) |

If `criticalPercent` exceeds `warningPercent`, the effective red warning threshold is capped at
`warningPercent`. The HUD position is adjusted to keep it within the screen.

## Building and Testing

```powershell
.\gradlew.bat build
```

The generated JAR is written to `build/libs/moris-durability-alert-1.0.0.jar`.

`build` also runs 23 durability checks. To run only the numeric checks:

```powershell
.\gradlew.bat durabilityChecks
```

## In-Game Verification

Run these commands in a test world with cheats enabled. They replace your held items or equipped armor.

```mcfunction
/item replace entity @s weapon.mainhand with minecraft:diamond_pickaxe[minecraft:damage=1405]
/item replace entity @s weapon.offhand with minecraft:shield[minecraft:damage=320]
/item replace entity @s armor.head with minecraft:diamond_helmet[minecraft:damage=350]
```

1. Confirm that the pickaxe appears in yellow with 156 / 1561 durability remaining, and that the shield (16 / 336) and helmet (13 / 363) appear in red.
2. Switch held items or remove armor and confirm that the corresponding rows disappear.
3. Replace the pickaxe using `minecraft:damage=1483` (78 remaining) and confirm that its warning turns red.
4. Replace it with a new item and confirm that the warning disappears. Repairs through Mending or an anvil should have the same effect.
5. Press F1 to hide the warnings, then press F1 again to show them.
6. Check the display in Japanese and English, at different GUI scales, with multiple equipped items, and with long item names.

Warnings do not prevent durability loss. Repair or replace your equipment when a red warning appears.
