<template>
  <div
    class="place-card"
    :class="{ active: isActive }"
    @click="activatePlaceCard"
  >
    <!-- 이미지 -->
    <img :src="place.imageUrl" alt="Place Image" class="place-image" />

    <!-- 정보와 버튼 정렬 -->
    <div class="content-wrapper">
      <div class="place-info">
        <div class="place-title">{{ place.title }}</div>
        <div class="place-address-wrapper">
          <span :class="contentTypeClass" class="place-category">
            {{ contentTypeText }}
          </span>
          <span class="place-address">{{ place.address }}</span>
        </div>
      </div>

      <!-- 버튼 -->
      <button
        v-if="!hideButtons && showAddButton"
        class="add-button"
        @click.stop="addToSchedule"
      >
        +
      </button>
      <button
        v-if="!hideButtons && showRemoveButton"
        class="remove-button"
        @click.stop="removeFromSchedule"
      >
        -
      </button>
    </div>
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
    showRemoveButton: {
      type: Boolean,
      default: false,
    },
    hideButtons: {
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
      this.$emit("activate-place-card", this.place);
    },
  },
  computed: {
    contentTypeText() {
      switch (this.place.contentType) {
        case "ATTRACTION":
          return "명소";
        case "RESTAURANT":
          return "음식점";
        case "STAY":
          return "숙소";
        default:
          return "기타";
      }
    },
    contentTypeClass() {
      switch (this.place.contentType) {
        case "ATTRACTION":
          return "badge-attraction";
        case "RESTAURANT":
          return "badge-restaurant";
        case "STAY":
          return "badge-stay";
        default:
          return "badge-default";
      }
    },
  },
};
</script>

<style scoped>
/* 카드 레이아웃 */
.place-card {
  display: flex;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #eaeaea;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.place-card.active {
  background-color: #eef7ff;
  border-left: 5px solid #007bff;
}

/* 이미지 */
.place-image {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  object-fit: cover;
  margin-right: 10px;
}

/* 콘텐츠와 버튼 정렬 */
.content-wrapper {
  display: flex;
  align-items: center; /* 수직 정렬 */
  justify-content: space-between;
  flex-grow: 1;
  gap: 10px;
}

/* 정보 */
.place-info {
  flex-grow: 1; /* 정보가 공간을 차지하도록 설정 */
}

.place-title {
  font-weight: bold;
  font-size: 14px;
  color: #333;
}

.place-address-wrapper {
  display: flex;
  align-items: center;
  margin-top: 4px;
  gap: 6px;
}

.place-category {
  padding: 2px 6px;
  font-size: 12px;
  border-radius: 4px;
  color: white;
  flex-shrink: 0;
}

.place-address {
  font-size: 12px;
  color: #666;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* 버튼 */
.add-button,
.remove-button {
  width: 30px;
  height: 30px;
  font-size: 16px;
  font-weight: bold;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

.add-button {
  background-color: #4caf50;
}

.add-button:hover {
  background-color: #45a049;
}

.remove-button {
  background-color: #f44336;
}

.remove-button:hover {
  background-color: #d32f2f;
}

/* 배지 색상 */
.badge-attraction {
  background-color: #2196f3;
}

.badge-restaurant {
  background-color: #ff9800;
}

.badge-stay {
  background-color: #4caf50;
}

.badge-default {
  background-color: #9e9e9e;
}
</style>
