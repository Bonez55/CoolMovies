import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'
import tailwindcss from '@tailwindcss/vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue(), tailwindcss()],
  server: {
    proxy: {
      // In Docker the backend is another container, given by BACKEND_URL (compose.yaml)
      '/api': process.env.BACKEND_URL ?? 'http://localhost:8080',
    },
  },
})
