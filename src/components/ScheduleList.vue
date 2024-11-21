<template>
  <div class="schedule-container">
    <div class="schedule-header">
      <button @click="prevDay" :disabled="currentDay === 1">←</button>
      <h2>{{ currentDay }}일차</h2>
      <button @click="nextDay" :disabled="currentDay === days.length">→</button>
      <button @click="addDay">+</button>
    </div>
    <div class="day-schedule">
      <PlaceCard
        v-for="(place, index) in currentDayPlaces"
        :key="index"
        :place="place"
        :show-add-button="false"
        :is-active="place.id === activePlace?.id"
        @remove-from-schedule="onRemoveFromSchedule"
        @activate-place-card="onActivatePlaceCard"
      />
    </div>
  </div>
</template>


<script>
import PlaceCard from "@/components/PlaceCard.vue";

export default {
  name: "ScheduleList",
  components: {
    PlaceCard,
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
