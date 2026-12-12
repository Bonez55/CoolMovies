<template>
  <header>
    <RouterLink to="/" class="logo">CoolMovies.xxx</RouterLink>
    <nav aria-label="Pagrindinis meniu">
      <RouterLink to="/filmai">Filmai</RouterLink>
      <RouterLink to="/paieska">Paieška</RouterLink>
      <RouterLink to="/megstami">Mėgstami filmai</RouterLink>
    </nav>
    <div class="actions">
      <RouterLink to="/prisijungimas" class="btn login">Prisijungti</RouterLink>
      <RouterLink to="/registracija" class="btn btn-primary register">Registruotis</RouterLink>
    </div>
  </header>
</template>

<style scoped>
header {
  display: grid; grid-template-columns: 1fr auto 1fr; align-items: center; gap: 24px;
  padding: 25px 0; border-bottom: 1px solid var(--border);
}
.logo { font-size: 28px; font-weight: 600; letter-spacing: -.01em; }
nav { display: flex; gap: 57px; }
nav a:hover, nav a.router-link-active { color: var(--blue); }
.actions { display: flex; justify-content: flex-end; gap: 16px; }
.actions .btn { min-height: 46px; font-weight: 500; }
.login { min-width: 126px; }
.register { min-width: 161px; }

@media (max-width: 1100px) {
  header { grid-template-columns: 1fr auto; }
  nav { grid-row: 2; grid-column: 1 / -1; flex-wrap: wrap; gap: 8px 28px; }
}
@media (max-width: 560px) {
  header { grid-template-columns: 1fr; }
  .actions { justify-content: flex-start; }
}
</style>