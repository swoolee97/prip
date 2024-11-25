<template>
  <div class="main-container">
    <!-- 왼쪽: PlaceList -->
    <div class="sidebar">
      <HeaderSearch :region="region" />
      <PlaceList
        :places="currentTab === 'search' ? searchPlaces : nearbyPlaces"
        :current-tab="currentTab"
        :active-place="activePlace"
        @add-to-schedule="handleAddToSchedule"
        @fetch-more="fetchMorePlaces"
      />
    </div>

    <!-- 가운데: ScheduleList -->
    <ScheduleList
      :days="days"
      :currentDay="currentDay"
      :active-place="activePlace"
      @update-current-day="updateCurrentDay"
      @add-day="addDay"
      @remove-from-schedule="handleRemoveFromSchedule"
      @activate-place-card="handlePlaceCardActivation"
    />

    <!-- 오른쪽: 지도 -->
    <!-- <div class="map-container">
      <div class="map-placeholder">지도 영역입니다.</div>
    </div> -->
    <PlanCreateMapView
      :places="filteredPlaces"
      :activePlace="activePlace"
      @activate-place="handlePlaceCardActivation"
    />

    <!-- 플랜 만들기 모달 -->
    <div v-if="isModalOpen" class="modal-overlay">
      <div class="modal-content">
        <h3>플랜 만들기</h3>
        <label>
          제목:
          <input
            v-model="planTitle"
            type="text"
            placeholder="플랜 제목을 입력하세요"
          />
        </label>
        <label>
          설명:
          <textarea
            v-model="planDescription"
            placeholder="플랜 설명을 입력하세요"
          ></textarea>
        </label>
        <button @click="createPlan">플랜 저장</button>
        <button @click="closeModal">닫기</button>
      </div>
    </div>

    <!-- 플랜 만들기 버튼 -->
    <button class="create-plan-button" @click="openModal">플랜 만들기</button>
  </div>
</template>

<script>
import axios from "axios";
import { useAuthStore } from "@/stores/auth";
import authAxios from "@/utils/authAxios";
import HeaderSearch from "@/components/HeaderSearch.vue";
import PlaceList from "@/components/PlaceList.vue";
import ScheduleList from "@/components/ScheduleList.vue";
import PlanCreateMapView from "@/views/PlanCreateMapView.vue";

export default {
  name: "CreatePlanView",
  components: {
    HeaderSearch,
    PlaceList,
    ScheduleList,
    PlanCreateMapView,
  },
  props: {
    region: {
      type: String,
      required: true,
    },
  },
  data() {
    return {
      currentDay: 1,
      days: [{ day: 1, places: [] }],
      searchPlaces: [], // 장소 검색 탭 데이터
      nearbyPlaces: [], // 주변 장소 탭 데이터
      page: 0,
      size: 20,
      loading: false,
      lastPage: false,
      isModalOpen: false, // 모달 상태
      planTitle: "", // 플랜 제목
      planDescription: "", // 플랜 설명
      activePlace: null, // 현재 활성화된 PlaceCard를 저장
      currentTab: "search", // 현재 탭 상태 ('search' | 'nearby')
    };
  },
  computed: {
    filteredPlaces() {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      console.log(
        "Filtered Places (after add):",
        dayData ? dayData.places : []
      );
      return dayData ? dayData.places : [];
    },
  },
  methods: {
    openModal() {
      const authStore = useAuthStore();
      if (authStore.isAuthorized()) {
        this.isModalOpen = true;
      } else {
        alert("로그인이 필요한 서비스입니다.");
        this.$router.push("/auth");
      }
    },
    closeModal() {
      this.isModalOpen = false;
    },
    createPlan() {
      const dailyPlans = [];
      this.days.forEach((day) => {
        day.places.forEach((place, index) => {
          dailyPlans.push({
            placeId: place.id,
            day: day.day,
            order: index + 1, // 순서는 1부터 시작
          });
        });
      });

      const requestBody = {
        region: this.region,
        title: this.planTitle,
        description: this.planDescription,
        totalDays: this.days.length,
        isPrivate: false, // 공개 여부 (필요시 수정 가능)
        dailyPlans,
      };

      authAxios
        .post("/api/plan", requestBody)
        .then(() => {
          alert("플랜이 성공적으로 저장되었습니다.");
          this.closeModal();

          // 플랜 저장 성공 후 쿼리 파라미터 포함 경로로 이동
          this.$router.push({
            path: "/plans",
            query: { region: this.region },
          });
        })
        .catch((error) => {
          console.error("플랜 저장 중 오류가 발생했습니다:", error);
          alert("플랜 저장 중 오류가 발생했습니다.");
        });
    },

    updateCurrentDay(newDay) {
      this.currentDay = newDay;
    },
    addDay() {
      const nextDay = this.days.length + 1;
      this.days.push({ day: nextDay, places: [] });
      this.currentDay = nextDay;
    },
    handleAddToSchedule(place) {
      const dayIndex = this.days.findIndex((d) => d.day === this.currentDay);
      if (dayIndex !== -1) {
        const updatedDays = [...this.days];
        updatedDays[dayIndex] = {
          ...updatedDays[dayIndex],
          places: [...updatedDays[dayIndex].places, place],
        };
        this.days = updatedDays;

        // Place 상태 업데이트
        this.updatePlaceAddedState(place.id, true);
      }
    },

    handleRemoveFromSchedule(place) {
      const dayIndex = this.days.findIndex((d) => d.day === this.currentDay);
      if (dayIndex !== -1) {
        const updatedDays = [...this.days];
        updatedDays[dayIndex] = {
          ...updatedDays[dayIndex],
          places: updatedDays[dayIndex].places.filter((p) => p.id !== place.id),
        };
        this.days = updatedDays;

        // Place 상태 업데이트
        this.updatePlaceAddedState(place.id, false);
      }
    },

    updatePlaceAddedState(placeId, isAdded) {
      // searchPlaces 업데이트
      this.searchPlaces = this.searchPlaces.map((p) =>
        p.id === placeId ? { ...p, isAdded } : p
      );

      // nearbyPlaces 업데이트
      this.nearbyPlaces = this.nearbyPlaces.map((p) =>
        p.id === placeId ? { ...p, isAdded } : p
      );
    },

    async fetchSearchPlaces() {
      if (this.loading || this.lastPage) return;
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
          this.lastPage = true;
        } else {
          this.searchPlaces = [
            ...this.searchPlaces,
            ...data.map((place) => ({
              id: place.id,
              imageUrl: "/default-image.jpg",
              title: place.name,
              address: place.address,
              latitude: place.latitude,
              longitude: place.longitude,
              contentType: place.contentType,
              isAdded: false,
            })),
          ];
        }
        this.page += 1;
      } catch (error) {
        console.error("장소 데이터를 가져오는 중 오류가 발생했습니다:", error);
      } finally {
        this.loading = false;
      }
    },
    async fetchNearbyPlaces(latitude, longitude) {
      if (this.loading || this.lastPage) return; // 중복 호출 방지
      this.loading = true;

      try {
        const response = await axios.get("/api/place/nearby", {
          params: {
            longitude,
            latitude,
            region: this.region,
            page: this.page,
            size: this.size,
          },
        });

        const data = response.data.content;
        console.log(data);
        if (data.length === 0) {
          this.lastPage = true; // 더 이상 데이터가 없으면 마지막 페이지로 설정
        } else {
          const newPlaces = data.map((place) => ({
            id: place.id,
            imageUrl: "/default-image.jpg",
            title: place.name,
            address: place.address,
            latitude: place.latitude,
            longitude: place.longitude,
            contentType: place.contentType,
            isAdded: false,
          }));

          // 기존 nearbyPlaces에 새 데이터를 덧붙임
          this.nearbyPlaces = [...this.nearbyPlaces, ...newPlaces];
        }
        this.page += 1; // 다음 페이지로 이동
      } catch (error) {
        console.error(
          "근처 장소 데이터를 가져오는 중 오류가 발생했습니다:",
          error
        );
      } finally {
        this.loading = false; // 로딩 상태 해제
      }
    },

    fetchMorePlaces() {
      if (this.currentTab === "search") {
        this.fetchSearchPlaces(); // 검색 결과 불러오기
      } else if (this.currentTab === "nearby" && this.activePlace) {
        this.fetchNearbyPlaces(
          this.activePlace.latitude,
          this.activePlace.longitude
        ); // 주변 장소 불러오기
      }
    },

    handlePlaceCardActivation(place) {
      if (this.activePlace?.id === place.id) {
        // PlaceCard 비활성화
        this.activePlace = null;
        this.currentTab = "search";
        this.nearbyPlaces = []; // nearbyPlaces 비움
      } else {
        // PlaceCard 활성화
        this.activePlace = place;
        this.currentTab = "nearby";
        this.page = 0; // 페이지 초기화
        this.lastPage = false; // 마지막 페이지 상태 초기화
        this.nearbyPlaces = []; // nearbyPlaces 초기화
        this.fetchNearbyPlaces(place.latitude, place.longitude);
      }
    },
  },
  created() {
    this.fetchSearchPlaces(); // 초기 검색 데이터 로드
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
  /* padding: 20px; */
  background-color: #f8f8f8;
  border-right: 1px solid #ddd;
  overflow-y: auto;
  height: 100%;
}
.map-container {
  position: relative; /* 기본 위치 설정 */
  flex-grow: 1;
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
.create-plan-button {
  position: absolute;
  bottom: 20px;
  right: 20px;
  padding: 10px 20px;
  background-color: #4caf50;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  z-index: 10; /* 지도 위로, 모달 아래로 설정 */
}

.create-plan-button:hover {
  background-color: #45a049;
}
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 100; /* 모달이 모든 요소 위로 */
}

.modal-content {
  background: white;
  padding: 20px;
  border-radius: 10px;
  width: 400px;
  text-align: center;
  z-index: 101; /* 모달 내용이 더 위에 나타남 */
}

.modal-content h3 {
  margin-bottom: 20px;
}
.modal-content label {
  display: block;
  margin: 10px 0;
}
.modal-content input,
.modal-content textarea {
  width: 100%;
  padding: 8px;
  margin: 5px 0;
}
.modal-content button {
  margin: 10px 5px;
  padding: 10px 20px;
  cursor: pointer;
  border: none;
  border-radius: 5px;
}
</style>
