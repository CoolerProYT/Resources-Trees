<script setup>
const scorchedGuns = [
  { name: 'anthralite', label: 'Anthralite', color: '#8c7768', material: 'Anthralite Block', result: 'Anthralite Ingot', count: 6, ticks: 1200 },
  { name: 'sulfur', label: 'Sulfur', color: '#e0b83a', material: 'Sulfur Block', result: 'Sulfur Chunk', count: 8, ticks: 1000 },
  { name: 'vehement_coal', label: 'Vehement Coal', color: '#c4552e', material: 'Vehement Coal Block', result: 'Vehement Coal', count: 8, ticks: 1400 },
  { name: 'niter', label: 'Niter', color: '#e3cfc4', material: 'Niter Block', result: 'Niter Dust', count: 8, ticks: 1000 },
  { name: 'phosphor', label: 'Phosphor', color: '#5a8fa5', material: 'Raw Phosphor Block', result: 'Raw Phosphor', count: 8, ticks: 1000 },
]
</script>

# Mod Support

Most built-in trees grow vanilla resources. Some extra trees are added when another mod is installed. Without that mod, its trees and recipes don't load.

## Scorched Guns 2

::: info Version
Needs Resources Trees **1.9.0** or later on **1.21.1 NeoForge**.
:::

<ModSupportTable :types="scorchedGuns" />

The icons show the oak shape. Each type also comes as spruce, birch, jungle, acacia, dark oak and cherry.

These trees work like the built-in ones:

- **Craft the sapling** by surrounding a vanilla sapling with 4 of the material in a `+` shape.
- **Craft the fragments** by placing 8 of them in a ring with the middle slot empty.
- **Drop chances** are the defaults: 12.5% for saplings and 25% for leaf fragments.
- **The [Tree Simulator](./tree-simulator)** accepts every sapling.

### Which port to use

Scorched Guns 2 has several unofficial 1.21.1 NeoForge ports. The trees were tested with [Scorched Guns Neoforged](https://www.curseforge.com/minecraft/mc-mods/scorched-guns-neoforged) 1.5. Other ports should work too if they keep the `scguns` mod id and the original item ids.

::: warning Removing Scorched Guns 2
If you remove Scorched Guns 2 from a world, these five resource types are removed too. Back up the world first.
:::

## Other mods

You can add trees for any other mod with a datapack. See [Custom Resources Types](../datapacks/resources-types).
