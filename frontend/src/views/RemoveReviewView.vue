<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import SideLayout from '../components/SideLayout.vue'
import { isLoggedIn } from '../data/auth'
import { findMovie } from '../data/movies'
import { deleteComment, saveRating } from '../data/reviews'

// «boundary» „Šalinimo patvirtinimo langas": with commentId it deletes the comment, without it the rating
const props = defineProps<{ id: string; commentId?: string }>()
const router = useRouter()
const error = ref('')
const busy = ref(false)
const what = computed(() => (props.commentId ? 'komentarą' : 'įvertinimą'))

async function remove() {
  if (busy.value) return
  busy.value = true
  error.value = ''
  try {
    if (props.commentId) await deleteComment(Number(props.commentId))
    else await saveRating(Number(props.id), null)
    router.push('/mano-vertinimai')
  } catch (e) {
    if (!isLoggedIn.value) router.push('/prisijungimas')
    else error.value = (e as Error).message
  } finally {
    busy.value = false
  }
}
</script>

<template>
  <PageTitle title="Patvirtinimo langas" />
  <SideLayout :heading="`Pašalinti ${what}?`" :slogan="['Jūsų nuomonė.', 'Jūsų pasirinkimas.']">
    <p class="text-muted">Ar tikrai norite pašalinti savo {{ what }} filmui „{{ findMovie(props.id)?.title }}“?</p>
    <p class="mt-6 text-sm text-muted">Vėliau galėsite filmą {{ commentId ? 'pakomentuoti' : 'įvertinti' }} iš naujo.</p>
    <div class="mt-8 flex flex-wrap gap-3">
      <button class="btn btn-primary" :disabled="busy" @click="remove">Taip, pašalinti</button>
      <RouterLink to="/mano-vertinimai" class="btn">Atšaukti</RouterLink>
    </div>
    <p v-if="error" class="mt-4 font-semibold text-red-700" role="alert">{{ error }}</p>
    <template #note>Tvarkykite savo vertinimus ir komentarus vienoje vietoje.</template>
  </SideLayout>
</template>
