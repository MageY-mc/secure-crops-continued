## 2.1.0+26.3

- Unofficial community continuation of **Secure Crops** (originally by **zekk051**, CC0-1.0) for **Minecraft 26.3 & 26.4** (Java 25).
- Rebuilt as a dependency-free MultiLoader mod supporting both **Fabric** and **NeoForge** (no Fabric API required).
- Migrated custom gamerules to MC 26.3+ `BuiltInRegistries.GAME_RULE` (`secure_crops:secure_farmland_and_crops`, `secure_crops:secure_farmland_break_crops`, `secure_crops:secure_farmland_if_empty`) with cross-version `26.3`/`26.4` argument bridge.
- Updated `FarmlandBlock` trampling mixin to target `FarmlandBlock#turnToBaseBlock`.
