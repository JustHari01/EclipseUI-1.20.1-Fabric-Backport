# Port notes

This is an unofficial Fabric backport for Minecraft 1.20.1, based on Coredex's public EclipseUI legacy-1.21.1 branch at commit f3fe14571a5da0336e1ab7ffff75ced8fbfc5f04.

The upstream repository's MIT license permits modification and redistribution. Its copyright notice is preserved in LICENSE. This project is not an official Coredex release.

## Compatibility work

- Re-targeted the Fabric build and testmod from Minecraft 1.21.1 / Java 21 to Minecraft 1.20.1 / Java 17.
- Replaced Java 21 Math.clamp calls with Minecraft 1.20.1's Mth.clamp.
- Replaced the 1.21 ResourceLocation default-namespace factory with the 1.20.1 constructor.
- Mapped the 1.21 widget button sprites to the exact vanilla 1.20.1 widgets.png rows and nine-slice dimensions used by AbstractButton.
- Adapted screen-background rendering and vertical mouse-scroll callbacks to the 1.20.1 signatures.
- Added a port-specific 512x512 UI avatar; it is separate from the upstream project icon.

## Verification

- Minecraft 1.20.1 Fabric remapped JAR build: passed.
- Testmod compile against the built JAR: passed.
- The JAR targets Java 17 and declares Minecraft 1.20.1 in fabric.mod.json.
- No Minecraft client session was launched; UI runtime behavior has not yet been verified.

AI assistance: This unofficial backport was prepared with assistance from AI.
