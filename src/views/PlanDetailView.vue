<template>
  <div class="main-container">
    <!-- 왼쪽: 장소 선택 영역 -->
    <div class="sidebar">
      <div class="day-selector">
        <button @click="prevDay" :disabled="currentDay === 1">←</button>
        <span>{{ currentDay }}일차</span>
        <button @click="nextDay" :disabled="currentDay === totalDays">→</button>
      </div>
      <!-- PlaceList에 필터링된 장소 전달 -->
      <PlaceList
        :places="filteredPlaces"
        :hideTabs="true"
        :disableAddButton="true"
        :activePlaceId="activePlaceId"
        @activate-place="setActivePlace"
        :hideButtons="false"
      />
    </div>

    <!-- 오른쪽: 지도 영역 -->
    <MapViewVue
      v-if="filteredPlaces.length > 0"
      :places="filteredPlaces"
      :activePlace="activePlace"
    />
  </div>
</template>

<script>
import axios from "axios";
import PlaceList from "@/components/PlaceList.vue";
import MapViewVue from "./DetailMapView.vue";

export default {
  name: "PlanDetailView",
  components: {
    PlaceList,
    MapViewVue,
  },
  props: {
    id: {
      type: String,
      required: true,
    },
  },
  data() {
    return {
      plan: null, // API 응답 저장
      currentDay: 1, // 현재 선택된 일차
      loading: true, // 로딩 상태
      activePlaceId: null, // 활성화된 장소 ID
    };
  },
  computed: {
    totalDays() {
      return this.plan?.totalDays || 0;
    },
    filteredPlaces() {
      if (!this.plan) return [];
      return this.plan.details
        .filter((detail) => detail.day === this.currentDay)
        .sort((a, b) => a.order - b.order)
        .map((detail) => ({
          id: detail.placeId,
          title: detail.placeName,
          address: detail.placeAddress,
          category: detail.category,
          imageUrl: detail.imageUrl || "https://via.placeholder.com/50",
          contentType: detail.contentType,
          longitude: detail.longitude,
          latitude: detail.latitude,
        }));
    },
    activePlace() {
      return this.filteredPlaces.find(
        (place) => place.id === this.activePlaceId
      );
    },
  },
  methods: {
    async fetchPlanDetail() {
      try {
        const response = await axios.get(`/api/plan/${this.id}`);
        this.plan = response.data;
      } catch (error) {
        console.error("플랜 상세 정보를 가져오는 중 오류 발생:", error);
      } finally {
        this.loading = false;
      }
    },
    prevDay() {
      if (this.currentDay > 1) {
        this.currentDay--;
      }
    },
    nextDay() {
      if (this.currentDay < this.totalDays) {
        this.currentDay++;
      }
    },
    setActivePlace(place) {
      this.activePlaceId = place.id; // 클릭된 장소의 ID 저장
    },
  },
  mounted() {
    this.fetchPlanDetail();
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

/* n일차와 화살표 스타일 */
.day-selector {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 20px;
  gap: 10px;
}

.day-selector button {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #007bff;
}

.day-selector button:disabled {
  color: #ccc;
  cursor: not-allowed;
}

.day-selector span {
  font-size: 18px;
  font-weight: bold;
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
