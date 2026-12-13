<script setup lang="ts">
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { isLoggedIn } from '../data/auth'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'

const form = reactive({ email: '', password: '' })
const router = useRouter()

function submit() {
  // TODO: check `form` against the Spring Boot login endpoint. Demo: accepts any input.
  isLoggedIn.value = true
  router.push('/')
}
</script>

<template>
  <AuthLayout title="Prisijungimo langas" heading="Sveiki sugrįžę">
    <form @submit.prevent="submit">
      <FormField v-model="form.email" label="El. paštas" type="email" autocomplete="email" placeholder="vardas@pavyzdys.lt" />
      <FormField v-model="form.password" label="Slaptažodis" type="password" autocomplete="current-password" placeholder="Įveskite slaptažodį" />
      <div class="form-actions">
        <button type="submit" class="btn btn-primary">Prisijungti</button>
        <RouterLink to="/registracija" class="btn">Sukurti paskyrą</RouterLink>
      </div>
    </form>
    <template #below>
      <RouterLink to="/" class="btn mt-5">Atgal į pradžią</RouterLink>
    </template>
  </AuthLayout>
</template>

