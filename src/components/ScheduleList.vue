<template>
  <div class="schedule-container">
    <div class="schedule-header">
      <button @click="prevDay" :disabled="currentDay === 1">←</button>
      <h2>{{ currentDay }}일차</h2>
      <button @click="nextDay" :disabled="currentDay === days.length">→</button>
      <button @click="addDay">+</button>
    </div>
    <div class="day-schedule">
      <ul>
        <li v-for="(place, index) in currentDayPlaces" :key="index">
          {{ place.title }}
        </li>
      </ul>
    </div>
  </div>
</template>

<script>
export default {
  name: "ScheduleList",
  props: {
    days: {
      type: Array,
      required: true,
    },
    currentDay: {
      type: Number,
      required: true,
    },
  },
  emits: ["update-current-day", "add-day"],
  computed: {
    // 현재 일차의 장소 리스트 가져오기
    currentDayPlaces() {
      const dayData = this.days.find((d) => d.day === this.currentDay);
      return dayData ? dayData.places : [];
    },
  },
  methods: {
    addDay() {
      this.$emit("add-day"); // 부모로 이벤트 전송
    },
    prevDay() {
      if (this.currentDay > 1)
        this.$emit("update-current-day", this.currentDay - 1);
    },
    nextDay() {
      if (this.currentDay < this.days.length)
        this.$emit("update-current-day", this.currentDay + 1);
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

.day-schedule ul {
  list-style-type: none;
  padding: 0;
}
</style>
