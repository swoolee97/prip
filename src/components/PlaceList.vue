<template>
  <div class="place-list">
    <PlaceCard
      v-for="place in places"
      :key="place.id"
      :place="place"
      :show-add-button="showAddButton"
      @add-to-schedule="onAddToSchedule"
    />
  </div>
</template>

<script>
import PlaceCard from "@/components/PlaceCard.vue";

export default {
  name: "PlaceList",
  components: {
    PlaceCard,
  },
  props: {
    places: {
      type: Array,
      required: true,
    },
    showAddButton: {
      type: Boolean,
      default: false, // 기본값: 버튼 표시 안 함
    },
  },
  emits: ["add-to-schedule"],
  methods: {
    onAddToSchedule(place) {
      this.$emit("add-to-schedule", place);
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
