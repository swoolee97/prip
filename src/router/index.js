// router/index.js
import { createRouter, createWebHistory } from 'vue-router';
import HomeView from '@/views/HomeView.vue';
import CreatePlanView from '@/views/CreatePlanView.vue';
import BoardView from '@/views/BoardView.vue';
import AuthView from '@/views/AuthView.vue';
import PlanListView from "@/views/PlanListView.vue";

const routes = [
  { path: '/', name: 'Home', component: HomeView },
  // { path: '/plans', name: 'Plan', component: PlanView },
  { path: '/board', name: 'Board', component: BoardView },
  { path: '/auth', name: 'Auth', component: AuthView },
  { path: "/plans/:region", name: "plans", component: PlanListView, },
  { path: "/create-plan/:region", name: "createPlanView", component: CreatePlanView, props: true },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
