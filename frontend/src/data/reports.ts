import { api } from './auth'
import { MOCK } from './mockMode'
import { MOCK_REPORT } from './adminMock'

/** Mirrors the backend's PopularityReportDTO. */
export interface PopularityRow {
  movieTitle: string
  averageRating: number | null // the backend sends 0.0 for films without ratings
  totalComments: number // approved comments only
}

/*
 * Backend check: GET /api/moderator/reports/popularity returns one row per film and takes no
 * parameters, so the report has no period, view count or rating count.
 */
export async function loadPopularityReport(): Promise<PopularityRow[]> {
  const rows = MOCK ? MOCK_REPORT : await api<PopularityRow[]>('GET', '/api/moderator/reports/popularity')
  return rows
    .map((r) => ({ ...r, averageRating: r.averageRating || null }))
    .sort((a, b) => (b.averageRating ?? 0) - (a.averageRating ?? 0) || b.totalComments - a.totalComments)
}

const cell = (v: string | number) => `"${String(v).replace(/"/g, '""')}"`

/** CSV with a BOM so Excel reads the Lithuanian letters correctly. */
export function popularityCsv(rows: PopularityRow[]) {
  const head = ['Filmas', 'Vidurkis', 'Patvirtinti komentarai']
  const body = rows.map((r) => [r.movieTitle, r.averageRating?.toFixed(1) ?? '', r.totalComments])
  return '\ufeff' + [head, ...body].map((line) => line.map(cell).join(',')).join('\r\n')
}

export function downloadText(filename: string, text: string, type = 'text/csv;charset=utf-8') {
  const url = URL.createObjectURL(new Blob([text], { type }))
  const a = Object.assign(document.createElement('a'), { href: url, download: filename })
  a.click()
  URL.revokeObjectURL(url)
}
