import { reactive } from 'vue'
import type { MovieDTO } from './movies'

// Same status values as the backend's CommentStatus enum
export const PENDING = 'LAUKIA'
export const APPROVED = 'PATVIRTINTAS'
export const HIDDEN = 'PASLEPTAS'

export const MOCK_GENRES = [
  { id: 1, name: 'Drama', description: null },
  { id: 2, name: 'Mokslinė fantastika', description: null },
  { id: 3, name: 'Trileris', description: null },
  { id: 4, name: 'Komedija', description: null },
  { id: 5, name: 'Kriminalinis', description: null },
  { id: 6, name: 'Romantika', description: null },
]

export const MOCK_MOVIES: MovieDTO[] = [
  { id: 1, title: 'Pradžia', releaseYear: 2010, averageRating: 8.8, genres: ['Mokslinė fantastika', 'Trileris'], genreIds: [2, 3], posterUrl: null,
    description: 'Vagis, įsiskverbiantis į žmonių sapnus, gauna užduotį ne pavogti, o įdėti idėją.', actors: ['Leonardo DiCaprio', 'Marion Cotillard'] },
  { id: 2, title: 'Matrica', releaseYear: 1999, averageRating: 8.7, genres: ['Mokslinė fantastika'], genreIds: [2], posterUrl: null,
    description: '', actors: ['Keanu Reeves', 'Carrie-Anne Moss'] },
  { id: 3, title: 'Tarpžvaigždinis', releaseYear: 2014, averageRating: 8.6, genres: ['Drama', 'Mokslinė fantastika'], genreIds: [1, 2], posterUrl: null,
    description: 'Astronautų komanda leidžiasi per kirmino duobę ieškoti naujų namų žmonijai.', actors: ['Matthew McConaughey'] },
  { id: 4, title: 'Parazitai', releaseYear: 2019, averageRating: 8.5, genres: ['Trileris', 'Komedija'], genreIds: [3, 4], posterUrl: null,
    description: '', actors: ['Song Kang-ho'] },
  { id: 5, title: 'Amelija', releaseYear: 2001, averageRating: 8.3, genres: ['Komedija', 'Romantika'], genreIds: [4, 6], posterUrl: null,
    description: 'Paryžiaus padavėja slapčia keičia aplinkinių gyvenimus smulkiais gerumo darbais.', actors: ['Audrey Tautou'] },
  { id: 6, title: 'Krikštatėvis', releaseYear: 1972, averageRating: 9.2, genres: ['Drama', 'Kriminalinis'], genreIds: [1, 5], posterUrl: null,
    description: '', actors: ['Al Pacino'] },
]

export const MOCK_ACTORS = [
  { id: 1, name: 'Leonardo DiCaprio', biography: 'Amerikiečių aktorius ir prodiuseris, žinomas dėl vaidmenų Skorsezės ir Nolano filmuose.' },
  { id: 2, name: 'Marion Cotillard', biography: 'Prancūzų aktorė, Oskaro laureatė už vaidmenį filme „Gyvenimas rožinėje šviesoje“.' },
  { id: 3, name: 'Keanu Reeves', biography: 'Kanadiečių aktorius, labiausiai žinomas iš „Matricos“ ir „Džono Viko“ serijų.' },
  { id: 4, name: 'Carrie-Anne Moss', biography: 'Kanadiečių aktorė, Trinity vaidmens „Matricoje“ atlikėja.' },
  { id: 5, name: 'Matthew McConaughey', biography: 'Teksasiečių aktorius, Oskaro laureatas už „Dallaso pirkėjų klubą“.' },
  { id: 6, name: 'Song Kang-ho', biography: 'Pietų Korėjos aktorius, daugelio Bong Joon-ho filmų veidas.' },
  { id: 7, name: 'Audrey Tautou', biography: '' },
  { id: 8, name: 'Al Pacino', biography: 'Amerikiečių aktorius, Maiklo Korleonės vaidmens atlikėjas.' },
]

export interface MockComment {
  id: number
  movieId: number
  username: string
  text: string
  status: string
  reason: string | null
  createdAt: string
}

export const mockComments = reactive<MockComment[]>([
  // Laukia patvirtinimo
  { id: 1, movieId: 1, username: 'Jonas', text: 'Pabaiga privertė abejoti viskuo, ką mačiau. Puikus filmas!', status: PENDING, reason: null, createdAt: '2026-12-12' },
  { id: 2, movieId: 3, username: 'Rūta', text: 'Muzika Hanso Cimerio — geriausia, ką girdėjau kine šiais metais.', status: PENDING, reason: null, createdAt: '2026-12-12' },
  { id: 3, movieId: 4, username: 'Tomas', text: 'Pirma pusė juokinga, antra — visiškai kitokia. Verta žiūrėti nežinant siužeto.', status: PENDING, reason: null, createdAt: '2026-12-11' },
  { id: 4, movieId: 5, username: 'Gintarė', text: 'Amelija — mano mėgstamiausias filmas rudens vakarams.', status: PENDING, reason: null, createdAt: '2026-12-11' },
  { id: 5, movieId: 2, username: 'Mantas', text: 'Rimtai, kas čia rašo scenarijus? Tinka tik kvailiams.', status: PENDING, reason: null, createdAt: '2026-12-10' },
  // Pažymėti kaip netinkami (matomi arba paslėpti)
  { id: 6, movieId: 6, username: 'Darius', text: 'Pabaigoje žūsta Sonis, o Maiklas tampa naujuoju krikštatėviu. Pasimatysim kitam filme!', status: APPROVED, reason: 'Spoileriai', createdAt: '2026-12-09' },
  { id: 7, movieId: 2, username: 'Ieva', text: 'Žiūrėk nemokamai: kinas-pigiai.example/matrica 🔥🔥🔥', status: APPROVED, reason: 'Šlamštas', createdAt: '2026-12-09' },
  { id: 8, movieId: 4, username: 'Karolis', text: 'Kas mėgsta šitą filmą, tas debilas.', status: APPROVED, reason: 'Įžeidžianti kalba', createdAt: '2026-12-08' },
  { id: 9, movieId: 1, username: 'Austėja', text: 'Visi aktoriai čia — vienas prastesnis už kitą, o režisierius turėtų iš kino pasitraukti.', status: HIDDEN, reason: 'Įžeidžianti kalba', createdAt: '2026-12-07' },
  { id: 10, movieId: 3, username: 'Lukas', text: 'Pirkite kriptovaliutą dabar!!! Rašykite privačiai.', status: HIDDEN, reason: 'Šlamštas', createdAt: '2026-12-06' },
  { id: 11, movieId: 5, username: 'Monika', text: 'Gražus filmas, bet pabaiga kiek nuspėjama.', status: APPROVED, reason: null, createdAt: '2026-12-05' },
])

export const MOCK_REPORT = [
  { movieTitle: 'Krikštatėvis', averageRating: 9.2, totalComments: 14 },
  { movieTitle: 'Pradžia', averageRating: 8.8, totalComments: 21 },
  { movieTitle: 'Matrica', averageRating: 8.7, totalComments: 18 },
  { movieTitle: 'Tarpžvaigždinis', averageRating: 8.6, totalComments: 12 },
  { movieTitle: 'Parazitai', averageRating: 8.5, totalComments: 9 },
  { movieTitle: 'Amelija', averageRating: 8.3, totalComments: 7 },
]

export const unsupported = () =>
  Promise.reject(new Error('Serveris šios funkcijos kol kas nepalaiko.'))
