<template>
  <div class="region-card" @click="onCardClick">
    <img :src="image" alt="Region Image" class="region-image" />
    <div class="region-info">
      <p class="region-title">{{ koreanName }}</p>
      <p class="region-subtitle">{{ englishName }}</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "RegionCard",
  props: {
    englishName: {
      type: String,
      required: true, // 영어 이름
    },
    koreanName: {
      type: String,
      required: true, // 한글 이름
    },
    image: {
      type: String,
      required: true, // 이미지 경로
    },
  },
  methods: {
    onCardClick() {
      // 클릭 시 동작 (예: 특정 URL로 이동)
      this.$router.push({ path: `/board/${this.englishName}` });
    },
  },
};
</script>

<style scoped>
.region-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  background: #fff;
  border: 1px solid #ddd;
  border-radius: 10px;
  overflow: hidden;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.region-card:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.region-image {
  width: 100%;
  height: 150px;
  object-fit: cover;
}

.region-info {
  padding: 10px;
  text-align: center;
}

.region-title {
  font-size: 16px;
  font-weight: bold;
  margin: 5px 0;
}

.region-subtitle {
  font-size: 14px;
  color: #777;
}
</style>
