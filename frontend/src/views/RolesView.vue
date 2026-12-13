<script setup lang="ts">
import { ref, onMounted } from 'vue'
import axios from 'axios'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'

const users = ref<any[]>([])
const roles = ['Naudotojas', 'Moderatorius', 'Administratorius']
const isLoading = ref(true)
const message = ref('')
const error = ref('')

// Patvirtinimo lango būsena
const showConfirmation = ref(false)

// NAUJAS: Komentaro būsena
const emailComment = ref('')

const fetchUsers = async () => {
  try {
    isLoading.value = true
    const response = await axios.get('/api/admin/users')
    users.value = response.data.map((u: any) => ({
      ...u,
      currentRole: (u.role && u.role.name) ? u.role.name : 'Naudotojas'
    }))
  } catch (err: any) {
    error.value = 'Nepavyko gauti vartotojų sąrašo.'
    console.error(err)
  } finally {
    isLoading.value = false
  }
}

const confirmSave = () => {
  showConfirmation.value = true
}

const executeSave = async () => {
  showConfirmation.value = false
  message.value = ''
  error.value = ''

  try {
    for (const user of users.value) {
      // NAUJAS: Perduodame ir komentarą (jei jis įvestas)
      await axios.put(`/api/admin/users/${user.id}/role?newRole=${user.currentRole}&comment=${encodeURIComponent(emailComment.value)}`, {})
    }
    message.value = 'Vaidmenys sėkmingai atnaujinti ir el. laiškas išsiųstas!'
    emailComment.value = '' // Išvalome laukelį po sėkmės
    fetchUsers()
  } catch (err: any) {
    if (err.response && err.response.data) {
      error.value = err.response.data.message || err.response.data
    } else {
      error.value = 'Įvyko klaida keičiant vaidmenis.'
    }
  }
}

onMounted(() => {
  fetchUsers()
})
</script>

<template>
  <AdminTitle title="Vaidmenų valdymo langas" />

  <h2 class="text-xl font-bold">Vartotojų vaidmenys</h2>

  <div v-if="message" class="p-3 mb-4 text-green-700 bg-green-100 rounded">{{ message }}</div>
  <div v-if="error" class="p-3 mb-4 text-red-700 bg-red-100 rounded">{{ error }}</div>
  <div v-if="isLoading" class="p-3 mb-4 text-blue-700">Kraunama...</div>

  <DataTable v-if="!isLoading">
    <thead>
      <tr><th>Vartotojas</th><th>El. paštas</th><th class="!text-ink">Vaidmuo</th></tr>
    </thead>
    <tbody>
      <tr v-for="u in users" :key="u.id">
        <td>{{ u.username }}</td>
        <td class="text-muted">{{ u.email }}</td>
        <td>
          <select class="input !min-w-56" v-model="u.currentRole" :aria-label="`Vaidmuo: ${u.username}`">
            <option v-for="r in roles" :key="r" :value="r">{{ r }}</option>
          </select>
        </td>
      </tr>
    </tbody>
  </DataTable>

  <button
    v-if="!isLoading"
    type="button"
    class="btn btn-primary mt-6"
    @click="confirmSave"
  >
    Išsaugoti vaidmenis
  </button>

  <!-- VAIDMENS KEITIMO PATVIRTINIMO LANGAS (Boundary) -->
  <div v-if="showConfirmation" class="fixed inset-0 flex items-center justify-center bg-black bg-opacity-50 z-50">
    <div class="bg-white p-6 rounded-lg shadow-xl max-w-md w-full">
      <h3 class="text-xl font-bold mb-4">Patvirtinkite veiksmą</h3>
      <p class="mb-4 text-gray-700">
        Ar tikrai norite pakeisti pasirinktų vartotojų vaidmenis? Sistema automatiškai išsiųs pranešimo el. laišką.
      </p>

      <!-- NAUJAS: Komentaro laukelis (opt blokas) -->
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">Komentaras el. laiškui (neprivaloma):</label>
        <textarea
          v-model="emailComment"
          class="w-full border rounded p-2 focus:outline-none focus:ring-2 focus:ring-red-500"
          rows="3"
          placeholder="Įveskite priežastį, kodėl keičiamas vaidmuo..."
        ></textarea>
      </div>

      <div class="flex justify-end gap-3">
        <button
          @click="showConfirmation = false"
          class="px-4 py-2 bg-gray-200 rounded hover:bg-gray-300"
        >
          Atšaukti
        </button>
        <button
          @click="executeSave"
          class="px-4 py-2 bg-red-600 text-white rounded hover:bg-red-700"
        >
          Patvirtinti ir išsaugoti
        </button>
      </div>
    </div>
  </div>
</template>