# Horse Kingdom

**Minecraft:** 1.20.1  
**Mod loader:** Minecraft Forge 47.x  
**Java:** 17

Horse Kingdom is a horse-breeding mod focused on bloodlines and inherited traits.

## Current implementation
- A dedicated Horse Kingdom creative tab.
- A Breeding Journal item. Use it on a horse to inspect its genetic profile.
- Per-horse genetic data is stored in entity persistent NBT.
- Foals inherit averaged stats from their parents with small random mutations.
- Foals from different breed lines are classified as mixed breed.
- GitHub Actions builds the mod on pushes and pull requests.

## Build
Install JDK 17 and Gradle 8.8, then run:

```bash
gradle build
```

The JAR is created in `build/libs/`.

## Planned
Distinct breed appearances, custom 3D models and animations, foal growth, stable blocks, feeding and grooming systems.
