<script>
import Header from "@/components/common/Header.vue";
import './assets/main.css'; // 전역 CSS 파일 import
export default {
  name: "App",
  components: {
    Header,
  },
};
</script>

<template>
  <div>
    <Header></Header>
    <div style="padding-top: 1.5rem;">
      <RouterView />
    </div>
  </div>
</template>

<style scoped>

</style>
