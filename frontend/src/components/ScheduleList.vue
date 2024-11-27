<template>
  <div class="schedule-container">
    <div class="schedule-header">
      <button @click="prevDay" :disabled="currentDay === 1">←</button>
      <h2>{{ currentDay }}일차</h2>
      <button @click="nextDay" :disabled="currentDay === days.length">→</button>
      <button @click="addDay">+</button>
    </div>
    <div class="day-schedule">
      <draggable
        v-model="currentDayPlaces"
        @end="onReorder"
        group="places"
        animation="200"
        ghost-class="ghost"
        itemKey="id"
      >
        <template #item="{ element }">
          <PlaceCard
            :place="element"
            :show-add-button="false"
            :is-active="element.id === activePlace?.id"
            @remove-from-schedule="onRemoveFromSchedule"
            @activate-place-card="onActivatePlaceCard"
            :show-remove-button="!hideButtons"
            :hide-buttons="hideButtons"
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
      type: Object,
      default: null,
    },
    hideButtons: {
      // hideButtons 속성 추가
      type: Boolean,
      required: true,
    },
  },
  emits: [
    "update-current-day",
    "add-day",
    "remove-from-schedule",
    "activate-place-card",
    "update-places-order",
  ],
  data() {
    return {
      currentDayPlaces: [], // 현재 날짜의 장소 데이터를 관리
    };
  },
  watch: {
    // `days`가 변경될 때 currentDayPlaces를 동기화
    days: {
      handler(newDays) {
        const dayData = newDays.find((d) => d.day === this.currentDay);
        this.currentDayPlaces = dayData ? [...dayData.places] : [];
      },
      immediate: true,
      deep: true,
    },
    // `currentDay`가 변경될 때 currentDayPlaces를 동기화
    currentDay(newDay) {
      const dayData = this.days.find((d) => d.day === newDay);
      this.currentDayPlaces = dayData ? [...dayData.places] : [];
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
    onReorder() {
      // 순서 변경 후 이벤트 발생
      this.$emit("update-places-order", {
        day: this.currentDay,
        places: this.currentDayPlaces,
      });

      // 변경된 순서를 days에 반영
      const dayData = this.days.find((d) => d.day === this.currentDay);
      if (dayData) {
        dayData.places = [...this.currentDayPlaces];
      }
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
