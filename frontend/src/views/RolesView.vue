<script setup lang="ts">
import { reactive } from 'vue'
import AdminTitle from '../components/AdminTitle.vue'
import DataTable from '../components/DataTable.vue'

const roles = ['Vartotojas', 'Moderatorius', 'Administratorius']
const users = reactive([1, 2, 3, 4].map((n) => ({
  id: n,
  name: `Vartotojo vardas ${n}`,
  email: 'vardas@pavyzdys.lt',
  role: '',
})))

function save() {
  console.log('Vaidmenys (demo):', users.map(({ id, role }) => ({ id, role })))
}
</script>

<template>
  <AdminTitle title="Vaidmenų valdymo langas" />

  <h2 class="text-xl font-bold">Vartotojų vaidmenys</h2>
  <p class="mb-6 mt-2 text-muted">Vaidmenų pasirinkimo laukai pateikti kaip maketas.</p>

  <DataTable>
    <thead>
      <tr><th>Vartotojas</th><th>El. paštas</th><th class="!text-ink">Vaidmuo</th></tr>
    </thead>
    <tbody>
      <tr v-for="u in users" :key="u.id">
        <td>{{ u.name }}</td>
        <td class="text-muted">{{ u.email }}</td>
        <td>
          <select class="input !min-w-56" v-model="u.role" :aria-label="`Vaidmuo: ${u.name}`">
            <option value="" disabled>Pasirinkite vaidmenį</option>
            <option v-for="r in roles" :key="r" :value="r">{{ r }}</option>
          </select>
        </td>
      </tr>
    </tbody>
  </DataTable>

  <button type="button" class="btn btn-primary mt-6" @click="save">Išsaugoti vaidmenis</button>
</template>

