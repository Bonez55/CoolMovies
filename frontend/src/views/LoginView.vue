<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { login } from '../data/auth'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'

const form = reactive({ email: '', password: '' })
const router = useRouter()
const route = useRoute()
const error = ref('')
const busy = ref(false)

async function submit() {
  error.value = ''
  busy.value = true
  try {
    await login(form.email, form.password)
    // Back to the page that asked to log in (only paths inside this site)
    const back = String(route.query.redirect ?? '')
    router.push(back.startsWith('/') && !back.startsWith('//') ? back : '/')
  } catch (e) {
    error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <AuthLayout title="Prisijungimo langas" heading="Sveiki sugrįžę">
    <form novalidate @submit.prevent="submit">
      <FormField v-model="form.email" label="El. paštas" type="email" autocomplete="email" placeholder="vardas@pavyzdys.lt" />
      <FormField v-model="form.password" label="Slaptažodis" type="password" autocomplete="current-password" placeholder="Įveskite slaptažodį" />
      <div class="form-actions">
        <button type="submit" class="btn btn-primary" :disabled="busy">Prisijungti</button>
        <RouterLink to="/registracija" class="btn">Sukurti paskyrą</RouterLink>
      </div>
      <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    </form>
    <template #below>
      <RouterLink to="/" class="btn mt-5">Atgal į pradžią</RouterLink>
    </template>
  </AuthLayout>
</template>
