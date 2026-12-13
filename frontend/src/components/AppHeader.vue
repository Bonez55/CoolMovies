<script setup lang="ts">
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { isLoggedIn, logout } from '../data/auth'

const router = useRouter()
const links = computed(() => [
  ['/filmai', 'Filmai'],
  ['/paieska', 'Paieška'],
  ...(isLoggedIn.value
    ? [['/megstami', 'Mėgstami filmai'], ['/rekomendacijos', 'Rekomendacijos'], ['/mano-vertinimai', 'Mano vertinimai']]
    : []),
])

function signOut() {
  logout()
  router.push('/')
}
</script>

<template>
  <header class="flex flex-wrap items-center gap-x-6 gap-y-3 border-b border-line py-5 print:hidden">
    <RouterLink to="/" class="font-display text-2xl font-bold">CoolMovies<span class="text-accent">.xxx</span></RouterLink>
    <div class="ml-auto flex gap-3 xl:order-last">
      <template v-if="isLoggedIn">
        <RouterLink to="/profilis" class="btn">Profilis</RouterLink>
        <button type="button" class="btn" @click="signOut">Atsijungti</button>
      </template>
      <template v-else>
        <RouterLink to="/prisijungimas" class="btn">Prisijungti</RouterLink>
        <RouterLink to="/registracija" class="btn btn-primary">Registruotis</RouterLink>
      </template>
    </div>
    <nav aria-label="Pagrindinis meniu" class="flex w-full flex-wrap gap-x-5 gap-y-1 xl:w-auto">
      <RouterLink v-for="[to, text] in links" :key="to" :to="to" class="border-b-2 border-transparent py-1 font-semibold text-muted hover:text-ink" active-class="!border-accent !text-ink">{{ text }}</RouterLink>
    </nav>
  </header>
</template>
