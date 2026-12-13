<template>
  <footer class="mt-16 flex flex-wrap items-center justify-between gap-4 border-t border-line py-8 text-muted print:hidden">
    <p><strong class="mr-4 font-display text-lg text-ink">CoolMovies.xxx</strong>Filmų vertinimo erdvė</p>
    <nav aria-label="Valdymas" class="flex gap-6">
      <RouterLink to="/administravimas" class="hover:text-accent">Administravimas</RouterLink>
      <RouterLink to="/moderavimas" class="hover:text-accent">Moderavimas</RouterLink>
    </nav>
  </footer>
</template>
