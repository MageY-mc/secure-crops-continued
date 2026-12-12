# Secure Crops (Continued) — Minecraft 26.3 / 26.4 (Fabric & NeoForge)

**Unofficial community continuation** of [Secure Crops](https://www.curseforge.com/minecraft/mc-mods/secure-crops) by **zekk051** (originally released under `CC0-1.0`), ported to **Minecraft 26.3 & 26.4** on **Java 25** with native **Fabric** and **NeoForge** builds and **zero Fabric API dependency**.

## What It Does

Vanilla Minecraft turns farmland back into dirt whenever a player or mob lands on it, uprooting crops and breaking farm layouts. Secure Crops adds three fine-grained `/gamerule` switches so server owners and singleplayer worlds can decide exactly how trampling behaves:

| Game Rule (MC 26.3+) | Default | Behavior When Enabled (`true`) |
| :--- | :---: | :--- |
| `secure_crops:secure_farmland_and_crops` | `false` | Protects both farmland and planted crops from trampling |
| `secure_crops:secure_farmland_break_crops` | `false` | Keeps farmland tilled while allowing the planted crop above to be broken and dropped |
| `secure_crops:secure_farmland_if_empty` | `false` | Prevents empty (unplanted) farmland from turning back into dirt when jumped on |

### Usage Example

Enable full farmland and crop protection in-game or from the server console:

```mcfunction
/gamerule secure_crops:secure_farmland_and_crops true
/gamerule secure_crops:secure_farmland_if_empty true
```

All three rules also appear under the dedicated **Secure Crops** category in the world creation and in-world Game Rules screens.

## Server-Side Compatibility

- **Dedicated servers**: Only needs to be installed on the server; vanilla clients can join without installing the mod.
- **Singleplayer**: Works out of the box on both Fabric and NeoForge.
- **Dependencies**: None (no Fabric API or library mods required).

## Changes in This 26.3 / 26.4 Continuation

- Migrated from legacy Fabric-only `GameRuleRegistry` to Minecraft 26.3+'s native `BuiltInRegistries.GAME_RULE` registry and NeoForge's `RegisterEvent` / `RegisterGameRuleCategoryEvent`.
- Added cross-version compatibility bridge so the same JAR supports both Minecraft `26.3` (`BoolArgumentType`) and Minecraft `26.4` (`BooleanArgument.INSTANCE`).
- Updated `FarmlandBlock#fallOn` mixin target to `FarmlandBlock#turnToBaseBlock` and `FarmlandBlock#shouldMaintainFarmland`.
- Added first-class **NeoForge** support alongside **Fabric** in a unified MultiLoader Java 25 build.

## Credits & License

- **Original Mod & Author**: [Secure Crops](https://github.com/zekk051/secure-crops) by **zekk051**
- **License**: `CC0-1.0` (Public Domain) — original `LICENSE` preserved in full.
- **Continuation Source & Issue Tracker**: https://github.com/MageY-mc/secure-crops-continued
- *Notice*: This is an independent community continuation not affiliated with or endorsed by the original author.
