<script setup lang="ts">
import { reactive, ref } from 'vue'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'

const form = reactive({ email: '', password: '' })
const message = ref('')

function submit() {
  // TODO: send `form` to the Spring Boot login endpoint
  message.value = 'Prisijungimas dar neprijungtas prie serverio.'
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
      <p v-if="message" class="mt-4 font-semibold text-red-700" role="alert">{{ message }}</p>
    </form>
    <template #below>
      <RouterLink to="/" class="btn mt-5">Atgal į pradžią</RouterLink>
    </template>
  </AuthLayout>
</template>

