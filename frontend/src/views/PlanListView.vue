<template>
  <div class="plan-list-view">
    <h1>{{ region }}의 여행 플랜 목록</h1>

    <!-- 플랜 등록 버튼 -->
    <div class="header-row">
      <button class="register-plan-button" @click="goToCreatePlanView">
        플랜 등록
      </button>
    </div>

    <!-- 플랜 리스트 -->
    <PlanList :plans="plans" @plan-click="navigateToPlanDetail" />

    <!-- 로딩 중 표시 -->
    <div v-if="loading" class="loading">로딩 중...</div>
  </div>
</template>

<script>
import axios from "axios"; // Axios for HTTP requests
import authAxios from "@/utils/authAxios";
import PlanList from "@/components/PlanList.vue";
import { useAuthStore } from "@/stores/auth"; // Pinia 스토어 사용

export default {
  name: "PlanListView",
  components: {
    PlanList,
  },
  data() {
    return {
      region: this.$route.query.region || "전체", // 쿼리에서 지역 가져오기
      plans: [], // 플랜 리스트
      page: 0, // 현재 페이지 번호
      size: 20, // 한 페이지 크기
      loading: false, // 로딩 상태
      lastPage: false, // 마지막 페이지 여부
    };
  },
  methods: {
    goToCreatePlanView() {
      this.$router.push({
        name: "createPlanView",
        params: { region: this.region },
      });
    },
    async fetchPlans() {
      if (this.loading || this.lastPage) return; // 중복 요청 방지
      this.loading = true;

      try {
        const params = {
          region: this.region,
          page: this.page,
          size: this.size,
        };
        const authStore = useAuthStore();
        const response = authStore.isAuthorized()
          ? await authAxios.get(`/api/plan`, { params })
          : await axios.get(`/api/plan`, { params });
        const data = response.data;

        this.plans = [...this.plans, ...data.content]; // 기존 플랜에 추가
        this.lastPage = data.last; // 마지막 페이지 여부 업데이트
      } catch (error) {
        console.error("플랜 데이터를 가져오는 중 오류 발생:", error);
      } finally {
        this.loading = false;
        this.page += 1; // 페이지 번호 증가
      }
    },
    navigateToPlanDetail(planId) {
      this.$router.push({ name: "planDetail", params: { id: planId } }); // 상세 페이지로 이동
    },
    handleScroll() {
      const scrollBottom =
        window.innerHeight + window.scrollY >= document.body.offsetHeight - 50;
      if (scrollBottom) {
        this.fetchPlans(); // 스크롤이 끝에 도달하면 플랜 추가 요청
      }
    },
    async handleLikeToggle({ id, liked }) {
      // 1. 로컬 데이터 업데이트 (즉시 반영)
      const planIndex = this.plans.findIndex((plan) => plan.id === id);
      if (planIndex !== -1) {
        this.plans[planIndex].liked = liked;
      }

      try {
        // 2. 서버로 좋아요 요청 보내기
        await authAxios.post("/api/plan/like", { id });
        console.log(
          `플랜 ID ${id}의 좋아요 상태가 ${liked ? "추가" : "삭제"}되었습니다.`
        );
      } catch (error) {
        console.error("좋아요 상태 변경 중 오류 발생:", error);
        // 3. 요청 실패 시 로컬 상태 복구
        if (planIndex !== -1) {
          this.plans[planIndex].liked = !liked;
        }
      }
    },
  },
  mounted() {
    this.fetchPlans(); // 컴포넌트가 마운트되었을 때 첫 요청
    window.addEventListener("scroll", this.handleScroll); // 스크롤 이벤트 리스너 추가
  },
  beforeDestroy() {
    window.removeEventListener("scroll", this.handleScroll); // 이벤트 리스너 제거
  },
  watch: {
    "$route.query.region"(newRegion) {
      this.region = newRegion; // 지역 업데이트
      this.plans = []; // 기존 데이터 초기화
      this.page = 0; // 페이지 초기화
      this.lastPage = false; // 마지막 페이지 초기화
      this.fetchPlans(); // 새 지역에 대해 데이터 요청
    },
  },
};
</script>

<style scoped>
.plan-list-view {
  padding: 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
  position: relative;
  text-align: center;
}

.header-row {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 1rem;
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

.loading {
  margin-top: 1rem;
  color: #666;
  font-size: 1rem;
}

@media (max-width: 768px) {
  .register-plan-button {
    padding: 0.5rem 1rem;
    font-size: 0.85rem;
  }
}
</style>
