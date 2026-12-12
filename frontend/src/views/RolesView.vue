<script setup lang="ts">
import { reactive } from 'vue'
import AdminTitle from '../../components/AdminTitle.vue'
import DataTable from '../../components/DataTable.vue'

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

  <h2>Vartotojų vaidmenys</h2>
  <p class="hint">Vaidmenų pasirinkimo laukai pateikti kaip maketas.</p>

  <DataTable>
    <thead>
      <tr><th>Vartotojas</th><th>El. paštas</th><th class="role-col">Vaidmuo</th></tr>
    </thead>
    <tbody>
      <tr v-for="u in users" :key="u.id">
        <td>{{ u.name }}</td>
        <td class="muted">{{ u.email }}</td>
        <td>
          <select v-model="u.role" :aria-label="`Vaidmuo: ${u.name}`">
            <option value="" disabled>Pasirinkite vaidmenį</option>
            <option v-for="r in roles" :key="r" :value="r">{{ r }}</option>
          </select>
        </td>
      </tr>
    </tbody>
  </DataTable>

  <button type="button" class="btn btn-primary save" @click="save">Išsaugoti vaidmenis</button>
</template>

<style scoped>
h2 { font-size: 22px; }
.hint { color: var(--muted); margin: 8px 0 32px; }
.role-col { color: var(--text); }
.muted { color: var(--muted); }
select { width: 100%; min-width: 220px; height: 48px; padding: 0 16px; border: 1px solid var(--border); background: var(--bg); color: var(--muted); font: inherit; }
.save { margin-top: 40px; min-width: 267px; }
</style>
