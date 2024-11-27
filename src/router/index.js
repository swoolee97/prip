// router/index.js
import { createRouter, createWebHashHistory } from "vue-router";
// import { useAuthStore } from "@/stores/auth";
import HomeView from "@/views/HomeView.vue";
import CreatePlanView from "@/views/PlanCreateView.vue";
import BoardView from "@/views/BoardView.vue";
import AuthView from "@/views/AuthView.vue";
import PlanListView from "@/views/PlanListView.vue";
import PlanDetailView from "@/views/PlanDetailView.vue";
import QnAView from "@/views/QnAView.vue";
import QnaForm from "@/components/QnAForm.vue";
import BoardList from "@/components/BoardList.vue";
import PostCreateView from "@/views/PostCreateView.vue";
import FestivalView from "@/views/FestivalView.vue";
import MyPageView from "@/views/MyPageView.vue";
import ProfileView from "@/views/ProfileView.vue";
import BoardDetailView from "@/views/BoardDetailView.vue";
import EditPostView from "@/views/EditPostView.vue";
import MyPlanView from "@/views/MyPlanView.vue";

const routes = [
  { path: "/", name: "Home", component: HomeView },
  { path: "/board", name: "Board", component: BoardView },
  { path: "/auth", name: "Auth", component: AuthView },
  { path: "/plans", name: "plans", component: PlanListView }, // 쿼리 파라미터로 지역 처리
  {
    path: "/create-plan/:region",
    name: "createPlanView",
    component: CreatePlanView,
    props: true,
  },
  {
    path: "/plans/:id",
    name: "planDetail",
    component: PlanDetailView,
    props: true,
  }, // 플랜 상세 보기 추가
  { path: "/qna", name: "QnA", component: QnAView },
  { path: "/qna/create", name: "CreateQna", component: QnaForm },
  { path: "/qna/edit/:id", name: "EditQna", component: QnaForm, props: true },
  {
    path: "/board/:region",
    name: "RegionBoard",
    component: BoardList,
    props: true,
  },
  {
    path: "/board/:region/create",
    name: "PostCreateView",
    component: PostCreateView,
    props: true,
  },
  { path: "/festival", name: "festival", component: FestivalView },
  { path: "/mypage", name: "mypage", component: MyPageView },
  { path: "/profile", name: "profile", component: ProfileView },
  {
    path: "/board/:region/detail/:postId",
    name: "BoardDetailView",
    component: BoardDetailView,
    props: true,
  },
  {
    path: "/board/:region/edit/:postId",
    name: "EditPostView",
    component: EditPostView,
    props: true,
  },
  {
    path: "/plan/:id",
    name: "MyPlanView",
    component: MyPlanView,
  },
];

const router = createRouter({
  history: createWebHashHistory(),
  routes,
});

export default router;
