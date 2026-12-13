<script setup lang="ts">
import { reactive, ref } from 'vue'
import { register } from '../data/auth'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'

const form = reactive({ username: '', email: '', password: '', repeat: '' })
const error = ref('')
const success = ref('')
const busy = ref(false)

async function submit() {
  error.value = ''
  success.value = ''
  if (form.password !== form.repeat) {
    error.value = 'Slaptažodžiai nesutampa'
    return
  }
  busy.value = true
  try {
    success.value = await register(form.username, form.email, form.password)
    Object.assign(form, { username: '', email: '', password: '', repeat: '' })
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AuthLayout title="Registracijos langas" heading="Sukurkite paskyrą">
    <form novalidate @submit.prevent="submit">
      <FormField v-model="form.username" label="Slapyvardis" autocomplete="username" placeholder="Įveskite slapyvardį" />
      <FormField v-model="form.email" label="El. paštas" type="email" autocomplete="email" placeholder="vardas@pavyzdys.lt" />
      <FormField v-model="form.password" label="Slaptažodis" type="password" autocomplete="new-password" placeholder="Bent 8 simboliai" />
      <FormField v-model="form.repeat" label="Pakartokite slaptažodį" type="password" autocomplete="new-password" placeholder="Pakartokite slaptažodį" />
      <div class="form-actions">
        <button type="submit" class="btn btn-primary" :disabled="busy">Registruotis</button>
        <RouterLink to="/prisijungimas" class="btn">{{ success ? 'Prisijungti' : 'Jau turiu paskyrą' }}</RouterLink>
      </div>
      <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
      <p v-if="success" class="mt-4 font-semibold text-green-700" role="status">{{ success }}</p>
    </form>
  </AuthLayout>
</template>
