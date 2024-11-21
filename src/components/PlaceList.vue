<template>
  <div class="place-list">
    <!-- 탭 헤더 -->
    <div class="tab-header">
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
      <!-- 장소 검색 탭 -->
      <div v-if="currentTab === 'search'">
        <PlaceCard
          v-for="place in places"
          :key="place.id"
          :place="place"
          :show-add-button="!place.isAdded"
          @add-to-schedule="onAddToSchedule"
        />
      </div>

      <!-- 주변 장소 보기 탭 -->
      <div v-else>
        <p>주변 장소 보기 탭입니다. 여기에 필요한 데이터를 추가하세요!</p>
      </div>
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
  },
  emits: ["add-to-schedule", "fetch-more", "change-tab"],
  methods: {
    onAddToSchedule(place) {
      this.$emit("add-to-schedule", place);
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
}
</style>
