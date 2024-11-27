<template>
  <div class="recommendation-card">
    <!-- 이미지 컨테이너 -->
    <div class="image-container">
      <img :src="imageUrl" alt="" />
      <div v-if="isNew" class="new-badge">NEW</div>
    </div>

    <!-- 정보 텍스트 컨테이너 -->
    <div class="info">
      <span class="label">새로운 여행지</span>
      <h3>{{ title }}</h3>
      <p>{{ location }}</p>
    </div>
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
  background-color: #fff;
  border-radius: 1rem;
  /* box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1); */
  overflow: hidden;
  max-width: 300px;
  width: 100%;
  text-align: center;
  cursor: pointer;
}

.image-container {
  width: 100%;
  aspect-ratio: 1; /* 1:1 비율 유지 */
  overflow: hidden;
  position: relative;
}

.image-container img {
  width: 100%;
  height: 100%;
  object-fit: cover; /* 이미지 크기를 비율에 맞게 채움 */
}

.info {
  padding: 1rem;
  text-align: left;
  /* 이미지와 텍스트 간격을 조정하여 완전히 분리된 느낌을 줌 */
}

.label {
  display: block;
  color: red;
  font-size: 0.8rem;
  font-weight: bold;
  margin-bottom: 0.5rem;
}

h3 {
  font-size: 1.2rem;
  margin: 0.5rem 0;
}

p {
  font-size: 0.9rem;
  color: #777;
  margin: 0;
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
