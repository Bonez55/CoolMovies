<script setup lang="ts">
import { reactive, ref } from 'vue'
import AuthLayout from '../components/AuthLayout.vue'
import FormField from '../components/FormField.vue'
import '../assets/forms.css'

const form = reactive({ name: '', email: '', password: '', repeat: '' })
const message = ref('')

function submit() {
  if (form.password !== form.repeat) {
    message.value = 'Slaptažodžiai nesutampa.'
    return
  }
  // TODO: send name, email and password to the Spring Boot registration endpoint
  message.value = 'Registracija dar neprijungta prie serverio.'
}
</script>

<template>
  <AuthLayout title="Registracijos langas" heading="Sukurkite paskyrą">
    <form @submit.prevent="submit">
      <FormField v-model="form.name" label="Vardas" autocomplete="given-name" placeholder="Įveskite vardą" />
      <FormField v-model="form.email" label="El. paštas" type="email" autocomplete="email" placeholder="vardas@pavyzdys.lt" />
      <FormField v-model="form.password" label="Slaptažodis" type="password" autocomplete="new-password" placeholder="Įveskite slaptažodį" />
      <FormField v-model="form.repeat" label="Pakartokite slaptažodį" type="password" autocomplete="new-password" placeholder="Pakartokite slaptažodį" />
      <div class="form-actions">
        <button type="submit" class="btn btn-primary">Registruotis</button>
        <RouterLink to="/prisijungimas" class="btn">Jau turiu paskyrą</RouterLink>
      </div>
      <p v-if="message" class="form-message" role="alert">{{ message }}</p>
    </form>
  </AuthLayout>
</template>