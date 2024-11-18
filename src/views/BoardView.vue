<template>
  <div class="main-container">
    <h1 class="board-title">지역별 게시판</h1>
    <p class="board-subtitle">여행자들과 소통하고 정보를 공유하세요.</p>

    <!-- 카드 그리드 -->
    <div class="card-grid">
      <div
        v-for="region in regions"
        :key="region.englishName"
        class="region-card"
        @click="goToRegion(region.englishName)"
      >
        <img :src="region.image" alt="Region Image" class="region-image" />
        <div class="region-info">
          <h3 class="region-name">{{ region.koreanName }}</h3>
          <p class="region-english">{{ region.englishName }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import regions from "@/data/boardRegions.js";

export default {
  name: "BoardView",
  data() {
    return {
      regions, // 지역 데이터 가져오기
    };
  },
  methods: {
    // 클릭 시 해당 지역 게시판으로 이동
    goToRegion(regionName) {
      this.$router.push(`/board/${regionName}`);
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
  padding: 2rem;
}

.board-title {
  font-size: 2rem;
  font-weight: bold;
  margin-bottom: 1rem;
}

.board-subtitle {
  font-size: 1.2rem;
  color: #555;
  margin-bottom: 2rem;
}

/* 카드 그리드 */
.card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  width: 100%;
  max-width: 1200px;
  padding: 1rem;
}

/* 개별 카드 */
.region-card {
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

/* 이미지 스타일 */
.region-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

/* 카드 정보 스타일 */
.region-info {
  padding: 15px;
  text-align: center;
}

.region-name {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 5px;
}

.region-english {
  font-size: 14px;
  color: #777;
}
</style>
