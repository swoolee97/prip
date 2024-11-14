<!-- views/BoardView.vue -->
<template>
  <div class="main-container">
    <h1>지역별 게시판</h1>
    <p>여행자들과 소통하고 정보를 공유하세요.</p>
  </div>
</template>

<script>
export default {
  name: "BoardView",
};
</script>

<style scoped>
.main-container {
  display: flex;
  flex-direction: column;
  align-items: center; /* 수직 방향 중앙 정렬 */
  text-align: center;
  padding-top: 2rem;
}
</style>