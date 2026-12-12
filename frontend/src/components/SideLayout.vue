<script setup lang="ts">
defineProps<{ heading: string; slogan: [string, string] }>()
</script>

<template>
  <div class="layout">
    <section class="card">
      <h2>{{ heading }}</h2>
      <slot />
    </section>
    <aside>
      <p class="slogan">{{ slogan[0] }}<br />{{ slogan[1] }}</p>
      <p class="note"><slot name="note" /></p>
    </aside>
  </div>
</template>

<style scoped>
.layout { display: grid; grid-template-columns: minmax(0, 694px) 1fr; gap: 96px; }
.card { background: #fff; border: 1px solid var(--border); padding: 28px 31px 43px; }
h2 { font-size: 28px; margin-bottom: 40px; }
aside { padding-top: 39px; }
.slogan { font-size: 36px; line-height: 1.5; }
.note { color: var(--muted); margin-top: 32px; }
@media (max-width: 1100px) { .layout { grid-template-columns: 1fr; gap: 24px; } }
</style>
