<template>
  <div class="plan-list-view">
    <h1>{{ region }}의 여행 플랜 목록</h1>

    <!-- 플랜 등록 버튼을 오른쪽 정렬하여 여백 조정 -->
    <div class="header-row">
      <button class="register-plan-button" @click="goToCreatePlanView">
        플랜 등록
      </button>
    </div>

    <!-- 플랜 리스트 -->
    <PlanList :plans="plansForRegion" />
  </div>
</template>

<script>
import PlanList from "@/components/PlanList.vue";

export default {
  name: "PlanListView",
  components: {
    PlanList,
  },
  data() {
    return {
      region: this.$route.params.region,
      plansForRegion: [
        {
          title: "성산 일출봉 플랜",
          description: "제주도의 성산 일출봉을 둘러보는 여행 플랜입니다.",
          imageUrl: "/good_eye_deer.jpg",
        },
        {
          title: "한라산 등반 플랜",
          description: "제주도 한라산 등반을 위한 플랜입니다.",
          imageUrl: "/good_eye_deer.jpg",
        },
        {
          title: "한라산 등반 플랜",
          description: "제주도 한라산 등반을 위한 플랜입니다.",
          imageUrl: "/good_eye_deer.jpg",
        },
        {
          title: "한라산 등반 플랜",
          description: "제주도 한라산 등반을 위한 플랜입니다.",
          imageUrl: "/good_eye_deer.jpg",
        },
      ],
    };
  },
  methods: {
    goToCreatePlanView() {
      this.$router.push({ name: "createPlanView" });
    },
  },
};
</script>

<style scoped>
.plan-list-view {
  padding: 1.5rem; /* 전체적인 패딩을 줄임 */
  max-width: 1200px;
  margin: 0 auto;
  position: relative;
  text-align: center;
}

.header-row {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 1rem; /* 버튼과 리스트 간격 줄임 */
}

.register-plan-button {
  padding: 0.6rem 1.2rem;
  font-size: 0.9rem;
  color: #fff;
  background-color: #4bd2c7;
  border: none;
  border-radius: 50px;
  cursor: pointer;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
  transition: background-color 0.3s ease;
}

.register-plan-button:hover {
  background-color: #3aaaa3;
}

@media (max-width: 768px) {
  .register-plan-button {
    padding: 0.5rem 1rem;
    font-size: 0.85rem;
  }
}
</style>
