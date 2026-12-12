<script setup lang="ts">
import { useId } from 'vue'

defineProps({ label: { type: String, required: true } })
const model = defineModel({ type: String })
const id = useId()
</script>

<template>
  <div class="mb-5">
    <label :for="id" class="label">{{ label }}</label>
    <input :id="id" v-model="model" v-bind="$attrs" required class="input" />
  </div>
</template>

<script lang="ts">
export default { inheritAttrs: false }
</script>

