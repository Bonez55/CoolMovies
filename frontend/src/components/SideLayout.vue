<script setup lang="ts">
defineProps<{ heading: string; slogan: [string, string] }>()
</script>

<template>
  <div class="grid gap-10 lg:grid-cols-[minmax(0,42rem)_1fr] lg:gap-16">
    <section class="card p-6 sm:p-8">
      <h2 class="mb-8 text-2xl font-bold">{{ heading }}</h2>
      <slot />
    </section>
    <aside class="self-start border-l-4 border-star pl-6">
      <p class="font-display text-3xl font-bold leading-snug">{{ slogan[0] }}<br />{{ slogan[1] }}</p>
      <p class="mt-5 text-muted"><slot name="note" /></p>
    </aside>
  </div>
</template>

