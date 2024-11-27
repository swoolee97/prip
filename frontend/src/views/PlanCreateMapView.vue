<template>
  <div class="map-container">
    <div ref="map" class="map-placeholder"></div>
    <!-- 활성화된 장소 정보 표시 -->
    <div v-if="activePlace" class="place-info-popup">
      <h3>{{ activePlace.title }}</h3>
      <p>카테고리: {{ activePlace.contentType }}</p>
      <p>주소: {{ activePlace.address || "주소 정보 없음" }}</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "CreateMapView",
  props: {
    places: {
      type: Array,
      required: true,
    },
    activePlace: {
      type: Object,
      default: null, // 활성화된 장소
    },
  },
  data() {
    return {
      map: null,
      markers: [],
      mapInitialized: false, // 초기화 상태 플래그
    };
  },
  watch: {
    places: {
      handler(newPlaces) {
        console.log("PlanCreateMapView - Updated places:", newPlaces);
        this.updateMarkers(newPlaces);
      },
      immediate: true,
    },
    activePlace: {
      handler(newActivePlace) {
        this.highlightActiveMarker(newActivePlace); // 활성화된 마커 강조
      },
      immediate: true,
    },
  },
  mounted() {
    this.initializeMap();
  },
  methods: {
    initializeMap() {
      if (!window.kakao || !window.kakao.maps) {
        console.error("카카오맵 SDK가 로드되지 않았습니다.");
        return;
      }

      const container = this.$refs.map;
      const options = {
        center: new kakao.maps.LatLng(37.5665, 126.978),
        level: 3,
      };

      this.map = new kakao.maps.Map(container, options);
      this.mapInitialized = true; // 초기화 완료
      this.updateMarkers(this.places); // 초기화 후 마커 업데이트
    },
    updateMarkers(places) {
      if (!this.mapInitialized) return; // 초기화되지 않았다면 중단
      console.log("Updating markers with places:", places);

      // 기존 마커 삭제
      this.markers.forEach(({ marker }) => marker.setMap(null));
      this.markers = [];

      // 새로운 마커 추가
      places.forEach((place) => {
        const marker = new kakao.maps.Marker({
          position: new kakao.maps.LatLng(place.latitude, place.longitude),
          map: this.map,
        });
        kakao.maps.event.addListener(marker, "click", () => {
          this.$emit("activate-place", place);
        });
        this.markers.push({ marker, place });
      });

      // 마커 추가 후 맵 중심을 마지막 장소로 설정
      if (places.length > 0) {
        const lastPlace = places[places.length - 1]; // 마지막 장소
        this.map.setCenter(
          new kakao.maps.LatLng(lastPlace.latitude, lastPlace.longitude)
        );
        console.log("Map centered on:", lastPlace);
      }
    },

    highlightActiveMarker(activePlace) {
      console.log("Highlighting active marker:", activePlace); // 디버깅용
      if (!this.map || !activePlace) return;

      this.markers.forEach(({ marker }) => marker.setZIndex(0));

      const activeMarker = this.markers.find(
        ({ place }) => place.id === activePlace.id
      );

      if (activeMarker) {
        activeMarker.marker.setZIndex(1);
        this.map.setCenter(
          new kakao.maps.LatLng(activePlace.latitude, activePlace.longitude)
        );
      }
    },
  },
};
</script>

<style scoped>
.map-container {
  flex-grow: 1;
  position: relative;
  background-color: #e0e0e0;
}

.map-placeholder {
  width: 100%;
  height: 100%;
}

.place-info-popup {
  position: absolute;
  bottom: 20px;
  left: 20px;
  background: white;
  border: 1px solid #ccc;
  border-radius: 8px;
  padding: 10px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.place-info-popup h3 {
  margin: 0 0 5px;
  font-size: 16px;
}

.place-info-popup p {
  margin: 0;
  font-size: 14px;
  color: #555;
}
</style>
