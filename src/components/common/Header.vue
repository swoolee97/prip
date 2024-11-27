<template>
  <nav class="navbar">
    <div class="logo">
      <router-link to="/">PRIP</router-link>
    </div>
    <div class="navbar-items">
      <router-link to="/" class="navbar-item" @click="closeMenu"
        >Home</router-link
      >
      <router-link to="/board" class="navbar-item" @click="closeMenu"
        >지역별 게시판</router-link
      >
      <router-link to="/festival" class="navbar-item" @click="closeMenu"
        >축제</router-link
      >
      <!-- <router-link to="/qna" class="navbar-item" @click="closeMenu"
        >QnA</router-link
      > -->
    </div>
    <div class="auth" @click.self="closeMenu">
      <!-- 로그인 상태에 따라 버튼을 변경 -->
      <div v-if="isLoggedIn" class="profile">
        <img
          :src="profileImage"
          alt="Profile"
          class="profile-icon"
          @click.stop="toggleMenu"
        />
        <!-- 드롭다운 메뉴 -->
        <ul v-show="showMenu" class="dropdown-menu">
          <li @click="goToMyPage">마이페이지</li>
          <li @click="logout">로그아웃</li>
        </ul>
      </div>
      <button v-else class="login-button" @click="goToAuth">LOGIN</button>
    </div>
  </nav>
</template>
<script>
import { useAuthStore } from "@/stores/auth";
import profileImage from "@/assets/default-profile.png";

export default {
  name: "Header",
  data() {
    return {
      showMenu: false, // 드롭다운 메뉴 상태
    };
  },
  computed: {
    // 로그인 여부 확인
    isLoggedIn() {
      const authStore = useAuthStore();
      return !!authStore.token; // Access Token 여부로 로그인 상태 확인
    },
    // 유저의 프로필 이미지 가져오기
    profileImage() {
      const authStore = useAuthStore();
      return authStore.profileImage || profileImage; // 기본 이미지 설정
    },
  },
  methods: {
    // 로그인 페이지 이동
    goToAuth() {
      this.$router.push("/auth");
      this.closeMenu(); // 메뉴 닫기
    },

    // 드롭다운 메뉴 보이기/숨기기
    toggleMenu() {
      this.showMenu = !this.showMenu;
    },

    // 드롭다운 메뉴 닫기
    closeMenu() {
      if (this.showMenu) {
        this.showMenu = false;
      }
    },

    // 마이페이지 이동
    goToMyPage() {
      this.$router.push("/mypage");
      this.closeMenu(); // 메뉴 닫기
    },

    // 로그아웃 처리
    logout() {
      const authStore = useAuthStore();
      authStore.logout();
      this.closeMenu(); // 메뉴 닫기
    },

    // 외부 클릭 감지
    handleOutsideClick(event) {
      if (this.showMenu && !this.$el.contains(event.target)) {
        this.closeMenu();
      }
    },
  },
  mounted() {
    // 외부 클릭 이벤트 등록
    document.addEventListener("click", this.handleOutsideClick);
  },
  beforeUnmount() {
    // 외부 클릭 이벤트 제거
    document.removeEventListener("click", this.handleOutsideClick);
  },
};
</script>

<style scoped>
/* 동일한 스타일 */
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #ffffff;
  padding: 1rem 3rem;
  border-bottom: 2px solid #f0f0f0;
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000;
  box-sizing: border-box;
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  color: #4ecdc4;
}

.logo a {
  text-decoration: none;
  color: inherit;
}

.navbar-items {
  display: flex;
  gap: 2rem;
}

.navbar-item {
  color: #7f8c8d;
  text-decoration: none;
  font-size: 1rem;
  font-weight: 500;
  transition: color 0.3s ease;
}

.navbar-item:hover {
  color: #4ecdc4;
}

.auth {
  position: relative;
}

.login-button {
  background-color: #4ecdc4;
  color: white;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 25px;
  font-size: 0.9rem;
  font-weight: bold;
  cursor: pointer;
  transition: all 0.3s ease;
}

.login-button:hover {
  background-color: #3fb7a8;
  box-shadow: 0px 4px 12px rgba(78, 205, 196, 0.3);
}

.profile {
  position: relative;
  cursor: pointer;
}

.profile-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.profile-icon:hover {
  transform: scale(1.1);
}

.dropdown-menu {
  position: absolute;
  top: 55px;
  right: 0;
  background-color: #ffffff;
  border: 1px solid #e5e5e5;
  border-radius: 8px;
  box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
  padding: 0.5rem 0;
  list-style: none;
  z-index: 2000;
  width: 150px;
}

.dropdown-menu li {
  padding: 0.8rem 1rem;
  text-align: left;
  font-size: 0.9rem;
  font-weight: 500;
  color: #7f8c8d;
  cursor: pointer;
  transition: background-color 0.3s ease, color 0.3s ease;
}

.dropdown-menu li:hover {
  background-color: #f8f8f8;
  color: #4ecdc4;
}
</style>
