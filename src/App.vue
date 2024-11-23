<script>
import Header from "@/components/common/Header.vue";
import { useAuthStore } from "@/stores/auth";
import "./assets/main.css"; // 전역 CSS 파일 import

export default {
  name: "App",
  components: {
    Header,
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
  </div>
</template>

<style scoped></style>
