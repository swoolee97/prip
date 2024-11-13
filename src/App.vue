<script>
import Header from "@/components/Header.vue";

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
    <RouterView />
  </div>
</template>

<style>
#app {
  padding-top: 60px; /* 네비게이션 바의 높이만큼 패딩을 추가하여 콘텐츠와 겹치지 않도록 설정 */
}
</style>
