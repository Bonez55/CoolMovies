<script setup lang="ts">
import { reactive, ref } from 'vue'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'
import '../assets/forms.css'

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
      <p v-if="message" class="form-message" role="alert">{{ message }}</p>
    </form>
    <div class="spacer"></div>
    <template #below>
      <RouterLink to="/" class="btn back">Atgal į pradžią</RouterLink>
    </template>
  </AuthLayout>
</template>

<style scoped>
.spacer { height: 80px; }
.back { margin-top: 32px; min-width: 180px; }
</style>