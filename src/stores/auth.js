import { defineStore } from "pinia";
import axios from "@/utils/authAxios"; // 기본 Axios 인스턴스
import refreshInstance from "@/utils/refreshAxios"; // Refresh Token 전용 Axios 인스턴스

export const useAuthStore = defineStore("auth", {
  state: () => ({
    token: null, // 현재 Access Token
    id: null, // 유저 ID
    profileImage: null, // 유저 프로필 이미지 URL
  }),
  actions: {
    // Access Token 저장
    setToken(accessToken) {
      this.token = accessToken;
      console.log("로그인 성공: Access Token 저장 완료");
    },

    setId(id) {
      this.id = id;
    },

    getId() {
      return this.id;
    },

    setProfileImage(profileImageUrl) {
      this.profileImage = profileImageUrl;
    },

    // Access Token 만료 여부 확인
    isTokenExpired() {
      if (!this.token) return true;
      const payload = JSON.parse(atob(this.token.split(".")[1]));
      return Date.now() >= payload.exp * 1000;
    },

    // Refresh Token 존재 여부 확인
    hasRefreshToken() {
      return document.cookie.includes("refreshToken=");
    },

    // 최초 로그인
    async login(signInData) {
      try {
        console.log("로그인 시도:", signInData);
        const response = await axios.post("/api/auth/sign-in", signInData);
        const { accessToken, id, profileImage } = response.data;
        console.log('##############')
        console.log(accessToken)
        console.log('PPPPPPPPPPPPPPPPP')
        console.log(id)
        // Access Token 저장
        console.log(11111111)
        this.setToken(accessToken);
        console.log(2222222)
        this.setId(id);
        console.log('id :', id)
        this.setProfileImage(profileImage)
        await this.fetchMyInfo(); // 로그인 후 유저 정보 갱신
        return true;
      } catch (error) {
        console.error("로그인 실패:", error.response?.data || error.message);
        return false;
      }
    },

    // Access Token 갱신
    async refreshAccessToken() {
      try {
        // Refresh Token을 이용해 새로운 Access Token 발급 요청
        const response = await refreshInstance.post("/api/auth/refresh", null, {
          withCredentials: true, // 쿠키 전송 허용
        });

        // 새 Access Token 저장
        const newAccessToken = response.data.accessToken;
        this.setToken(newAccessToken);
        console.log("Access Token 갱신 성공:", newAccessToken);
        return newAccessToken;
      } catch (error) {
        console.error(
          "Access Token 갱신 실패:",
          error.response?.data || error.message
        );
        return null; // 갱신 실패 시 null 반환
      }
    },

    // 새로고침 시 초기 상태 처리
    async initializeAuth() {
      try {
        console.log("새로고침: Access Token 복구 시도");
        const newToken = await this.refreshAccessToken(); // Refresh Token으로 Access Token 갱신 시도
        if (!newToken) {
          // 갱신 실패 시 초기화 종료
          console.log("Access Token 갱신 실패: 인증 상태 유지 불가");
          return;
        }
        await this.fetchMyInfo(); // 유저 정보 갱신
        console.log("새로고침: 인증 상태 유지 성공");
      } catch (error) {
        console.error("인증 초기화 실패:", error);
      }
    },

    // 로그아웃
    async logout() {
      try {
        // 서버로 로그아웃 요청 전송
        await axios.post("/api/auth/sign-out", null, {
          headers: {
            Authorization: `Bearer ${this.token}`, // Access Token 포함
          },
          withCredentials: true, // 쿠키 포함
        });

        // 로그아웃 성공 시 상태 초기화
        this.token = null;
        this.id = null;
        this.profileImage = null;

        alert("로그아웃되었습니다.");
      } catch (error) {
        console.error("로그아웃 실패:", error.response?.data || error.message);
        alert("로그아웃 중 오류가 발생했습니다.");
      }
    },

    // 마이페이지 정보 조회 및 상태 업데이트
    async fetchMyInfo() {
      try {
        const response = await axios.get("/api/users/my-page", {
          headers: {
            Authorization: `Bearer ${this.token}`, // Access Token 포함
          },
        });
        const { userId, profileImage } = response.data;

        // 유저 정보 상태 업데이트
        this.setProfileImage(profileImage);
        this.setId(userId)

        return response.data; // MyPageInfo 반환
      } catch (error) {
        console.error(
          "마이페이지 정보 조회 실패:",
          error.response?.data || error.message
        );
      }
    },

    // 인증 상태 확인
    isAuthorized() {
      return this.token !== null && this.token !== ""; // 빈 문자열도 허용하지 않음
    },

    // 게시물 작성자 확인
    isMyContent(id) {
      console.log(this.id);
      return this.id === id;
    },
  },
});
