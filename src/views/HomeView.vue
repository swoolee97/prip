<!-- views/HomeView.vue -->
<script setup>
import RecommendationCard from "@/components/RecommendationCard.vue";
</script>

<template>
  <div class="home-container">
    <h1 class="heading">어디로 여행을 떠나실건가요?</h1>

    <div class="card-container">
      <RecommendationCard
        v-for="i in 18"
        :key="i"
        :title="`추천 여행지 ${i}`"
      />
    </div>
  </div>
</template>

<style scoped>
.home-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding-top: 2rem;
}

.heading {
  font-size: 2rem;
  margin-bottom: 2rem;
}

.card-container {
  display: grid;
  grid-template-columns: repeat(3, 1fr); /* 3열로 설정 */
  gap: 1rem;
  justify-items: center;
  width: 100%; /* 카드가 중앙에 정렬되도록 설정 */
  max-width: 1200px; /* 전체 컨테이너의 최대 너비 제한 */
}
</style>
