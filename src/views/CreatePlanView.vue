<template>
  <div class="main-container">
    <!-- 왼쪽: 장소 선택 영역 -->
    <div class="sidebar">
      <HeaderSearch :region="region" />
      <PlaceList
        :places="places"
        :show-add-button="true"
        @add-to-schedule="handleAddToSchedule"
      />
    </div>

    <!-- 가운데: 일정 리스트 -->
    <ScheduleList
      :days="days"
      :currentDay="currentDay"
      @update-current-day="updateCurrentDay"
      @add-day="addDay"
    />

    <!-- 오른쪽: 지도 영역 -->
    <div class="map-container">
      <div class="map-placeholder">지도 영역입니다.</div>
    </div>
  </div>
</template>

<script>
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
      required: true,
    },
  },
  data() {
    return {
      currentDay: 1, // 현재 선택된 일차
      days: [
        { day: 1, places: [] }, // 초기 1일차 데이터
      ],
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
      ],
    };
  },
  methods: {
    updateCurrentDay(newDay) {
      this.currentDay = newDay; // 현재 일차 업데이트
    },
    addDay() {
      const nextDay = this.days.length + 1;
      this.days.push({ day: nextDay, places: [] });
      this.currentDay = nextDay; // 새로 추가된 일차로 이동
    },
    addPlaceToCurrentDay(place) {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      if (dayData) {
        dayData.places.push(place); // 현재 일차에 장소 추가
      }
    },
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
  width: 300px;
  padding: 20px;
  background-color: #f8f8f8;
  border-right: 1px solid #ddd;
  overflow-y: auto;
}

/* 오른쪽: 지도 영역 */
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
