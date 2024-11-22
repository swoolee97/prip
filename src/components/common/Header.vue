<template>
  <nav class="navbar">
    <div class="logo">
      <router-link to="/">PRIP</router-link>
    </div>
    <div class="navbar-items">
      <router-link to="/" class="navbar-item">Home</router-link>
      <router-link to="/board" class="navbar-item">지역별 게시판</router-link>
      <router-link to="/festival" class="navbar-item">축제</router-link>
      <router-link to="/qna" class="navbar-item">QnA</router-link>
    </div>
    <div class="auth" @click.self="closeMenu">
      <!-- 로그인 상태에 따라 버튼을 변경 -->
      <div v-if="isLoggedIn" class="profile">
        <img
          src="@/assets/default-profile.png"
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
import axios from "@/utils/axios";

export default {
  name: "Header",
  data() {
    return {
      showMenu: false, // 드롭다운 메뉴 상태
    };
  },
  computed: {
    isLoggedIn() {
      const authStore = useAuthStore();
      return !!authStore.token; // Access Token 여부로 로그인 상태 확인
    },
  },
  methods: {
    goToAuth() {
      this.$router.push("/auth"); // /auth 경로로 이동
    },
    toggleMenu() {
      this.showMenu = !this.showMenu; // 메뉴 보이기/숨기기 토글
    },
    closeMenu() {
      if (this.showMenu) {
        this.showMenu = false;
      }
    },
    goToMyPage() {
      this.$router.push("/mypage"); // 마이페이지로 이동
    },
    logout() {
      const authStore = useAuthStore();
      authStore.logout();
    },
  },
};
</script>

<style scoped>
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
  transition: opacity 0.3s ease, transform 0.3s ease;
  transform-origin: top right;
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

.dropdown-menu[style*="display: none"] {
  opacity: 0;
  transform: scaleY(0);
}

.dropdown-menu[style*="display: block"] {
  opacity: 1;
  transform: scaleY(1);
}
</style>
