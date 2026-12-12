<template>
  <header class="grid items-center gap-4 border-b border-line py-4 sm:grid-cols-[1fr_auto] lg:grid-cols-[1fr_auto_1fr]">
    <RouterLink to="/" class="font-display text-2xl font-bold tracking-tight">CoolMovies<span class="text-accent">.xxx</span></RouterLink>
    <nav aria-label="Pagrindinis meniu" class="flex flex-wrap gap-1 sm:order-last sm:col-span-2 lg:order-none lg:col-span-1">
      <RouterLink v-for="[to, text] in [['/filmai', 'Filmai'], ['/paieska', 'Paieška'], ['/megstami', 'Mėgstami filmai']]" :key="to" :to="to"
        class="rounded-sm px-3 py-2 font-medium text-muted hover:bg-panel hover:text-ink" active-class="bg-panel !text-accent">{{ text }}</RouterLink>
    </nav>
    <div class="flex gap-3 sm:justify-end">
      <RouterLink to="/prisijungimas" class="btn">Prisijungti</RouterLink>
      <RouterLink to="/registracija" class="btn btn-primary">Registruotis</RouterLink>
    </div>
  </header>
</template>

