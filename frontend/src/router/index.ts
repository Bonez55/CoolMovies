import { createRouter, createWebHistory, type RouteLocationNormalized } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'
import PlaceholderView from '../views/PlaceholderView.vue'
import MoviesView from '../views/MoviesView.vue'
import MovieView from '../views/MovieView.vue'
import MovieFormView from '../views/MovieFormView.vue'
import CompareView from '../views/CompareView.vue'
import SearchView from '../views/SearchView.vue'
import FavoritesView from '../views/FavoritesView.vue'
import RemoveFavoriteView from '../views/RemoveFavoriteView.vue'
import RecommendationsView from '../views/RecommendationsView.vue'
import MyRatingsView from '../views/MyRatingsView.vue'
import AdminDashboardView from '../views/admin/AdminDashboardView.vue'
import MovieCreateView from '../views/admin/MovieCreateView.vue'
import MovieEditView from '../views/admin/MovieEditView.vue'
import GenresView from '../views/admin/GenresView.vue'
import RolesView from '../views/admin/RolesView.vue'
import DescriptionEditView from '../views/admin/DescriptionEditView.vue'
import ActorsView from '../views/admin/ActorsView.vue'
import CommentModerationView from '../views/admin/CommentModerationView.vue'
import CommentApprovalView from '../views/admin/CommentApprovalView.vue'
import CommentHidingView from '../views/admin/CommentHidingView.vue'
import ReportsView from '../views/admin/ReportsView.vue'
import { findMovie } from '../data/movies'

const placeholder = (path: string, name: string, title: string) => ({
  path,
  name,
  component: PlaceholderView,
  props: { title },
})

const movieExists = (to: RouteLocationNormalized) => (findMovie(to.params.id) ? true : '/filmai')

const movieForm = (action: string, mode: string) => ({
  path: `/filmai/:id/${action}`,
  name: mode,
  component: MovieFormView,
  props: (route: RouteLocationNormalized) => ({ id: route.params.id, mode }),
  beforeEnter: movieExists,
})

export default createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', name: 'home', component: HomeView },
    { path: '/prisijungimas', name: 'login', component: LoginView },
    { path: '/registracija', name: 'register', component: RegisterView },
    { path: '/filmai', name: 'movies', component: MoviesView },
    { path: '/filmai/palyginti', name: 'compare', component: CompareView },
    { path: '/filmai/:id', name: 'movie', component: MovieView, props: true, beforeEnter: movieExists },
    movieForm('vertinti', 'rate'),
    movieForm('komentuoti', 'comment'),
    movieForm('rekomenduoti', 'recommend'),
    { path: '/paieska', name: 'search', component: SearchView },
    { path: '/megstami', name: 'favorites', component: FavoritesView },
    { path: '/megstami/:id/pasalinti', name: 'remove-favorite', component: RemoveFavoriteView, props: true, beforeEnter: movieExists },
    placeholder('/profilis', 'profile', 'Redaguoti profilį'),
    { path: '/rekomendacijos', name: 'recommendations', component: RecommendationsView },
    { path: '/mano-vertinimai', name: 'my-reviews', component: MyRatingsView },

    // Administravimas
    { path: '/administravimas', name: 'admin', component: AdminDashboardView },
    { path: '/administravimas/filmai/naujas', name: 'admin-movie-create', component: MovieCreateView },
    { path: '/administravimas/filmai/redaguoti', name: 'admin-movie-edit', component: MovieEditView },
    { path: '/administravimas/zanrai', name: 'admin-genres', component: GenresView },
    { path: '/administravimas/vaidmenys', name: 'admin-roles', component: RolesView },
    { path: '/administravimas/aprasymai', name: 'admin-descriptions', component: DescriptionEditView },
    { path: '/administravimas/aktoriai', name: 'admin-actors', component: ActorsView },
    { path: '/administravimas/ataskaitos', name: 'admin-reports', component: ReportsView },

    // Moderavimas
    { path: '/moderavimas', name: 'moderation', component: CommentModerationView },
    { path: '/moderavimas/tvirtinimas', name: 'moderation-approval', component: CommentApprovalView },
    { path: '/moderavimas/slepimas', name: 'moderation-hiding', component: CommentHidingView },
  ],
})
