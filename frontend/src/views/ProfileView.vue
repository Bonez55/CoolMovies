<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { authRequest, isLoggedIn } from '../data/auth'
import PageTitle from '../components/PageTitle.vue'

interface Profile { email: string; username: string; phone: string | null; profilePictureUrl: string | null }

const router = useRouter()
const form = reactive({ username: '', phone: '' })
const email = ref('')
const photoUrl = ref<string | null>(null)
const photo = ref<File | null>(null)
const fileInput = ref<HTMLInputElement | null>(null)
const loaded = ref(false)
const busy = ref(false)
const error = ref('')
const success = ref('')

function show(profile: Profile) {
  email.value = profile.email
  form.username = profile.username
  form.phone = profile.phone ?? ''
  photoUrl.value = profile.profilePictureUrl
}

function fail(e: unknown) {
  if (!isLoggedIn.value) router.push('/prisijungimas')
  else error.value = (e as Error).message
}

onMounted(async () => {
  try {
    show(await authRequest('/api/profile'))
    loaded.value = true
  } catch (e) {
    fail(e)
  }
})

function choosePhoto(event: Event) {
  photo.value = (event.target as HTMLInputElement).files?.[0] ?? null
}

async function submit() {
  error.value = ''
  success.value = ''
  if (photo.value && photo.value.size > 2 * 1024 * 1024) {
    error.value = 'Nuotrauka per didelė (daugiausia 2 MB)'
    return
  }
  const data = new FormData()
  data.append('username', form.username)
  data.append('phone', form.phone)
  if (photo.value) data.append('photo', photo.value)

  busy.value = true
  try {
    show(await authRequest('/api/profile', { method: 'PUT', body: data }))
    photo.value = null
    if (fileInput.value) fileInput.value.value = ''
    success.value = 'Profilis išsaugotas'
  } catch (e) {
    fail(e)
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <PageTitle title="Profilio redagavimo langas" />
  <section class="card max-w-xl p-6 sm:p-8">
    <form v-if="loaded" novalidate @submit.prevent="submit">
      <div class="mb-6 flex items-center gap-5">
        <img v-if="photoUrl" :src="photoUrl" alt="Profilio nuotrauka" class="size-24 rounded-full object-cover" />
        <div v-else class="flex size-24 items-center justify-center rounded-full border border-line text-sm text-muted">Nėra</div>
        <div>
          <label class="btn cursor-pointer focus-within:outline-2 focus-within:outline-accent">Pasirinkti nuotrauką
            <input ref="fileInput" type="file" accept="image/jpeg,image/png" class="sr-only" @change="choosePhoto" />
          </label>
          <p class="mt-2 text-sm text-muted">{{ photo ? `Pasirinkta: ${photo.name}. Paspauskite „Išsaugoti“.` : 'JPG arba PNG, iki 2 MB' }}</p>
        </div>
      </div>
      <p class="mb-5 text-sm text-muted">El. paštas: {{ email }}</p>
      <label class="mb-5 block text-sm font-semibold">Slapyvardis
        <input v-model="form.username" class="input mt-1.5 font-normal" autocomplete="username" />
      </label>
      <label class="mb-5 block text-sm font-semibold">Telefonas (neprivaloma)
        <input v-model="form.phone" type="tel" class="input mt-1.5 font-normal" autocomplete="tel" placeholder="+370 600 00000" />
      </label>
      <div class="form-actions">
        <button type="submit" class="btn btn-primary" :disabled="busy">Išsaugoti</button>
        <RouterLink to="/" class="btn">Atgal į pradžią</RouterLink>
      </div>
    </form>
    <p v-else-if="!error" class="text-muted">Kraunama...</p>
    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <p v-if="success" class="mt-4 font-semibold text-green-700" role="status">{{ success }}</p>
  </section>
</template>
