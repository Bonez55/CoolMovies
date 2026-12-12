<script setup lang="ts">
import { ref } from 'vue'
import InlinePicker from './InlinePicker.vue'

const model = defineModel<string>({ default: '' })
const presets = ['Puikus filmas!', 'Verta pažiūrėti.']

const editing = ref(false)
const draft = ref('')

function pick(value: string, close: () => void) {
  model.value = value   // saved immediately
  close()
}
function startEdit() {
  draft.value = model.value
  editing.value = true
}
function saveEdit(close: () => void) {
  model.value = draft.value.trim()
  close()
}
</script>

<template>
  <InlinePicker :caption="editing ? 'Redaguokite komentarą' : undefined" @closed="editing = false">
    <span class="inline-block max-w-72 truncate align-bottom">{{ model || 'Pridėti komentarą' }}</span>
    <template #popover="{ close }">
      <div class="w-[25rem] max-w-full">
        <template v-if="!editing">
          <div class="mb-2 grid grid-cols-2 gap-2">
            <button v-for="p in presets" :key="p" type="button" class="pick-btn" :class="{ active: model === p }" @click="pick(p, close)">{{ p }}</button>
          </div>
          <div class="grid grid-cols-3 gap-2">
            <button type="button" class="pick-btn danger" :disabled="!model" @click="pick('', close)">Pašalinti</button>
            <button type="button" class="pick-btn" @click="startEdit">Redaguoti</button>
            <button type="button" class="pick-btn" @click="close()">Atšaukti</button>
          </div>
        </template>

        <form v-else @submit.prevent="saveEdit(close)">
          <textarea class="input !h-auto py-2" v-model="draft" rows="3" maxlength="300" placeholder="Įveskite komentarą..." aria-label="Komentaras" />
          <div class="mt-2 grid grid-cols-2 gap-2">
            <button type="submit" class="pick-btn primary">Išsaugoti</button>
            <button type="button" class="pick-btn" @click="editing = false">Atšaukti</button>
          </div>
        </form>
      </div>
    </template>
  </InlinePicker>
</template>

