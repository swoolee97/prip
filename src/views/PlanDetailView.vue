<template>
  <div class="main-container">
    <!-- 왼쪽: 장소 선택 영역 -->
    <div class="sidebar">
      <!-- 상단 검색 영역 -->
      <HeaderSearch :region="region" />

      <!-- 장소 리스트 -->
      <PlaceList :places="places" />
    </div>

    <!-- 오른쪽: 지도 영역 -->
    <div class="map-container">
      <!-- 실제 지도는 추가 구현 필요 -->
      <div class="map-placeholder">지도 영역입니다.</div>
    </div>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "PlanDetailView",
  props: {
    id: {
      type: String,
      required: true, // URL에서 플랜 ID를 필수로 받음
    },
  },
  data() {
    return {
      plan: null, // 플랜 상세 정보
      loading: true, // 로딩 상태
    };
  },
  methods: {
    async fetchPlanDetail() {
      try {
        const response = await axios.get(`/plan/${this.id}`); // 서버에서 플랜 데이터 요청
        this.plan = response.data;
      } catch (error) {
        console.error("플랜 상세 정보를 가져오는 중 오류 발생:", error);
      } finally {
        this.loading = false; // 로딩 종료
      }
    },
  },
  mounted() {
    this.fetchPlanDetail(); // 컴포넌트가 마운트되었을 때 플랜 데이터 요청
  },
};
</script>


<style scoped>
.main-container {
  display: flex;
  height: 100vh;
  width: 100vw;
}

/* 왼쪽 사이드바 스타일 */
.sidebar {
  width: 400px; /* 고정된 너비 */
  padding: 20px;
  background-color: #f8f8f8;
  border-right: 1px solid #ddd;
  overflow-y: auto;
}

.map-container {
  flex-grow: 1; /* 남은 공간을 모두 차지 */
  position: relative;
  background-color: #e0e0e0;
}

.map-placeholder {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #666;
  font-size: 18px;
}
</style>
