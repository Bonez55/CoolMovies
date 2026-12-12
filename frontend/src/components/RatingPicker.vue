<script setup lang="ts">
import InlinePicker from './InlinePicker.vue'

const model = defineModel<number | null>({ default: null })

function pick(n: number | null, close: () => void) {
  model.value = n   // saved immediately
  close()
}
</script>

<template>
  <InlinePicker>
    {{ model ?? '—' }} / 10
    <template #popover="{ close }">
      <div class="grid">
        <button v-for="n in 5" :key="n" type="button" class="pick-btn" :class="{ active: model === n }" @click="pick(n, close)">{{ n }}</button>
        <button type="button" class="pick-btn danger" :disabled="model === null" @click="pick(null, close)">Pašalinti</button>
        <button v-for="n in 5" :key="n + 5" type="button" class="pick-btn" :class="{ active: model === n + 5 }" @click="pick(n + 5, close)">{{ n + 5 }}</button>
        <button type="button" class="pick-btn" @click="close()">Atšaukti</button>
      </div>
    </template>
  </InlinePicker>
</template>

<style scoped>
.grid { display: grid; grid-template-columns: repeat(5, 40px) 112px; gap: 8px; }
</style>
