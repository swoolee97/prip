<!-- components/RecommendationCard.vue -->
<template>
  <div class="recommendation-card">
    <img :src="imageUrl" alt="추천 여행지" />
    <div class="info">
      <span class="label">새로운 여행지</span>
      <h3>{{ title }}</h3>
      <p>{{ location }}</p>
    </div>
    <div v-if="isNew" class="new-badge">NEW</div>
  </div>
</template>

<script>
export default {
  name: "RecommendationCard",
  props: {
    title: String,
    location: String,
    imageUrl: String,
    isNew: Boolean,
  },
};
</script>

<style scoped>
.recommendation-card {
  position: relative;
  background-color: #fff;
  border-radius: 1rem;
  box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  max-width: 300px;
  width: 100%;
  text-align: center;
  cursor: pointer; /* 커서 모양을 손가락으로 변경 */
}

.recommendation-card img {
  width: 100%;
  height: auto;
  border-top-left-radius: 1rem;
  border-top-right-radius: 1rem;
}

.info {
  padding: 1rem;
}

.label {
  color: red;
  font-size: 0.8rem;
  font-weight: bold;
}

h3 {
  font-size: 1.2rem;
  margin: 0.5rem 0;
}

p {
  font-size: 0.9rem;
  color: #777;
}

.new-badge {
  position: absolute;
  top: 1rem;
  right: 1rem;
  background-color: red;
  color: #fff;
  padding: 0.3rem 0.6rem;
  border-radius: 0.5rem;
  font-size: 0.8rem;
}
</style>
