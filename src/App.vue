<script>
import Header from "@/components/common/Header.vue";
import { useAuthStore } from "@/stores/auth";
import ChatBot from "@/components/common/ChatBot.vue";
import "./assets/main.css"; // 전역 CSS 파일 import

export default {
  name: "App",
  components: {
    Header,
    ChatBot,
  },
  async mounted() {
    const authStore = useAuthStore();
    await authStore.initializeAuth(); // 새로고침 시 초기화
  },
};
</script>

<template>
  <div>
    <Header></Header>
    <div style="padding-top: 1.5rem">
      <RouterView />
    </div>
    <ChatBot />
  </div>
</template>

<style scoped></style>
