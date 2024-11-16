<script setup>
import RecommendationCard from "@/components/RecommendationCard.vue";
import InputBox from "@/components/InputBox.vue";
import { useRouter } from "vue-router";
import regions from "@/data/regions.js"; // 지역 데이터 import

const router = useRouter();

function navigateToPlanList(region) {
  // 클릭한 지역으로 이동
  router.push({ name: "plans", params: { region } });
}
</script>

<template>
  <div class="main-container">
    <h1 class="heading">어디로 여행을 떠나실건가요?</h1>

    <InputBox />

    <div class="card-container">
      <RecommendationCard
        v-for="(place, index) in regions"
        :key="index"
        :title="place.title"
        :location="place.location"
        :imageUrl="place.imageUrl"
        :isNew="place.isNew"
        @click="navigateToPlanList(place.title)"
      />
    </div>
  </div>
</template>

<style scoped>
.main-container {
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
  grid-template-columns: repeat(4, 1fr);
  gap: 1.5rem;
  justify-items: center;
  max-width: 1200px;
  width: 100%;
}
</style>
