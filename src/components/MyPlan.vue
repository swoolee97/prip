<template>
  <div class="plan-container">
    <h2 class="section-title">나의 일정</h2>
    <div v-if="isLoading" class="loading">일정을 불러오는 중...</div>
    <div v-else-if="plans.length === 0" class="empty">
      등록된 일정이 없습니다.
    </div>
    <div v-else class="plan-grid">
      <!-- PlanCard 컴포넌트를 이용해 각 일정을 렌더링 -->
      <PlanCard
        v-for="plan in plans"
        :key="plan.id"
        :id="plan.id"
        :title="plan.title"
        :description="plan.description"
        :image-url="plan.imageUrl"
        @plan-click="goToPlan"
      />
    </div>
  </div>
</template>

<script>
import PlanCard from "@/components/PlanCard.vue"; // PlanCard 컴포넌트 가져오기
import { useAuthStore } from "@/stores/auth";
import authAxios from "@/utils/authAxios"; // 인증된 Axios 인스턴스

export default {
  name: "MyPlan",
  components: {
    PlanCard,
  },
  data() {
    return {
      plans: [], // 플랜 데이터를 저장할 배열
      isLoading: true, // 로딩 상태
    };
  },
  methods: {
    async fetchPlans() {
      const authStore = useAuthStore(); // Pinia store 가져오기
      const userId = authStore.id; // 유저 ID 가져오기

      if (!userId) {
        console.error(
          "유저 ID가 정의되지 않았습니다. 로그인 상태를 확인하세요."
        );
        alert("로그인 상태가 확인되지 않아 데이터를 불러올 수 없습니다.");
        return;
      }

      try {
        const response = await authAxios.get(`/api/plan/user/${userId}`);
        this.plans = response.data.map((plan) => ({
          ...plan,
          imageUrl: plan.imageUrl || "@/assets/plan-default-image.png",
        }));
      } catch (error) {
        console.error("플랜 데이터를 가져오는 중 오류 발생:", error);
        alert("플랜 데이터를 불러오는 중 오류가 발생했습니다.");
      } finally {
        this.isLoading = false;
      }
    },
    goToPlan(planId) {
      // 특정 플랜의 상세 페이지로 이동
      this.$router.push({ name: "PlanDetailView", params: { id: planId } });
    },
  },
  async mounted() {
    await this.fetchPlans(); // 컴포넌트가 마운트되면 플랜 데이터 가져오기
  },
};
</script>

<style scoped>
.plan-container {
  padding: 20px;
}

.section-title {
  font-size: 1.8rem;
  font-weight: bold;
  margin-bottom: 20px;
}

.loading,
.empty {
  text-align: center;
  margin-top: 20px;
  font-size: 1.2rem;
  color: #888;
}

.plan-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}
</style>
