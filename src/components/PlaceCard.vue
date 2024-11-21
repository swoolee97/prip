<template>
  <div
    class="place-card"
    :class="{ active: isActive }"
    @click="activatePlaceCard"
  >
    <img :src="place.imageUrl" alt="Place Image" class="place-image" />
    <div class="place-info">
      <div class="place-title">{{ place.title }}</div>
      <div class="place-category">{{ place.category }}</div>
      <div class="place-address">{{ place.address }}</div>
    </div>
    <button v-if="showAddButton" class="add-button" @click="addToSchedule">
      +
    </button>
    <button v-else class="remove-button" @click="removeFromSchedule">-</button>
  </div>
</template>

<script>
export default {
  name: "PlaceCard",
  props: {
    place: {
      type: Object,
      required: true,
    },
    showAddButton: {
      type: Boolean,
      default: false,
    },
    isActive: {
      type: Boolean,
      default: false,
    },
  },
  emits: ["add-to-schedule", "remove-from-schedule", "activate-place-card"],
  methods: {
    addToSchedule() {
      this.$emit("add-to-schedule", this.place);
    },
    removeFromSchedule() {
      this.$emit("remove-from-schedule", this.place);
    },
    activatePlaceCard() {
      this.$emit("activate-place-card", this.place); // 이벤트 발생
    },
  },
};
</script>

<style scoped>
.place-card {
  display: flex;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #eaeaea;
}
.place-image {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  margin-right: 10px;
  object-fit: cover;
}
.place-info {
  flex-grow: 1;
  display: flex;
  flex-direction: column;
}
.place-coordinates {
  font-size: 12px;
  color: #888;
  margin-top: 5px;
}
.add-button,
.remove-button {
  padding: 5px 10px;
  font-size: 16px;
  cursor: pointer;
}
.place-card.active {
  background-color: #eef7ff; /* 활성화 시 배경색 변경 */
  border-left: 5px solid #007bff; /* 활성화 표시 */
}
</style>
