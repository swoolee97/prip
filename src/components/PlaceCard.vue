<template>
  <div class="place-card">
    <img :src="place.imageUrl" alt="Place Image" class="place-image" />
    <div class="place-info">
      <div class="place-title">{{ place.title }}</div>
      <div class="place-category">{{ place.category }}</div>
      <div class="place-address">{{ place.address }}</div>
      <div class="place-meta">
        <span class="likes">❤️ {{ place.likes }}</span>
        <span class="rating">⭐ {{ place.rating }}</span>
      </div>
    </div>
    <button v-if="showAddButton" class="add-button" @click="addToSchedule">
      +
    </button>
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
      default: false, // 기본값: 버튼 표시 안 함
    },
  },
  emits: ["add-to-schedule"],
  methods: {
    addToSchedule() {
      this.$emit("add-to-schedule", this.place);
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
  gap: 4px; /* 텍스트 간격 */
}

.place-title {
  font-weight: bold;
  font-size: 16px;
  text-align: left;
}

.place-category {
  font-size: 14px;
  color: #888;
  text-align: left;
}

.place-address {
  font-size: 12px;
  color: #aaa;
  text-align: left;
}

.place-meta {
  display: flex;
  gap: 10px;
  font-size: 12px;
  color: #555;
  align-items: center; /* 수평 정렬 */
}

/* 버튼 크기 수정 */
.add-button {
  background-color: #f0f0f0;
  border: none;
  padding: 5px 15px; /* 좌우 패딩 증가 */
  font-size: 18px;
  cursor: pointer;
  border-radius: 4px;
}
</style>
