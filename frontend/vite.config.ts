import { defineConfig } from 'vitest/config'
import react from '@vitejs/plugin-react'

export default defineConfig({
  // Must match server.servlet.context-path in application.yaml
  base: '/kalabalik/',
  plugins: [react()],
  server: {
    proxy: {
      '/kalabalik/api': 'http://127.0.0.1:8080',
    },
  },
  test: {
    environment: 'jsdom',
    setupFiles: ['./src/test/setup.ts'],
  },
})
