<script setup lang="ts">
defineProps<{ plain?: boolean; strong?: boolean }>()
</script>

<template>
  <div class="card overflow-x-auto">
    <table class="w-full border-collapse text-left [&_td]:border-t [&_td]:border-line [&_td]:px-5 [&_td]:py-4 [&_th]:px-5 [&_th]:py-3 [&_th]:text-sm [&_th]:font-semibold [&_tbody_tr:hover]:bg-paper"
      :class="[plain ? '' : '[&_th]:bg-panel', strong ? '[&_th]:text-ink' : '[&_th]:text-muted']"><slot /></table>
  </div>
</template>

