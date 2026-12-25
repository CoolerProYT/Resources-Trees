<script setup lang="ts">
import { fragmentIcon, leavesIcon, saplingIcon, seconds } from '../resourcestrees'
import ItemSlot from './ItemSlot.vue'

/**
 * Resource types that only load with another mod. The snapshots only hold the types every install has, so
 * these are passed in by the page, copied from the branch that ships them.
 */
export interface ModType {
  name: string
  label: string
  /** #rrggbb */
  color: string
  material: string
  result: string
  count: number
  ticks: number
}

defineProps<{ types: ModType[] }>()
</script>

<template>
  <div class="rt-panel">
    <div class="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Type</th>
            <th>Sapling · Leaves · Fragment</th>
            <th>Sapling material</th>
            <th>8 fragments make</th>
            <th>Grow time</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="type in types" :key="type.name">
            <td>
              <strong>{{ type.label }}</strong>
              <code>resourcestrees:{{ type.name }}</code>
            </td>
            <td class="icons">
              <ItemSlot :icon="saplingIcon('oak', type.color)" :name="`${type.label} Oak Sapling`" />
              <ItemSlot :icon="leavesIcon('oak', type.color)" :name="`${type.label} Oak Leaves`" />
              <ItemSlot :icon="fragmentIcon(type.color)" :name="`${type.label} Leaf Fragment`" />
            </td>
            <td>{{ type.material }}</td>
            <td>{{ type.count }} × {{ type.result }}</td>
            <td class="num">{{ seconds(type.ticks) }} s<br />{{ type.ticks }} ticks</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style scoped>
.table-wrap {
  overflow-x: auto;
}

.table-wrap table {
  display: table;
  width: 100%;
  margin: 0;
}

.table-wrap th,
.table-wrap td {
  padding: 8px 6px;
  font-size: 13px;
}

td code {
  font-size: 11px;
}

td strong,
td code {
  display: block;
  width: fit-content;
}

.icons,
.num {
  white-space: nowrap;
}

.icons > * + * {
  margin-left: 4px;
}
</style>
