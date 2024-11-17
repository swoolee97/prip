<script setup>
import RecommendationCard from "@/components/RecommendationCard.vue";
import InputBox from "@/components/InputBox.vue";
import regions from "@/data/regions.js";
import { ref } from "vue";
import { decomposeHangeul } from "@/utils/hangeul.js"; // 한글 분리 함수
import { useRouter } from "vue-router";

const router = useRouter();
const filteredRegions = ref([...regions]); // 필터링된 결과

function navigateToPlanList(region) {
  router.push({ name: "plans", query: { region } }); // 쿼리 파라미터로 전달
}

function handleSearch(query) {
  if (!query) {
    filteredRegions.value = [...regions]; // 검색어가 없으면 전체 표시
    return;
  }

  const decomposedQuery = decomposeHangeul(query); // 검색어 분리
  filteredRegions.value = regions.filter((region) => {
    const decomposedLocation = decomposeHangeul(region.location); // 지역 이름 분리
    const decomposedTitle = decomposeHangeul(region.title); // 지역 제목 분리
    return (
      decomposedLocation.includes(decomposedQuery) ||
      decomposedTitle.includes(decomposedQuery)
    );
  });
}
</script>

<template>
  <div class="main-container">
    <h1 class="heading">어디로 여행을 떠나실건가요?</h1>

    <InputBox @search="handleSearch" />

    <div class="card-container">
      <RecommendationCard
        v-for="(place, index) in filteredRegions"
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
