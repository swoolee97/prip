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
import HeaderSearch from "@/components/HeaderSearch.vue";
import PlaceList from "@/components/PlaceList.vue";

export default {
  name: "CreatePlanView",
  components: {
    HeaderSearch,
    PlaceList,
  },
  props: {
    region: {
      type: String,
      required: true,
    },
  },
  data() {
    return {
      // 장소 리스트 예시 데이터
      places: [
        {
          id: 1,
          imageUrl: "/good_eye_deer.jpg",
          title: "성산 일출봉",
          category: "명소",
          address: "대한민국 서귀포시 성산 일출봉",
          likes: 15599,
          rating: 4.7,
        },
        {
          id: 2,
          imageUrl: "/good_eye_deer.jpg",
          title: "제주 동문시장",
          category: "명소",
          address: "대한민국 제주특별자치도 제주시 특별자치도",
          likes: 14496,
          rating: 4.0,
        },
        {
          id: 3,
          imageUrl: "/good_eye_deer.jpg",
          title: "제주 동문시장",
          category: "명소",
          address: "대한민국 제주특별자치도 제주시 특별자치도",
          likes: 14496,
          rating: 4.0,
        },
        // 추가 장소 데이터 ...
      ],
    };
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
