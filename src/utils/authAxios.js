import axios from "axios";
import { useAuthStore } from "@/stores/auth";

// 기본 Axios 인스턴스
const instance = axios.create({
  baseURL: "http://localhost:8080",
  withCredentials: true, // 쿠키 전송 허용
});

// 요청 인터셉터: Access Token 자동 추가
instance.interceptors.request.use(async (config) => {
  const authStore = useAuthStore();

  // 비인증 요청(로그인, 회원가입, 로그아웃 등)은 인터셉터 제외
  const nonAuthEndpoints = [
    "/api/auth/sign-in",
    "/api/auth/sign-up",
    "/api/auth/sign-out",
    "/api/auth/refresh",
  ];
  if (nonAuthEndpoints.includes(config.url)) {
    return config; // 인터셉터 동작하지 않음
  }

  // Access Token이 없거나 만료되었으면 갱신
  if (!authStore.token || authStore.isTokenExpired()) {
    const newToken = await authStore.refreshAccessToken();
    if (!newToken) {
      throw new Error("Access Token 갱신 실패");
    }
  }

  // Authorization 헤더에 Access Token 추가
  config.headers.Authorization = `Bearer ${authStore.token}`;
  return config;
});

export default instance;
