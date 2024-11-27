<template>
  <div class="header-search-container">
    <!-- 상단 여행지와 날짜 정보 -->
    <div class="header-info">
      <h2 class="location-title">{{ region }}</h2>
      <!-- <span class="date-range">2024.11.15(금) - 2024.11.16(토)</span> -->
    </div>

    <!-- 탭 메뉴 -->
    <!-- <div class="tabs">
      <button
        :class="{ active: activeTab === 'select' }"
        @click="activeTab = 'select'"
      >
        장소 선택
      </button>
      <button
        :class="{ active: activeTab === 'register' }"
        @click="activeTab = 'register'"
      >
        신규 장소 등록
      </button>
    </div> -->

    <!-- 검색 바 -->
    <div class="search-bar">
      <input
        type="text"
        placeholder="장소명을 입력하세요"
        v-model="searchQuery"
        @keyup.enter="emitSearch"
      />
      <button @click="search">
        <!-- <img src="search-icon.png" alt="search icon" /> -->
      </button>
    </div>

    <!-- 필터 버튼 -->
    <div class="filter-buttons">
      <button
        v-for="(filter, index) in filters"
        :key="index"
        @click="applyFilter(filter)"
      >
        {{ filter }}
      </button>
    </div>
  </div>
</template>

<script>
export default {
  name: "HeaderSearch",
  data() {
    return {
      activeTab: "select", // 현재 활성화된 탭
      searchQuery: "", // 검색어
      // filters: ["추천 장소", "명소", "식당", "카페"], // 필터 버튼 목록
    };
  },
  props: {
    region: {
      type: String,
      required: true,
    },
  },
  methods: {
    search() {
      // 검색 실행 로직 (추후 구현)
      console.log("검색어:", this.searchQuery);
    },
    applyFilter(filter) {
      // 필터 적용 로직 (추후 구현)
      console.log("필터:", filter);
    },
    emitSearch() {
      if (this.searchQuery.trim()) {
        this.$emit("search", this.searchQuery.trim()); // 부모 컴포넌트로 검색어 전달
      }
    },
  },
};
</script>

<style scoped>
.header-search-container {
  padding: 10px;
  border-bottom: 1px solid #eaeaea;
}

.header-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.location-title {
  font-size: 24px;
  font-weight: bold;
}

.date-range {
  color: #666;
}

.tabs {
  display: flex;
  margin-top: 10px;
  border-bottom: 2px solid #eaeaea;
}

.tabs button {
  flex: 1;
  padding: 10px;
  font-size: 16px;
  background: none;
  border: none;
  border-bottom: 2px solid transparent;
  cursor: pointer;
}

.tabs button.active {
  color: #007bff; /* 활성화된 탭의 색상 */
  border-bottom-color: #007bff;
}

.search-bar {
  display: flex;
  align-items: center;
  margin-top: 10px;
}

.search-bar input {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.search-bar button {
  background: none;
  border: none;
  cursor: pointer;
  margin-left: 5px;
}

.filter-buttons {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}

.filter-buttons button {
  padding: 5px 15px;
  border: 1px solid #ddd;
  border-radius: 15px;
  background-color: #f8f8f8;
  cursor: pointer;
}
</style>
