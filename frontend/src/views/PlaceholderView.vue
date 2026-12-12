<script setup lang="ts">
defineProps({ title: { type: String, required: true } })
</script>

<template>
  <h1 class="page-title">{{ title }}</h1>
  <p>Šis puslapis dar kuriamas.</p>
</template>