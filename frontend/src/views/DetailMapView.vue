<template>
  <div class="map-container">
    <div ref="map" class="map-placeholder"></div>
    <!-- 활성화된 장소 정보 표시 -->
    <div v-if="activePlace" class="place-info-popup">
      <h3>{{ activePlace.title }}</h3>
      <p>카테고리: {{ activePlace.category }}</p>
      <p>{{ activePlace.address || "주소 정보 없음" }}</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "MapView",
  props: {
    places: {
      type: Array,
      required: true,
    },
  },
  data() {
    return {
      map: null, // 카카오맵 객체
      markers: [], // 현재 지도에 표시된 마커 배열
      activePlace: null, // 활성화된 장소 정보
    };
  },
  watch: {
    // places가 변경될 때 마커 업데이트
    places: {
      handler(newPlaces) {
        if (this.map) {
          this.updateMarkers(newPlaces);
        }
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
        center: new kakao.maps.LatLng(
          this.places[0]?.latitude || 37.5665,
          this.places[0]?.longitude || 126.978
        ), // 첫 번째 장소를 중심으로 설정
        level: 3, // 지도 확대 레벨
      };

      this.map = new kakao.maps.Map(container, options);

      // 초기 마커 설정
      this.updateMarkers(this.places);
    },
    updateMarkers(places) {
      if (!this.map) return;

      // 기존 마커 삭제
      this.markers.forEach((marker) => marker.setMap(null));
      this.markers = [];

      // 새로운 마커 추가
      places.forEach((place) => {
        const marker = new kakao.maps.Marker({
          map: this.map,
          position: new kakao.maps.LatLng(place.latitude, place.longitude),
          title: place.title, // 마커에 툴팁 추가
        });

        // 마커 클릭 이벤트 추가
        kakao.maps.event.addListener(marker, "click", () => {
          this.setActivePlace(place); // 활성화된 장소 업데이트
        });

        this.markers.push(marker);
      });

      // 지도 중심 재설정
      if (places.length > 0) {
        const bounds = new kakao.maps.LatLngBounds();
        places.forEach((place) => {
          bounds.extend(new kakao.maps.LatLng(place.latitude, place.longitude));
        });
        this.map.setBounds(bounds);
      }
    },
    setActivePlace(place) {
      this.activePlace = place;

      // 모든 마커의 기본 스타일 초기화
      this.markers.forEach((marker) => marker.setZIndex(0));

      // 활성화된 마커 스타일 강조
      const activeMarker = this.markers.find(
        (marker) =>
          marker.getPosition().getLat() === place.latitude &&
          marker.getPosition().getLng() === place.longitude
      );

      if (activeMarker) {
        activeMarker.setZIndex(1); // 활성화된 마커를 앞으로 표시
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

/* 활성화된 장소 정보 팝업 */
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
