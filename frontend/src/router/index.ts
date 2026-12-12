import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'
import PlaceholderView from '../views/PlaceholderView.vue'

const placeholder = (path: string, name: string, title: string) => ({
  path,
  name,
  component: PlaceholderView,
  props: { title },
})

export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', name: 'home', component: HomeView },
    { path: '/prisijungimas', name: 'login', component: LoginView },
    { path: '/registracija', name: 'register', component: RegisterView },
    placeholder('/filmai', 'movies', 'Filmų sąrašas'),
    placeholder('/paieska', 'search', 'Paieška'),
    placeholder('/megstami', 'favorites', 'Mėgstami filmai'),
    placeholder('/profilis', 'profile', 'Redaguoti profilį'),
    placeholder('/rekomendacijos', 'recommendations', 'Rekomendacijos'),
    placeholder('/mano-vertinimai', 'my-reviews', 'Mano komentarai ir vertinimai'),
    placeholder('/administravimas', 'admin', 'Administravimas'),
    placeholder('/moderavimas', 'moderation', 'Moderavimas'),
  ],
})