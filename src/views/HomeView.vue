<script setup>
import RecommendationCard from "@/components/RecommendationCard.vue";
import InputBox from "@/components/InputBox.vue";
</script>

<template>
  <div class="main-container">
    <h1 class="heading">어디로 여행을 떠나실건가요?</h1>

    <InputBox />

    <div class="card-container">
      <RecommendationCard
        v-for="(place, index) in places"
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

<script>
export default {
  data() {
    return {
      places: [
        {
          title: "OSAKA",
          location: "일본 오사카",
          imageUrl: "good_eye_deer.jpg",
          isNew: true,
        },
        {
          title: "TOKYO",
          location: "일본 도쿄",
          imageUrl: "good_eye_deer.jpg",
          isNew: true,
        },
        {
          title: "FUKUOKA",
          location: "일본 후쿠오카",
          imageUrl: "good_eye_deer.jpg",
          isNew: false,
        },
        {
          title: "JEJU",
          location: "대한민국 제주",
          imageUrl: "good_eye_deer.jpg",
          isNew: false,
        },
      ],
    };
  },
  methods: {
    navigateToPlanList(region) {
      // 클릭한 지역으로 이동
      this.$router.push({ name: "plans", params: { region } });
    },
  },
};
</script>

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
