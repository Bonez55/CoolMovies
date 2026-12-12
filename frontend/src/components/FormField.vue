<script setup lang="ts">
import { useId } from 'vue'

defineProps({ label: { type: String, required: true } })
const model = defineModel({ type: String })
const id = useId()
</script>

<template>
  <div class="field">
    <label :for="id">{{ label }}</label>
    <input :id="id" v-model="model" v-bind="$attrs" required />
  </div>
</template>

<script lang="ts">
export default { inheritAttrs: false }
</script>

<style scoped>
.field { margin-bottom: 18px; }
label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 8px; }
input {
  width: 100%; height: 48px; padding: 0 16px; border: 1px solid var(--border);
  background: #fff; color: var(--text); font: inherit;
}
input::placeholder { color: var(--muted); }
</style>