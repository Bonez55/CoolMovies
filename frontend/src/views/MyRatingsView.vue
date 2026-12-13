<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageTitle from '../components/PageTitle.vue'
import DataTable from '../components/DataTable.vue'
import RatingPicker from '../components/RatingPicker.vue'
import CommentPicker from '../components/CommentPicker.vue'
import { addComment, editComment, getMyReviews, saveRating } from '../data/reviews'

interface Row { id: number; title: string; rating: number | null; comment: string; commentId: number | null }

const router = useRouter()
const rows = ref<Row[]>([])

onMounted(async () => {
  try {
    rows.value = (await getMyReviews()).map((r) => ({
      id: r.movieId,
      title: r.title,
      rating: r.rating,
      comment: r.comment ?? '',
      commentId: r.commentId,
    }))
  } catch (e) {
    alert((e as Error).message)
  }
})

// The pickers save immediately; on failure the old value comes back. Removing is confirmed in its own window.
async function setRating(r: Row, value: number | null) {
  if (value === null) return router.push(`/mano-vertinimai/${r.id}/vertinimas/pasalinti`)
  const old = r.rating
  r.rating = value
  try {
    r.rating = await saveRating(r.id, value, old !== null)
  } catch (e) {
    r.rating = old
    alert((e as Error).message)
  }
}

async function setComment(r: Row, value: string) {
  const old = r.comment
  if (value === old) return
  if (!value) return router.push(`/mano-vertinimai/${r.id}/komentaras/${r.commentId}/pasalinti`)
  r.comment = value
  try {
    if (r.commentId !== null) {
      await editComment(r.commentId, value)
    } else {
      r.commentId = (await addComment(r.id, value)).id
    }
  } catch (e) {
    r.comment = old
    alert((e as Error).message)
  }
}
</script>

<template>
  <PageTitle title="Mano vertinimai" />

  <div class="mb-6 flex flex-wrap items-center justify-between gap-3">
    <h2 class="text-xl font-bold">Jūsų veikla vienoje vietoje</h2>
    <RouterLink to="/filmai" class="btn btn-primary">Rasti filmą</RouterLink>
  </div>

  <DataTable plain>
    <thead>
      <tr>
        <th>Filmas</th>
        <th>Mano įvertinimas</th>
        <th>Komentaras</th>
        <th>Veiksmai</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="r in rows" :key="r.id">
        <td class="font-semibold">{{ r.title }}</td>
        <td><RatingPicker :model-value="r.rating" @update:model-value="setRating(r, $event)" /></td>
        <td><CommentPicker :model-value="r.comment" @update:model-value="setComment(r, $event)" /></td>
        <td><RouterLink :to="`/filmai/${r.id}`" class="btn">Peržiūrėti</RouterLink></td>
      </tr>
    </tbody>
  </DataTable>
</template>

