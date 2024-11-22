import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// https://vite.dev/config/
export default defineConfig({
  plugins: [
    vue(),
  ],
  server: {
    proxy: {
      '/api/plan': {
        target: 'http://localhost:8080', // 백엔드 서버 주소
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/plan/, '/plan'),
      },
      "/api/place": {
        target: "http://localhost:8080", // 백엔드 서버 주소
        changeOrigin: true,
      },
      "/api/qna": {
        target: "http://localhost:8080", // 백엔드 서버 주소
        changeOrigin: true,
      },
    },
    historyApiFallback: true, // 히스토리 모드 지원
  },
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    },
  },
})
