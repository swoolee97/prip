// router/index.js
import { createRouter, createWebHashHistory } from 'vue-router';
import HomeView from '@/views/HomeView.vue';
import CreatePlanView from '@/views/CreatePlanView.vue';
import BoardView from '@/views/BoardView.vue';
import AuthView from '@/views/AuthView.vue';
import PlanListView from "@/views/PlanListView.vue";
import PlanDetailView from "@/views/PlanDetailView.vue";

const routes = [
  { path: '/', name: 'Home', component: HomeView },
  { path: '/board', name: 'Board', component: BoardView },
  { path: '/auth', name: 'Auth', component: AuthView },
  { path: "/plans", name: "plans", component: PlanListView }, // 쿼리 파라미터로 지역 처리
  { path: "/create-plan/:region", name: "createPlanView", component: CreatePlanView, props: true },
  { path: "/plans/:id", name: "planDetail", component: PlanDetailView, props: true }, // 플랜 상세 보기 추가
];

const router = createRouter({
  history: createWebHashHistory(),
  routes,
});

export default router;

