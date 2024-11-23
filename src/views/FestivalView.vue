<template>
  <div id="app">
    <div id="map"></div>
    <!-- 모달 -->
    <div v-if="state.showModal" class="modal-overlay" @click="closeModal">
      <div class="modal-content" @click.stop>
        <h2>{{ state.festivalDetail.title }}</h2>
        <img
          v-if="state.festivalDetail.firstImagePath"
          :src="state.festivalDetail.firstImagePath"
          alt="Festival Image"
        />
        <p><strong>설명:</strong> {{ state.festivalDetail.description }}</p>
        <p>
          <strong>기간:</strong> {{ state.festivalDetail.startDate }} ~
          {{ state.festivalDetail.endDate }}
        </p>
        <p><strong>장소:</strong> {{ state.festivalDetail.eventPlace }}</p>
        <p><strong>주최:</strong> {{ state.festivalDetail.sponsor }}</p>
        <p><strong>연락처:</strong> {{ state.festivalDetail.sponsorTel }}</p>
        <p>
          <a :href="state.festivalDetail.eventHomepage" target="_blank"
            >홈페이지 바로가기</a
          >
        </p>
        <button @click="closeModal">닫기</button>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";
import { onMounted, reactive } from "vue";

export default {
  name: "FestivalView",
  setup() {
    const state = reactive({
      map: null,
      clusterer: null,
      showModal: false,
      festivalDetail: {},
    });

    const initializeMap = () => {
      const mapContainer = document.getElementById("map");
      if (!mapContainer) {
        console.error("지도 컨테이너를 찾을 수 없습니다.");
        return;
      }

      const rawMap = new kakao.maps.Map(mapContainer, {
        center: new kakao.maps.LatLng(36.2683, 127.6358),
        level: 12,
      });

      const rawClusterer = new kakao.maps.MarkerClusterer({
        map: rawMap,
        averageCenter: true,
        minLevel: 10,
      });

      state.map = rawMap;
      state.clusterer = rawClusterer;
    };

    const loadFestivalData = async () => {
      try {
        const response = await axios.get("/api/festival");
        const festivals = response.data;

        const markers = festivals.map((festival) => {
          const marker = new kakao.maps.Marker({
            position: new kakao.maps.LatLng(
              festival.latitude,
              festival.longitude
            ),
          });

          kakao.maps.event.addListener(marker, "click", () => {
            loadFestivalDetail(festival.id);
          });

          return marker;
        });

        if (state.clusterer) {
          state.clusterer.addMarkers(markers);
        }
      } catch (error) {
        console.error("축제 데이터를 불러오는 중 오류가 발생했습니다:", error);
      }
    };

    const loadFestivalDetail = async (id) => {
      try {
        const response = await axios.get(`/api/festival/${id}`);
        state.festivalDetail = response.data;
        state.showModal = true;
        console.log(state.showModal);
      } catch (error) {
        console.error(
          "축제 상세 데이터를 불러오는 중 오류가 발생했습니다:",
          error
        );
      }
    };

    const closeModal = () => {
      state.showModal = false;
      state.festivalDetail = {};
    };

    onMounted(() => {
      initializeMap();
      loadFestivalData();
    });

    return {
      state,
      closeModal,
    };
  },
};
</script>

<style scoped>
/* 지도 스타일 */
#app {
  margin: 0;
  padding: 0;
  width: 100%;
  height: 100vh;
  display: flex;
}

#map {
  width: 100%;
  height: 100%;
  margin: 0;
  padding: 0;
  position: relative;
  z-index: 0; /* 지도를 배경으로 유지 */
}

/* 모달 오버레이 스타일 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 10000; /* 카카오맵보다 높은 z-index */
}

/* 모달 컨텐츠 스타일 */
.modal-content {
  background: white;
  padding: 20px;
  border-radius: 8px;
  max-width: 400px; /* 최대 너비를 줄임 */
  width: 90%; /* 화면 크기에 비례한 너비 */
  max-height: 80vh; /* 화면 높이에 비례한 최대 높이 */
  overflow-y: auto; /* 내용이 넘칠 경우 스크롤 표시 */
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); /* 약간의 그림자 추가 */
}

/* 이미지 스타일 */
.modal-content img {
  max-width: 100%; /* 모달의 너비를 초과하지 않음 */
  height: auto; /* 비율을 유지하며 높이를 자동 조정 */
  display: block; /* 이미지가 중앙 정렬되도록 설정 */
  margin-bottom: 15px; /* 이미지와 텍스트 간 여백 추가 */
}

/* 버튼 스타일 */
button {
  margin-top: 10px;
  padding: 8px 12px;
  border: none;
  background-color: #007bff;
  color: white;
  border-radius: 4px;
  cursor: pointer;
}

button:hover {
  background-color: #0056b3;
}
</style>
