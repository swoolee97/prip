import { fileURLToPath, URL } from "node:url";

import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue()],
  server: {
    proxy: {
      "/api/plan": {
        // 계획 api
        target: "http://localhost:8080",
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/plan/, "/plan"),
      },
      "/api/place": {
        target: "http://localhost:8080", // place api
        changeOrigin: true,
      },
      "/api/auth": {
        target: "http://localhost:8080", // auth api
        changeOrigin: true,
      },
      "/api/qna": {
        target: "http://localhost:8080", // qna api
        changeOrigin: true,
      },
      "/api/board": {
        target: "http://localhost:8080", // board api
        changeOrigin: true,
      },
      "/api/user": {
        target: "http://localhost:8080", // user api
        changeOrigin: true,
      },
      "/api/festival": {
        target: "http://localhost:8080", // 백엔드 서버 주소
        changeOrigin: true,
      },
      '/api/board': {
        target: 'http://localhost:8080', // 백엔드 서버 주소
        changeOrigin: true,
      },
      '/api/festival': {
        target: 'http://localhost:8080', // 백엔드 서버 주소
        changeOrigin: true,
      },
      "/api": {
        target: "http://localhost:8080", // 백엔드 서버 주소
        changeOrigin: true,
        // rewrite: (path) => path.replace(/^\/api/, ""), // '/api' 접두사를 제거하고 백엔드로 전달
      },
    },
    historyApiFallback: true, // 히스토리 모드 지원
  },
  resolve: {
    alias: {
      "@": fileURLToPath(new URL("./src", import.meta.url)),
    },
  },
});
