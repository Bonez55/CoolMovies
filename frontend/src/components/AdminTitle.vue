<script setup lang="ts">
import { useRouter } from 'vue-router'

defineProps<{ title: string }>()
const router = useRouter()
</script>

<template>
  <p class="eyebrow">Valdymas</p>
  <div class="row">
    <h1 class="page-title">{{ title }}</h1>
    <button type="button" class="btn" @click="router.back()">Atgal</button>
  </div>
</template>

<style scoped>
/* .page-title in main.css carries margin: 14px 0 64px; move it to the row so the button centres on the heading */
.row { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 16px; margin: 14px 0 64px; }
.page-title { margin: 0; }
.btn { min-width: 143px; }
@media (max-width: 900px) { .row { margin-bottom: 32px; } }
</style>
