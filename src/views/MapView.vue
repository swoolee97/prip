<template>
  <div class="map-container">
    <div ref="map" class="map-placeholder"></div>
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
      immediate: true, // 컴포넌트가 마운트될 때도 실행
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
      if (!this.map) return; // map이 없으면 실행하지 않음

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
</style>
