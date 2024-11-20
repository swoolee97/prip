<template>
  <div class="main-container">
    <!-- 왼쪽: PlaceList -->
    <div class="sidebar">
      <HeaderSearch :region="region" />
      <PlaceList
        :places="places"
        @add-to-schedule="handleAddToSchedule"
        @fetch-more="fetchMorePlaces"
      />
    </div>

    <!-- 가운데: ScheduleList -->
    <ScheduleList
      :days="days"
      :currentDay="currentDay"
      @update-current-day="updateCurrentDay"
      @add-day="addDay"
      @remove-from-schedule="handleRemoveFromSchedule"
    />

    <!-- 오른쪽: 지도 -->
    <div class="map-container">
      <div class="map-placeholder">지도 영역입니다.</div>
    </div>
  </div>
</template>

<script>
import axios from "axios";
import HeaderSearch from "@/components/HeaderSearch.vue";
import PlaceList from "@/components/PlaceList.vue";
import ScheduleList from "@/components/ScheduleList.vue";

export default {
  name: "CreatePlanView",
  components: {
    HeaderSearch,
    PlaceList,
    ScheduleList,
  },
  props: {
    region: {
      type: String,
      required: true, // 지역 정보를 부모 컴포넌트에서 전달받음
    },
  },
  data() {
    return {
      currentDay: 1, // 현재 선택된 일차
      days: [
        { day: 1, places: [] }, // 초기 데이터
      ],
      places: [], // API에서 받아온 장소 데이터
      page: 0, // 현재 페이지 번호
      size: 20, // 한 번에 가져올 데이터 개수
      loading: false, // 로딩 상태
      lastPage: false, // 마지막 페이지 여부
    };
  },
  methods: {
    updateCurrentDay(newDay) {
      this.currentDay = newDay; // 현재 선택된 일차 업데이트
    },
    addDay() {
      const nextDay = this.days.length + 1;
      this.days.push({ day: nextDay, places: [] });
      this.currentDay = nextDay; // 새로 추가된 일차로 이동
    },
    handleAddToSchedule(place) {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      if (dayData) {
        dayData.places.push(place); // 현재 일차에 장소 추가
        const targetPlace = this.places.find((p) => p.id === place.id);
        if (targetPlace) targetPlace.isAdded = true;
      }
    },
    handleRemoveFromSchedule(place) {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      if (dayData) {
        dayData.places = dayData.places.filter((p) => p.id !== place.id);
        const targetPlace = this.places.find((p) => p.id === place.id);
        if (targetPlace) targetPlace.isAdded = false;
      }
    },
    async fetchPlaces() {
      if (this.loading || this.lastPage) return; // 중복 호출 방지
      this.loading = true;

      try {
        const response = await axios.get("/api/place", {
          params: {
            contentType: "ATTRACTION",
            region: this.region,
            page: this.page,
            size: this.size,
          },
        });

        const data = response.data.content;

        if (data.length === 0) {
          this.lastPage = true; // 마지막 페이지 도달
        } else {
          this.places = [
            ...this.places,
            ...data.map((place) => ({
              id: place.id,
              imageUrl: "/good_eye_deer.jpg", // 이미지 URL 기본값
              title: place.name,
              category: place.category || "명소",
              address: place.address || "주소 정보 없음",
              latitude: place.latitude || 0,
              longitude: place.longitude || 0,
              isAdded: false, // 기본값
            })),
          ];
        }
        this.page += 1; // 다음 페이지로 이동
      } catch (error) {
        console.error("장소 데이터를 가져오는 중 오류가 발생했습니다:", error);
      } finally {
        this.loading = false;
      }
    },
    fetchMorePlaces() {
      this.fetchPlaces();
    },
  },
  created() {
    this.fetchPlaces(); // 컴포넌트 생성 시 첫 데이터 호출
  },
};
</script>

<style scoped>
.main-container {
  display: flex;
  height: 100vh;
  width: 100vw;
}
.sidebar {
  width: 300px;
  padding: 20px;
  background-color: #f8f8f8;
  border-right: 1px solid #ddd;
  overflow-y: auto;
  height: 100%; /* 전체 높이 */
}
.map-container {
  flex-grow: 1;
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
