<script setup lang="ts">
defineProps<{ plain?: boolean; strong?: boolean }>()
</script>

<template>
  <div class="table-wrap" :class="{ plain, strong }">
    <table><slot /></table>
  </div>
</template>

<style scoped>
.table-wrap { background: #fff; border: 1px solid var(--border); overflow-x: auto; }
table { width: 100%; border-collapse: collapse; text-align: left; }
.table-wrap :deep(th) { padding: 22px 23px; font-weight: 400; color: var(--muted); background: var(--panel); }
.table-wrap :deep(td) { padding: 23px 23px; border-top: 1px solid var(--border); }
.plain :deep(th) { background: transparent; font-size: 13px; }
.plain :deep(td) { padding: 21px 23px; }
.strong :deep(th) { color: var(--text); }
</style>
