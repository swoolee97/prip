<template>
  <div class="place-list" @scroll="handleScroll">
    <PlaceCard
      v-for="place in places"
      :key="place.id"
      :place="place"
      :show-add-button="!place.isAdded"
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
  },
  emits: ["add-to-schedule", "fetch-more"],
  methods: {
    onAddToSchedule(place) {
      this.$emit("add-to-schedule", place);
    },
    handleScroll(event) {
      const { scrollTop, scrollHeight, clientHeight } = event.target;
      if (scrollTop + clientHeight >= scrollHeight - 50) {
        // 스크롤이 끝에 도달했을 때 이벤트 발생
        this.$emit("fetch-more");
      }
    },
  },
};
</script>

<style scoped>
.place-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
  overflow-y: auto;
  height: 100%; /* 부모 컨테이너에 맞추어 높이 설정 */
}
</style>
