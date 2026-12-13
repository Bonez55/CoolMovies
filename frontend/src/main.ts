import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { loadMovies } from './data/movies'
import './assets/tailwind.css'

// Films first, so that pages such as /filmai/5 can be opened directly
loadMovies().then(() => createApp(App).use(router).mount('#app'))