<!-- views/HomeView.vue -->
<script setup>
import RecommendationCard from "@/components/RecommendationCard.vue";
import InputBox from "@/components/InputBox.vue";
// import good_eye_deer from "@/assets/images/good_eye_deer.jpg";

</script>

<template>
  <div class="main-container">
    <h1 class="heading">어디로 여행을 떠나실건가요?</h1>

    <InputBox />

    <div class="filter-tabs">
    </div>

    <div class="card-container">
      <RecommendationCard
        v-for="(place, index) in places"
        :key="index"
        :title="place.title"
        :location="place.location"
        :imageUrl="place.imageUrl"
        :isNew="place.isNew"
      />
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      places: [
        { title: "OSAKA", location: "일본 오사카", imageUrl: "good_eye_deer.jpg", isNew: true },
        { title: "TOKYO", location: "일본 도쿄", imageUrl: "good_eye_deer.jpg", isNew: true },
        { title: "FUKUOKA", location: "일본 후쿠오카", imageUrl: "good_eye_deer.jpg", isNew: false },
        { title: "JEJU", location: "대한민국 제주", imageUrl: "good_eye_deer.jpg", isNew: false },
        // 추가 여행지
      ],
    };
  },
};
</script>

<style scoped>

.heading {
  font-size: 2rem;
  margin-bottom: 2rem;
}

.filter-tabs {
  display: flex;
  gap: 1rem;
  margin-bottom: 1rem;
}

.tab {
  font-size: 1rem;
  color: #999;
  cursor: pointer;
}

.tab.active {
  color: #333;
  font-weight: bold;
  border-bottom: 2px solid #333;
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
