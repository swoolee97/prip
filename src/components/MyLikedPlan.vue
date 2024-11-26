<template>
  <div class="liked-plans-container">
    <h2 class="section-title">내가 좋아요한 플랜</h2>
    <div v-if="isLoading" class="loading">좋아요한 플랜을 불러오는 중...</div>
    <div v-else-if="plans.length === 0" class="empty">
      좋아요한 플랜이 없습니다.
    </div>
    <div v-else class="plan-grid">
      <!-- PlanCard를 이용해 좋아요한 플랜 렌더링 -->
      <PlanCard
        v-for="plan in plans"
        :key="plan.id"
        :id="plan.id"
        :title="plan.title"
        :description="plan.description"
        :image-url="plan.imageUrl"
        :liked="plan.liked"
        @plan-click="goToPlan"
      />
    </div>
  </div>
</template>

<script>
import PlanCard from "@/components/PlanCard.vue"; // PlanCard 컴포넌트 가져오기
import authAxios from "@/utils/authAxios"; // 인증된 Axios 인스턴스
import defaultImage from "@/assets/plan-default-image.png";

export default {
  name: "MyLikedPlans",
  components: {
    PlanCard,
  },
  data() {
    return {
      plans: [], // 좋아요한 플랜 데이터를 저장할 배열
      isLoading: true, // 로딩 상태
    };
  },
  methods: {
    async fetchLikedPlans() {
      try {
        // API 요청으로 좋아요한 플랜 데이터 가져오기
        const response = await authAxios.get("/api/users/liked");
        this.plans = response.data.map((plan) => ({
          ...plan,
          imageUrl: plan.imageUrl || defaultImage,
        }));
      } catch (error) {
        console.error("좋아요한 플랜 데이터를 불러오는 중 오류 발생:", error);
        alert("좋아요한 플랜 데이터를 불러오는 중 오류가 발생했습니다.");
      } finally {
        this.isLoading = false; // 로딩 상태 해제
      }
    },
    goToPlan(planId) {
      // 특정 플랜의 상세 페이지로 이동
      this.$router.push({ name: "planDetail", params: { id: planId } });
    },
  },
  async mounted() {
    await this.fetchLikedPlans(); // 컴포넌트가 마운트되면 API 호출
  },
};
</script>

<style scoped>
.liked-plans-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.section-title {
  font-size: 1.8rem;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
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
  grid-template-columns: repeat(2, 1fr); /* 2열 그리드 */
  gap: 20px; /* 카드 간격 */
}
</style>
