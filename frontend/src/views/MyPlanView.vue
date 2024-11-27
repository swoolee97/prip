<template>
  <div class="main-container">
    <!-- 왼쪽: PlaceList -->
    <div v-if="isEditing" class="sidebar">
      <HeaderSearch :region="region" @search="handleSearch" />
      <PlaceList
        :places="currentTab === 'search' ? searchPlaces : nearbyPlaces"
        :current-tab="currentTab"
        :active-place="activePlace"
        @add-to-schedule="handleAddToSchedule"
        @fetch-more="fetchMorePlaces"
        :hideButtons="!isEditing"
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
      @update-places-order="handlePlacesOrderUpdate"
      :hideButtons="!isEditing"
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
        <h3>수정하기</h3>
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
        <label>
          대표 이미지 선택:
          <input type="file" @change="handleImageUpload" accept="image/*" />
        </label>
        <!-- 선택한 이미지 미리보기 -->
        <div v-if="previewImage" class="image-preview">
          <img :src="previewImage" alt="대표 이미지 미리보기" />
        </div>
        <button @click="updatePlan">플랜 수정</button>
        <button @click="closeModal">닫기</button>
      </div>
    </div>

    <!-- 플랜 만들기 버튼 -->
    <button
      v-if="!isEditing"
      class="create-plan-button"
      @click="isEditing = true"
    >
      수정하기
    </button>

    <!-- 완료 버튼 -->
    <button v-if="isEditing" class="create-plan-button" @click="openSaveModal">
      완료
    </button>
  </div>
</template>

<script>
import axios from "axios";
// import { useAuthStore } from "@/stores/auth";
import authAxios from "@/utils/authAxios";
import HeaderSearch from "@/components/HeaderSearch.vue";
import PlaceList from "@/components/PlaceList.vue";
import ScheduleList from "@/components/ScheduleList.vue";
import PlanCreateMapView from "@/views/PlanCreateMapView.vue";

export default {
  name: "MyPlanView",
  components: {
    HeaderSearch,
    PlaceList,
    ScheduleList,
    PlanCreateMapView,
  },
  data() {
    return {
      id: null,
      isEditing: false, // 수정 모드 여부
      currentKeyword: "", // 현재 검색 키워드
      currentDay: 1,
      days: [{ day: 1, places: [] }],
      searchPlaces: [],
      nearbyPlaces: [],
      page: 0,
      size: 20,
      loading: false,
      lastPage: false,
      isModalOpen: false,
      planTitle: "",
      planDescription: "",
      activePlace: null,
      currentTab: "search",
      selectedImage: null, // 선택된 이미지 파일
      // previewImage: null, // 이미지 미리보기 URL
      region: null,
      previewImage: null,
    };
  },
  computed: {
    filteredPlaces() {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      return dayData ? dayData.places : [];
    },
  },
  methods: {
    openSaveModal() {
      console.log("@@@@@@@@@@@@");
      this.isEditing = false; // 수정 모드 종료
      this.isModalOpen = true; // 모달 표시
    },
    closeModal() {
      this.isModalOpen = false; // 모달 닫기
      this.planTitle = ""; // 모달 초기화
      this.planDescription = "";
      this.selectedImage = null;
      // this.previewImage = null;
    },
    handleImageUpload(event) {
      const file = event.target.files[0];
      if (file) {
        this.selectedImage = file;
        this.previewImage = URL.createObjectURL(file); // 미리보기 URL 생성
      }
    },
    updatePlan() {
      const dailyPlans = [];
      this.days.forEach((day) => {
        day.places.forEach((place, index) => {
          dailyPlans.push({
            placeId: place.id,
            day: day.day,
            order: index + 1,
          });
        });
      });

      const formData = new FormData();

      // JSON 데이터는 문자열로 추가
      formData.append(
        "planUpdateRequest",
        new Blob(
          [
            JSON.stringify({
              id: this.id,
              region: this.region,
              title: this.planTitle,
              description: this.planDescription,
              totalDays: this.days.length,
              isPrivate: false,
              dailyPlans: dailyPlans,
            }),
          ],
          { type: "application/json" }
        )
      );

      // 이미지 추가
      if (this.selectedImage) {
        formData.append("image", this.selectedImage);
      }

      authAxios
        .put("/api/plan", formData, {
          headers: { "Content-Type": "multipart/form-data" },
        })
        .then(() => {
          alert("플랜이 성공적으로 변경되었습니다.");
          this.closeModal();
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

        this.updatePlaceAddedState(place.id, false);
      }
    },
    updatePlaceAddedState(placeId, isAdded) {
      this.searchPlaces = this.searchPlaces.map((p) =>
        p.id === placeId ? { ...p, isAdded } : p
      );

      this.nearbyPlaces = this.nearbyPlaces.map((p) =>
        p.id === placeId ? { ...p, isAdded } : p
      );
    },
    async fetchPlanDetails() {
      try {
        const response = await axios.get(`/api/plan/${this.$route.params.id}`);
        this.id = response.data.planId;
        this.planTitle = response.data.title;
        this.planDescription = response.data.description;
        this.region = response.data.region;
        this.previewImage = response.data.imageUrl;
        const planDetails = response.data.details;
        // PlanDetailResponse.details를 days 형태로 변환
        const dayMap = {};
        planDetails.forEach((detail) => {
          if (!dayMap[detail.day]) {
            dayMap[detail.day] = { day: detail.day, places: [] };
          }
          dayMap[detail.day].places.push({
            id: detail.placeId,
            title: detail.placeName,
            address: detail.placeAddress,
            category: detail.category,
            contentType: detail.contentType,
            longitude: detail.longitude,
            latitude: detail.latitude,
            imageUrl: detail.imageUrl,
          });
        });

        // days 데이터를 정렬된 배열로 변환
        this.days = Object.values(dayMap).sort((a, b) => a.day - b.day);
        console.log(this.days);
      } catch (error) {
        console.error("플랜 데이터를 가져오는 중 오류가 발생했습니다:", error);
      }
    },
    handlePlacesOrderUpdate({ day, places }) {
      const dayData = this.days.find((d) => d.day === day);
      if (dayData) {
        dayData.places = places;
      }
    },
    // async fetchDefaultPlaces() {
    //   if (this.loading || this.lastPage) return;
    //   this.loading = true;

    //   try {
    //     const response = await authAxios.get("/api/place", {
    //       params: {
    //         contentType: "ATTRACTION",
    //         region: this.region,
    //         page: this.page,
    //         size: this.size,
    //       },
    //     });

    //     const data = response.data.content;

    //     if (data.length === 0) {
    //       this.lastPage = true;
    //     } else {
    //       this.searchPlaces = [
    //         ...this.searchPlaces,
    //         ...data.map((place) => ({
    //           id: place.id,
    //           imageUrl: "/default-image.jpg",
    //           title: place.name,
    //           address: place.address,
    //           latitude: place.latitude,
    //           longitude: place.longitude,
    //           contentType: place.contentType,
    //           isAdded: false,
    //         })),
    //       ];
    //     }
    //     this.page += 1;
    //   } catch (error) {
    //     console.error("장소 데이터를 가져오는 중 오류가 발생했습니다:", error);
    //   } finally {
    //     this.loading = false;
    //   }
    // },
    async fetchNearbyPlaces(latitude, longitude) {
      if (this.loading || this.lastPage) return;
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
        if (data.length === 0) {
          this.lastPage = true;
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

          this.nearbyPlaces = [...this.nearbyPlaces, ...newPlaces];
        }
        this.page += 1;
      } catch (error) {
        console.error(
          "근처 장소 데이터를 가져오는 중 오류가 발생했습니다:",
          error
        );
      } finally {
        this.loading = false;
      }
    },
    // fetchMorePlaces() {
    //   if (this.currentTab === "search") {
    //   } else if (this.currentTab === "nearby" && this.activePlace) {
    //     this.fetchNearbyPlaces(
    //       this.activePlace.latitude,
    //       this.activePlace.longitude
    //     );
    //   }
    // },
    handlePlaceCardActivation(place) {
      if (this.activePlace?.id === place.id) {
        this.activePlace = null;
        this.currentTab = "search";
        this.nearbyPlaces = [];
      } else {
        this.activePlace = place;
        this.currentTab = "nearby";
        this.page = 0;
        this.lastPage = false;
        this.nearbyPlaces = [];
        this.fetchNearbyPlaces(place.latitude, place.longitude);
      }
    },
    async fetchMorePlaces() {
      if (this.loading || this.lastPage) return; // 요청 중이거나 마지막 페이지면 함수 종료
      this.loading = true;

      try {
        if (this.currentTab === "search") {
          console.log("@@@@@@@@@@@");
          console.log(this.region);
          const response = await axios.get("/api/place/search", {
            params: {
              region: this.region,
              keyword: this.currentKeyword,
              page: this.page,
              size: this.size,
            },
          });

          this.searchPlaces = [
            ...this.searchPlaces,
            ...response.data.content.map((place) => ({
              id: place.id,
              imageUrl: "/default-image.jpg",
              title: place.name,
              address: place.address,
              latitude: place.latitude,
              longitude: place.longitude,
              contentType: place.contentType,
            })),
          ];

          this.page += 1;
          this.lastPage = response.data.last;
        } else if (this.currentTab === "nearby" && this.activePlace) {
          this.fetchNearbyPlaces(
            this.activePlace.latitude,
            this.activePlace.longitude
          );
        } else {
          this.fetchDefaultPlaces();
        }
      } catch (error) {
        console.error("추가 데이터를 가져오는 중 오류가 발생했습니다:", error);
      } finally {
        this.loading = false; // 로딩 종료
      }
    },

    async handleSearch(keyword) {
      console.log(keyword);
      this.page = 0; // 페이지 초기화
      this.lastPage = false; // 마지막 페이지 여부 초기화
      this.searchPlaces = []; // 기존 검색 결과 초기화
      this.currentKeyword = keyword;

      try {
        const response = await axios.get("/api/place/search", {
          params: {
            region: this.region,
            keyword: this.currentKeyword,
            page: this.page,
            size: this.size,
          },
        });

        // 검색 결과 업데이트
        this.searchPlaces = response.data.content.map((place) => ({
          id: place.id,
          imageUrl: "/default-image.jpg", // 기본 이미지
          title: place.name,
          address: place.address,
          latitude: place.latitude,
          longitude: place.longitude,
          contentType: place.contentType,
        }));

        this.page += 1;
        this.lastPage = response.data.last;
      } catch (error) {
        console.error("검색 중 오류가 발생했습니다:", error);
      }
    },
  },
  async created() {
    await this.fetchPlanDetails(); // 페이지 로드 시 플랜 데이터 불러오기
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
  bottom: 35px;
  right: 90px;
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

.image-preview {
  margin-top: 15px;
  text-align: center;
}

.image-preview img {
  max-width: 100%;
  max-height: 200px;
  border: 1px solid #ddd;
  border-radius: 5px;
}
.edit-button,
.save-button {
  position: absolute;
  bottom: 20px;
  right: 20px;
  padding: 10px 20px;
  background-color: #4caf50;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

.edit-button:hover,
.save-button:hover {
  background-color: #45a049;
}
</style>
