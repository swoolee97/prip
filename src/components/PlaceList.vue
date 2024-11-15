<template>
  <div class="place-list">
    <!-- PlaceCard를 여러 개 반복 렌더링 -->
    <PlaceCard v-for="place in places" :key="place.id" :place="place" />
  </div>
</template>

<script>
import PlaceCard from "@/components/PlaceCard.vue"; // PlaceCard 컴포넌트를 가져옵니다.

export default {
  name: "PlaceList",
  components: {
    PlaceCard, // PlaceCard 컴포넌트를 등록합니다.
  },
  props: {
    places: {
      type: Array,
      required: true,
    },
  },
};
</script>

<style scoped>
.place-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
  overflow-y: auto; /* 스크롤 가능 */
  max-height: 600px; /* 필요에 따라 높이 조절 */
}
</style>
