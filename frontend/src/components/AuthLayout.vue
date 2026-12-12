<script setup lang="ts">
defineProps({
  title: { type: String, required: true },
  heading: { type: String, required: true },
})
</script>

<template>
  <p class="eyebrow">Paskyra</p>
  <h1 class="page-title">{{ title }}</h1>
  <div class="layout">
    <div>
      <section class="card">
        <h2>{{ heading }}</h2>
        <slot />
      </section>
      <slot name="below" />
    </div>
    <aside>
      <p class="slogan">Viena paskyra.<br />Daugiau atradimų.</p>
      <p class="note">Demonstracinė forma.<br />Laukai skirti būsimiems paskyros duomenims.</p>
    </aside>
  </div>
</template>

<style scoped>
.layout { display: grid; grid-template-columns: minmax(0, 623px) 1fr; gap: 120px; }
.card { background: #fff; border: 1px solid var(--border); padding: 28px 39px 62px; }
h2 { font-size: 26px; margin-bottom: 24px; }
aside { padding-top: 39px; }
.slogan { font-size: 39px; line-height: 1.45; }
.note { color: var(--muted); font-size: 16px; margin-top: 30px; padding-left: 4px; }


@media (max-width: 1100px) {
  .layout { grid-template-columns: 1fr; gap: 32px; }
  aside { padding-top: 0; }
}
@media (max-width: 560px) {
  .card { padding: 24px 20px 32px; }
  .slogan { font-size: 30px; }
}
</style>