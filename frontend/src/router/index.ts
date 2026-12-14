import { createRouter, createWebHistory, type RouteLocationNormalized } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'
import MoviesView from '../views/MoviesView.vue'
import MovieView from '../views/MovieView.vue'
import MovieFormView from '../views/MovieFormView.vue'
import CompareView from '../views/CompareView.vue'
import SearchView from '../views/SearchView.vue'
import FavoritesView from '../views/FavoritesView.vue'
import RemoveFavoriteView from '../views/RemoveFavoriteView.vue'
import RemoveReviewView from '../views/RemoveReviewView.vue'
import RecommendationsView from '../views/RecommendationsView.vue'
import MyRatingsView from '../views/MyRatingsView.vue'
import AdminDashboardView from '../views/AdminDashboardView.vue'
import MovieCreateView from '../views/MovieCreateView.vue'
import MovieEditView from '../views/MovieEditView.vue'
import MovieDeleteView from '../views/MovieDeleteView.vue'
import GenresView from '../views/GenresView.vue'
import RolesView from '../views/RolesView.vue'
import DescriptionEditView from '../views/DescriptionEditView.vue'
import ActorsView from '../views/ActorsView.vue'
import CommentModerationView from '../views/CommentModerationView.vue'
import PopularityReportView from '../views/PopularityReportView.vue'
import ActorEditFormView from '../views/ActorEditFormView.vue'
import ModerationView from '../views/ModerationView.vue'
import CommentApprovalFormView from '../views/CommentApprovalFormView.vue'
import CommentHidingFormView from '../views/CommentHidingFormView.vue'
import ProfileView from '../views/ProfileView.vue'
import RecommendMovieView from '../views/RecommendMovieView.vue'
import { findMovie, loadMovies } from '../data/movies'
import { isLoggedIn } from '../data/auth'

const movieExists = async (to: RouteLocationNormalized) => {
  await loadMovies()
  return findMovie(to.params.id) ? true : '/filmai'
}

// Pages that save data for the user: send guests to the login page and back afterwards
const loggedIn = (to: RouteLocationNormalized) =>
  isLoggedIn.value ? true : { path: '/prisijungimas', query: { redirect: to.fullPath } }

const movieForm = (action: string, mode: string) => ({
  path: `/filmai/:id/${action}`,
  name: mode,
  component: MovieFormView,
  props: (route: RouteLocationNormalized) => ({ id: route.params.id, mode }),
  beforeEnter: [loggedIn, movieExists],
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
    { path: '/filmai/:id/rekomenduoti', name: 'recommend', component: RecommendMovieView, props: true, beforeEnter: [loggedIn, movieExists] },
    { path: '/paieska', name: 'search', component: SearchView },
    { path: '/megstami', name: 'favorites', component: FavoritesView, beforeEnter: loggedIn },
    { path: '/megstami/:id/pasalinti', name: 'remove-favorite', component: RemoveFavoriteView, props: true, beforeEnter: [loggedIn, movieExists] },
    { path: '/profilis', name: 'profile', component: ProfileView, beforeEnter: loggedIn },
    { path: '/rekomendacijos', name: 'recommendations', component: RecommendationsView, beforeEnter: loggedIn },
    { path: '/mano-vertinimai', name: 'my-reviews', component: MyRatingsView, beforeEnter: loggedIn },
    { path: '/mano-vertinimai/:id/vertinimas/pasalinti', name: 'remove-rating', component: RemoveReviewView, props: true, beforeEnter: [loggedIn, movieExists] },
    { path: '/mano-vertinimai/:id/komentaras/:commentId/pasalinti', name: 'remove-comment', component: RemoveReviewView, props: true, beforeEnter: [loggedIn, movieExists] },

    // Administravimas 
    { path: '/administravimas', name: 'admin', component: AdminDashboardView },
    { path: '/administravimas/filmai/naujas', name: 'admin-movie-create', component: MovieCreateView },
    { path: '/administravimas/filmai/redaguoti', name: 'admin-movie-edit', component: MovieEditView },
    { path: '/administravimas/filmai/trinti', name: 'admin-movie-delete', component: MovieDeleteView },
    { path: '/administravimas/zanrai', name: 'admin-genres', component: GenresView },
    { path: '/administravimas/vaidmenys', name: 'admin-roles', component: RolesView },

    // Moderavimas
    { path: '/moderavimas', name: 'moderation', component: ModerationView },
    { path: '/moderavimas/ataskaitos', name: 'moderation-reports', component: PopularityReportView },
    { path: '/moderavimas/aktoriai', name: 'moderation-actors', component: ActorsView },
    { path: '/moderavimas/aktoriai/:id/koreguoti', name: 'moderation-actor-edit', component: ActorEditFormView, props: true },
    { path: '/moderavimas/aprasymai', name: 'moderation-descriptions', component: DescriptionEditView },
    { path: '/moderavimas/komentarai', name: 'moderation-comments', component: CommentModerationView },
    { path: '/moderavimas/komentarai/:id/tvirtinimas', name: 'moderation-approval', component: CommentApprovalFormView, props: true },
    { path: '/moderavimas/komentarai/:id/slepimas', name: 'moderation-hiding', component: CommentHidingFormView, props: true },
    // Senieji adresai
    { path: '/administravimas/ataskaitos', redirect: '/moderavimas/ataskaitos' },
    { path: '/administravimas/aktoriai', redirect: '/moderavimas/aktoriai' },
    { path: '/administravimas/aktoriai/:id/koreguoti', redirect: (to) => `/moderavimas/aktoriai/${to.params.id}/koreguoti` },
    { path: '/administravimas/aprasymai', redirect: '/moderavimas/aprasymai' },
    { path: '/moderavimas/tvirtinimas', redirect: '/moderavimas/komentarai' },
    { path: '/moderavimas/netinkami', redirect: '/moderavimas/komentarai' },
    { path: '/moderavimas/netinkami/:id/slepimas', redirect: (to) => `/moderavimas/komentarai/${to.params.id}/slepimas` },
    { path: '/moderavimas/slepimas', redirect: '/moderavimas/komentarai' },
  ],
})
