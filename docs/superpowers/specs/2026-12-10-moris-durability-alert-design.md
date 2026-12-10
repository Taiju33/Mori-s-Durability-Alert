# Mori's Durability Alert

## Approved scope

Minecraft 1.21.11 / Forge 61.2.4. Client-side HUD warnings for the local player's
head, chest, legs, feet, main hand and offhand. The user approved the HUD approach
on 2026-12-10 after selecting equipped armor and both hands as the target.

## Behavior

- Display a compact panel at the upper left only while at least one equipped,
  damageable item has 10% or less durability remaining.
- Yellow means 10% or less; red means 5% or less. Include the slot, item name and
  remaining / maximum durability. Threshold comparisons use the exact ratio.
- Re-read equipment each frame so repairs, replacement and removal immediately
  update the panel. No cached player/item state survives a world change.
- Ignore empty slots, unbreakable items, healthy items and spectators. Respect F1
  and show no warnings outside a world or while the player is dead.
- Fit long names to the available HUD width. Support Japanese and English.
- Client TOML settings: enabled, warningPercent (10), criticalPercent (5),
  horizontalOffset (8), verticalOffset (8). Percentages accept 0–100; zero disables
  that severity. Cap the effective critical threshold at the warning threshold.
- No sound or chat notifications in this version.

## Implementation boundaries

The mod entry point registers a client configuration. A Dist.CLIENT event
subscriber adds a layer to Forge's PRE_SLEEP_STACK through
AddGuiOverlayLayersEvent. The renderer reads six slots and delegates numeric
classification to a Minecraft-independent DurabilityStatus class. Localized
resources supply panel text and equipment labels. The mod registers no content
and does not require installation on the server.

## Validation

Run dependency-free Java checks for exact thresholds, values immediately above
thresholds, small durability totals, repair transitions, disabled thresholds,
zero totals and overflow safety. Run the Gradle build to check Forge APIs,
annotation processing, resources and packaging. Attempt a client launch for
runtime registration; visual in-world checks require a running game world.

## Delivery

Produce build/libs/moris-durability-alert-1.0.0.jar and a Japanese README with
installation, settings and an in-game verification procedure. This workspace is
not a Git repository, so no commit or worktree is created.

## Implementation plan

1. Add numeric checks and demonstrate failure against an empty classifier.
2. Implement classification and confirm the checks pass.
3. Replace the MDK sample with the mod entry point, client config and HUD layer.
4. Set metadata, Japanese/English resources and the artifact name.
5. Build, inspect the JAR, and attempt client runtime validation.
