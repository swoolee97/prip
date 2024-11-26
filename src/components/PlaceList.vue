<template>
  <div class="place-list">
    <!-- 탭 헤더: hideTabs가 false일 때만 표시 -->
    <div v-if="!hideTabs" class="tab-header">
      <button
        :class="{ active: currentTab === 'search' }"
        @click="$emit('change-tab', 'search')"
      >
        장소 검색
      </button>
      <button
        :class="{ active: currentTab === 'nearby' }"
        @click="$emit('change-tab', 'nearby')"
      >
        주변 장소 보기
      </button>
    </div>

    <!-- 탭 콘텐츠 -->
    <div class="tab-content" @scroll="handleScroll">
      <!-- 장소 리스트 -->
      <PlaceCard
        v-for="place in places"
        :key="place.id"
        :place="place"
        :show-add-button="!disableAddButton && !place.isAdded"
        :show-remove-button="!disableAddButton && place.isAdded"
        @add-to-schedule="onAddToSchedule"
        @activate-place-card="$emit('activate-place', place)"
        :isActive="place.id === activePlaceId"
        :hide-buttons="hideButtons"
      />
    </div>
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
    currentTab: {
      type: String,
      required: true, // 'search' 또는 'nearby'
    },
    hideTabs: {
      type: Boolean,
      default: false, // 기본값: 탭을 보이도록 설정
    },
    disableAddButton: {
      type: Boolean,
      default: false, // 기본값: 추가 버튼 활성화
    },
    activePlaceId: {
      type: String,
      default: null, // 현재 활성화된 장소 ID
    },
    hideButtons: {
      type: Boolean,
      default: false, // 기본값은 버튼을 보이도록 설정
    },
  },
  emits: ["add-to-schedule", "fetch-more", "change-tab", "activate-place"],
  methods: {
    onAddToSchedule(place) {
      if (!place.isAdded) {
        this.$emit("add-to-schedule", place);
      }
    },
    handleScroll(event) {
      const { scrollTop, scrollHeight, clientHeight } = event.target;
      if (scrollTop + clientHeight >= scrollHeight - 50) {
        // 스크롤이 끝에 도달했을 때 fetch-more 이벤트 발생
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
  height: 100%; /* 부모 높이에 맞게 설정 */
  overflow-y: auto; /* 스크롤 활성화 */
}

.tab-header {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}

.tab-header button {
  flex: 1;
  padding: 10px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
}

.tab-header button.active {
  background-color: #007bff;
  color: white;
}

.tab-content {
  flex-grow: 1;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 15px;
  max-height: calc(100% - 50px); /* 탭 헤더를 제외한 영역 */
}
</style>
