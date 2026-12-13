<script setup lang="ts">
import { useRouter } from 'vue-router'
import { MOCK } from '../data/mockMode'

defineProps<{ title: string }>()
const router = useRouter()
</script>

<template>
  <div class="mb-8 mt-8 flex flex-wrap items-end justify-between gap-4">
    <div>
      <p class="eyebrow">Valdymas</p>
      <h1 class="page-title !my-0">{{ title }}</h1>
    </div>
    <button type="button" class="btn" @click="router.back()">Atgal</button>
  </div>
</template>

