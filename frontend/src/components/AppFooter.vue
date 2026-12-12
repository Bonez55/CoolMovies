<template>
  <footer>
    <strong>CoolMovies.xxx</strong>
    <span>Filmų vertinimo erdvė</span>
    <small>Demonstracinis turinys</small>
  </footer>
</template>

<style scoped>
footer {
  display: flex; flex-wrap: wrap; align-items: center; gap: 12px 85px;
  padding: 24px 0; border-top: 1px solid var(--border); color: var(--muted); font-size: 12px;
}
strong { color: var(--text); font-size: 16px; font-weight: 600; }
small { margin-left: auto; margin-right: 16px; font-size: 11px; }
</style>