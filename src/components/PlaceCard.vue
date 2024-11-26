<template>
  <div
    class="place-card"
    :class="{ active: isActive }"
    @click="activatePlaceCard"
  >
    <img :src="place.imageUrl" alt="Place Image" class="place-image" />
    <div class="place-info">
      <div class="place-title-wrapper">
        <div class="place-title">{{ place.title }}</div>
      </div>
      <div class="place-address-wrapper">
        <span :class="contentTypeClass" class="place-category">
          {{ contentTypeText }}
        </span>
        <div class="place-address">{{ place.address }}</div>
      </div>
    </div>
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
      default: false, // 기본값은 버튼을 보이도록 설정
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
.place-card {
  display: flex;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #eaeaea;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.place-card.active {
  background-color: #eef7ff; /* 활성화 시 배경색 */
  border-left: 5px solid #007bff; /* 활성화 표시 */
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

.place-title-wrapper {
  display: flex;
  align-items: center;
  gap: 6px; /* 제목과 배지 사이 여백 */
}

.place-title {
  font-weight: bold;
  font-size: 14px; /* 제목 글자 크기 */
  color: #333;
}

/* Address와 Category 배치 */
.place-address-wrapper {
  display: flex;
  align-items: center;
  gap: 6px; /* 카테고리와 주소 사이 여백 */
  margin-top: 4px;
}

.place-category {
  padding: 2px 6px;
  font-size: 12px;
  border-radius: 4px;
  color: white;
  flex-shrink: 0; /* 카테고리가 줄어들지 않게 고정 */
}

/* Address 스타일 */
.place-address {
  font-size: 12px; /* 주소 글자 크기 */
  color: #666; /* 더 연한 색상 */
  white-space: nowrap; /* 한 줄로 제한 */
  overflow: hidden; /* 넘칠 경우 숨김 */
  text-overflow: ellipsis; /* ...으로 표시 */
  flex-grow: 1; /* 주소가 남은 공간을 차지 */
}

/* ContentType-specific styles */
.badge-attraction {
  background-color: #2196f3; /* Blue */
}

.badge-restaurant {
  background-color: #ff9800; /* Orange */
}

.badge-stay {
  background-color: #4caf50; /* Green */
}

.badge-default {
  background-color: #9e9e9e; /* Gray */
}

.add-button,
.remove-button {
  padding: 5px 10px;
  font-size: 14px;
  cursor: pointer;
}

.add-button {
  background-color: #4caf50;
  color: white;
  border: none;
  border-radius: 5px;
}

.remove-button {
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 5px;
}

.add-button:hover {
  background-color: #45a049;
}

.remove-button:hover {
  background-color: #d32f2f;
}
.place-card.active {
  background-color: #eef7ff; /* 활성화 시 배경색 */
  border-left: 5px solid #007bff; /* 활성화 표시 */
}
</style>
