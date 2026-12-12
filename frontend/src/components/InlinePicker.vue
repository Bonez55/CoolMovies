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
  <button ref="trigger" type="button" class="trigger" aria-haspopup="dialog" :aria-expanded="open" @click="open ? close() : show()">
    <slot />
  </button>

  <Teleport to="body">
    <div v-if="open" ref="pop" class="popover" role="dialog" :aria-label="caption" :style="pos">
      <p class="caption">{{ caption }}</p>
      <slot name="popover" :close="close" />
    </div>
  </Teleport>
</template>

<style scoped>
.trigger {
  padding: 0; border: 0; background: none; color: var(--blue); font: inherit;
  text-decoration: underline; text-align: left; cursor: pointer;
}
.popover {
  position: fixed; z-index: 100; max-width: calc(100vw - 32px);
  padding: 10px 12px 12px; background: #fff; border: 1px solid var(--border);
  box-shadow: 0 8px 24px rgba(23, 33, 43, .12);
}
.caption { color: var(--muted); font-size: 13px; margin-bottom: 6px; }

/* shared look for the buttons rendered inside the popover */
:slotted(.pick-btn) {
  height: 40px; padding: 0 8px; border: 1px solid var(--border); background: var(--bg);
  color: var(--text); font: inherit; cursor: pointer;
}
:slotted(.pick-btn:hover) { border-color: var(--blue); }
:slotted(.pick-btn.active) { border-color: var(--blue); background: #eaf0fd; }
:slotted(.pick-btn.danger) { color: #b42318; }
:slotted(.pick-btn:disabled) { opacity: .5; cursor: not-allowed; }
:slotted(.pick-btn.primary) { background: var(--blue); border-color: var(--blue); color: #fff; }
</style>
