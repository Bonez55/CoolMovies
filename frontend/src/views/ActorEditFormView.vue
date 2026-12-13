<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import AdminTitle from '../components/AdminTitle.vue'
import FormField from '../components/FormField.vue'
import { filmographyOf, getActor, updateActor } from '../data/actors'

const props = defineProps<{ id: string }>()
const router = useRouter()

const form = reactive({ name: '', biography: '' })
const films = ref<string[]>([])
const loading = ref(true)
const busy = ref(false)
const error = ref('')

onMounted(async () => {
  try {
    const actor = await getActor(Number(props.id))
    form.name = actor.name
    form.biography = actor.biography ?? ''
    films.value = filmographyOf(actor.name)
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    loading.value = false
  }
})

async function save() {
  if (busy.value) return
  if (!form.name.trim()) { error.value = 'Įveskite aktoriaus vardą ir pavardę.'; return }
  error.value = ''
  busy.value = true
  try {
    await updateActor(Number(props.id), { name: form.name.trim(), biography: form.biography.trim() })
    await router.push('/administravimas/aktoriai')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AdminTitle title="Aktoriaus koregavimo forma" />

  <p v-if="loading" class="text-muted">Kraunama...</p>
  <form v-else-if="!error || form.name" class="card max-w-2xl p-6" @submit.prevent="save">
    <FormField v-model="form.name" label="Vardas ir pavardė" maxlength="255" />
    <label for="biography" class="label">Biografija</label>
    <textarea id="biography" v-model="form.biography" rows="6" class="input !h-auto py-3" placeholder="Įveskite aktoriaus biografiją..." />

    <p class="label mt-5">Filmografija</p>
    <p class="text-muted">{{ films.join(', ') || 'Filmų nėra.' }}</p>

    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <div class="form-actions">
      <button type="submit" class="btn btn-primary sm:min-w-56" :disabled="busy">Išsaugoti pakeitimus</button>
      <button type="button" class="btn" :disabled="busy" @click="router.back()">Atšaukti</button>
    </div>
  </form>
  <p v-else class="font-semibold text-red-700" role="alert">{{ error }}</p>
</template>
