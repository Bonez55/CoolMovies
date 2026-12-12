<script setup lang="ts">
import { nextTick, onBeforeUnmount, onMounted, ref, watch } from 'vue'

withDefaults(defineProps<{ caption?: string }>(), { caption: 'Pasirinkite – išsaugoma iškart' })
const emit = defineEmits<{ closed: [] }>()

const open = ref(false)
const trigger = ref<HTMLButtonElement | null>(null)
const pop = ref<HTMLElement | null>(null)
const pos = ref({ top: '0px', left: '0px' })

// The popover is teleported to <body> and positioned with `fixed`,
// so the table's overflow container never clips it.
async function show() {
  const r = trigger.value!.getBoundingClientRect()
  pos.value = { top: `${r.bottom + 8}px`, left: `${r.left}px` }
  open.value = true
  await nextTick()
  const p = pop.value
  if (!p) return
  const w = p.offsetWidth, h = p.offsetHeight
  const left = Math.max(16, Math.min(r.left, window.innerWidth - w - 16))
  const flip = r.bottom + 8 + h > window.innerHeight - 16 && r.top - h - 8 > 16
  pos.value = { top: `${flip ? r.top - h - 8 : r.bottom + 8}px`, left: `${left}px` }
}
const close = () => (open.value = false)

watch(open, (v) => { if (!v) emit('closed') })

function onDown(e: MouseEvent) {
  if (!open.value) return
  const t = e.target as Node
  if (!trigger.value?.contains(t) && !pop.value?.contains(t)) close()
}
function onKey(e: KeyboardEvent) {
  if (e.key === 'Escape' && open.value) { close(); trigger.value?.focus() }
}
function onScroll(e: Event) {
  if (open.value && !pop.value?.contains(e.target as Node)) close()
}

onMounted(() => {
  document.addEventListener('mousedown', onDown)
  document.addEventListener('keydown', onKey)
  window.addEventListener('scroll', onScroll, true)
  window.addEventListener('resize', close)
})
onBeforeUnmount(() => {
  document.removeEventListener('mousedown', onDown)
  document.removeEventListener('keydown', onKey)
  window.removeEventListener('scroll', onScroll, true)
  window.removeEventListener('resize', close)
})
</script>

<template>
  <button ref="trigger" type="button" class="cursor-pointer text-left font-medium text-accent underline underline-offset-4 hover:text-ink" aria-haspopup="dialog" :aria-expanded="open" @click="open ? close() : show()">
    <slot />
  </button>

  <Teleport to="body">
    <div v-if="open" ref="pop" class="fixed z-[100] max-w-[calc(100vw-2rem)] rounded-md border border-line bg-white p-3 shadow-md" role="dialog" :aria-label="caption" :style="pos">
      <p class="mb-2 text-sm text-muted">{{ caption }}</p>
      <slot name="popover" :close="close" />
    </div>
  </Teleport>
</template>

