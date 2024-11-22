<template>
  <div class="schedule-container">
    <div class="schedule-header">
      <button @click="prevDay" :disabled="currentDay === 1">←</button>
      <h2>{{ currentDay }}일차</h2>
      <button @click="nextDay" :disabled="currentDay === days.length">→</button>
      <button @click="addDay">+</button>
    </div>
    <div class="day-schedule">
      <!-- 드래그 앤 드롭 적용 -->
      <draggable
        v-model="currentDayPlaces"
        @end="onReorder"
        group="places"
        animation="200"
        ghost-class="ghost"
      >
        <template #item="{ element }">
          <PlaceCard
            :place="element"
            :show-add-button="false"
            :is-active="element.id === activePlace?.id"
            @remove-from-schedule="onRemoveFromSchedule"
            @activate-place-card="onActivatePlaceCard"
          />
        </template>
      </draggable>
    </div>
  </div>
</template>

<script>
import PlaceCard from "@/components/PlaceCard.vue";
import draggable from "vuedraggable";

export default {
  name: "ScheduleList",
  components: {
    PlaceCard,
    draggable,
  },
  props: {
    days: {
      type: Array,
      required: true,
    },
    currentDay: {
      type: Number,
      required: true,
    },
    activePlace: {
      // 추가
      type: Object,
      default: null,
    },
  },
  emits: [
    "update-current-day",
    "add-day",
    "remove-from-schedule",
    "activate-place-card",
    "update-places-order", // 순서 변경 이벤트 추가
  ],
  computed: {
    currentDayPlaces() {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      return dayData ? dayData.places : [];
    },
  },
  methods: {
    addDay() {
      this.$emit("add-day");
    },
    prevDay() {
      if (this.currentDay > 1)
        this.$emit("update-current-day", this.currentDay - 1);
    },
    nextDay() {
      if (this.currentDay < this.days.length)
        this.$emit("update-current-day", this.currentDay + 1);
    },
    onRemoveFromSchedule(place) {
      this.$emit("remove-from-schedule", place);
    },
    onActivatePlaceCard(place) {
      this.$emit("activate-place-card", place);
    },
    onReorder(event) {
      // 순서 변경 후 이벤트 발생
      this.$emit("update-places-order", {
        day: this.currentDay,
        places: this.currentDayPlaces,
      });
    },
  },
};
</script>

<style scoped>
.schedule-container {
  width: 400px;
  padding: 20px;
  border-right: 1px solid #ddd;
  overflow-y: auto;
}
.schedule-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}
.schedule-header button {
  padding: 5px 10px;
  font-size: 16px;
  cursor: pointer;
}
</style>
