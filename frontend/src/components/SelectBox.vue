<script setup lang="ts">
import { useId } from 'vue'

defineProps<{ label?: string; options: string[]; placeholder?: string }>()
const model = defineModel<string>()
const id = useId()
</script>

<template>
  <div>
    <label v-if="label" :for="id" class="label">{{ label }}</label>
    <select :id="id" v-model="model" class="input cursor-pointer">
      <option v-if="placeholder" value="">{{ placeholder }}</option>
      <option v-for="o in options" :key="o" :value="o">{{ o }}</option>
    </select>
  </div>
</template>

