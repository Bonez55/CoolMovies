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
    <span class="label">{{ model || 'Pridėti komentarą' }}</span>
    <template #popover="{ close }">
      <div class="box">
        <template v-if="!editing">
          <div class="presets">
            <button v-for="p in presets" :key="p" type="button" class="pick-btn" :class="{ active: model === p }" @click="pick(p, close)">{{ p }}</button>
          </div>
          <div class="row">
            <button type="button" class="pick-btn danger" :disabled="!model" @click="pick('', close)">Pašalinti</button>
            <button type="button" class="pick-btn" @click="startEdit">Redaguoti</button>
            <button type="button" class="pick-btn" @click="close()">Atšaukti</button>
          </div>
        </template>

        <form v-else @submit.prevent="saveEdit(close)">
          <textarea v-model="draft" rows="3" maxlength="300" placeholder="Įveskite komentarą..." aria-label="Komentaras" />
          <div class="row edit">
            <button type="submit" class="pick-btn primary">Išsaugoti</button>
            <button type="button" class="pick-btn" @click="editing = false">Atšaukti</button>
          </div>
        </form>
      </div>
    </template>
  </InlinePicker>
</template>

<style scoped>
.label {
  display: inline-block; max-width: 280px; overflow: hidden; text-overflow: ellipsis;
  white-space: nowrap; vertical-align: bottom; text-decoration: underline;
}
.box { width: 400px; max-width: 100%; }
.presets, .row { display: grid; gap: 8px; }
.presets { grid-template-columns: 1fr 1fr; margin-bottom: 8px; }
.row { grid-template-columns: 1.2fr 1fr 1fr; }
.row.edit { grid-template-columns: 1fr 1fr; margin-top: 8px; }
textarea {
  display: block; width: 100%; padding: 10px 12px; border: 1px solid var(--border);
  background: #fff; color: var(--text); font: inherit; resize: vertical;
}
textarea::placeholder { color: var(--muted); }
</style>
