# The Boys: Superhuman Mod

**Version:** 0.1.0  
**Minecraft:** 1.20.1  
**Forge:** 47.2.0  
**Java:** 17

The first playable content is a complete Homelander-inspired armor set.

## First implementation
- Four wearable armor pieces with custom inventory icons and original pixel textures.
- Gold trim, deep-blue suit panels, red gloves and boots, and a separate cape that sways with player movement.
- A full-set equip sound that plays once when the complete suit is put on.
- English and Russian item names.
- GitHub Actions build that uploads the compiled JAR as an artifact.

## Build locally
Install Java 17 and Gradle 8.8, then run:

```bash
gradle --no-daemon build
```

The compiled mod will be in `build/libs/`.

## Next development
The next pass can add Homelander abilities (flight, heat vision and super strength), more accurate character animation, and other characters from the universe.
