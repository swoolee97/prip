// router/index.js
import { createRouter, createWebHistory } from 'vue-router';
import HomeView from '@/views/HomeView.vue';
import PlanView from '@/views/PlanView.vue';
import BoardView from '@/views/BoardView.vue';
import AuthView from '@/views/AuthView.vue';

const routes = [
  { path: '/', name: 'Home', component: HomeView },
  { path: '/plan', name: 'Plan', component: PlanView },
  { path: '/board', name: 'Board', component: BoardView },
  { path: '/auth', name: 'Auth', component: AuthView },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
