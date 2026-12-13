<script setup lang="ts">
defineProps({
  title: { type: String, required: true },
  heading: { type: String, required: true },
})
</script>

<template>
  <p class="eyebrow mt-10">Paskyra</p>
  <h1 class="page-title">{{ title }}</h1>
  <div class="grid gap-10 lg:grid-cols-[minmax(0,36rem)_1fr] lg:gap-20">
    <div>
      <section class="card p-6 sm:p-8">
        <h2 class="mb-6 text-2xl font-bold">{{ heading }}</h2>
        <slot />
      </section>
      <slot name="below" />
    </div>
    <aside class="self-start border-l-4 border-star pl-6">
      <p class="font-display text-3xl font-bold leading-snug sm:text-4xl">Viena paskyra.<br />Daugiau atradimų.</p>
      <p class="mt-5 text-muted">Vertinkite filmus, komentuokite ir<br />kaupkite mėgstamus vienoje vietoje.</p>
    </aside>
  </div>
</template>

