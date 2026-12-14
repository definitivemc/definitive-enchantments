# Definitive Enchantments

Fabric mod for Minecraft 26.4 that adds enchantments Minecraft does not have.

## Features

- Endless Quiver: a bow or crossbow enchantment that lets you fire normal arrows with
  none in your inventory. It is not compatible with Infinity, and it is found the same
  way as a normal enchantment: enchanting table, villager trades and loot.

## Behaviour

Endless Quiver is a datapack enchantment whose ammo cost is set to zero, so it behaves
like vanilla Infinity for both bows and crossbows. When the game asks for a projectile
and the inventory has none, the code supplies a plain arrow, which is what lets the
weapon fire on an empty inventory.

Works on a server on its own: install it server-side and vanilla clients get the
enchantment and the ammo behaviour. Install it on both sides for the tooltip name to
come from the client, which is the normal case.

## Requirements

- Minecraft 26.4, Fabric Loader 0.20.1, Fabric API 0.169.4+26.4
- Java 25

## Build and run

```bash
cd definitive-enchantments
export JAVA_HOME=/path/to/jdk-25   # Loom 1.20 refuses to configure on a Java 21 JVM
./gradlew build          # jar in build/libs/
./gradlew runServer      # validates the datapack and starts a dev server
```
