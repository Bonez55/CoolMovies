<script setup lang="ts">
import { useId } from 'vue'

defineProps<{ label?: string; options: string[]; placeholder?: string }>()
const model = defineModel<string>()
const id = useId()
</script>

<template>
  <div class="field">
    <label v-if="label" :for="id">{{ label }}</label>
    <select :id="id" v-model="model">
      <option v-if="placeholder" value="">{{ placeholder }}</option>
      <option v-for="o in options" :key="o" :value="o">{{ o }}</option>
    </select>
  </div>
</template>

<style scoped>
label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 8px; }
select {
  width: 100%; height: 48px; padding: 0 44px 0 16px; border: 1px solid var(--border); border-radius: 0;
  background: #fff url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='14' height='8' fill='none' stroke='%23667482' stroke-width='1.6'%3E%3Cpath d='m1 1 6 6 6-6'/%3E%3C/svg%3E") no-repeat right 16px center;
  color: var(--text); font: inherit; appearance: none; cursor: pointer;
}
</style>
