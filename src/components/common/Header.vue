<template>
  <nav class="navbar">
    <div class="logo">
      <router-link to="/">PRIP</router-link>
    </div>
    <div class="navbar-items">
      <router-link to="/" class="navbar-item">Home</router-link>
      <router-link to="/plan" class="navbar-item">일정 보기</router-link>
      <router-link to="/board" class="navbar-item">지역별 게시판</router-link>
      <router-link to="/festival" class="navbar-item">축제</router-link>
    </div>
    <button class="login-button" @click="goToAuth">
      LOGIN
    </button>
  </nav>
</template>

<script>
export default {
  name: "Header",
  methods: {
    goToAuth() {
      this.$router.push("/auth"); // /auth 경로로 이동
    },
  },
};
</script>

<style scoped>
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #f8f8f8;
  padding: 1rem 3rem;
  border-radius: 0 0 2rem 2rem;
  box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000;
  box-sizing: border-box; /* 패딩으로 인해 요소가 잘리지 않도록 설정 */
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  color: #b3cde8;
  display: flex;
  align-items: center;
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
  color: #a6dcef;
  text-decoration: none;
  font-size: 1rem;
  font-weight: 500;
  transition: color 0.3s ease;
}

.navbar-item:hover {
  color: #c0b283;
}

.login-button {
  background-color: #4ecdc4;
  color: white;
  border: none;
  padding: 0.4rem 1rem; /* 버튼의 높이를 줄이기 위해 패딩을 조정 */
  border-radius: 0.5rem;
  font-size: 0.9rem; /* 폰트 크기 조정 */
  font-weight: bold;
  cursor: pointer;
  transition: background-color 0.3s ease, box-shadow 0.3s ease;
  box-shadow: 0px 4px 8px rgba(78, 205, 196, 0.4);
  align-self: center; /* 버튼이 잘리지 않도록 정렬 설정 */
  white-space: nowrap; /* 버튼이 줄바꿈되지 않도록 설정 */
}

.login-button:hover {
  background-color: #3fb7a8;
  box-shadow: 0px 6px 12px rgba(63, 183, 168, 0.4);
}
</style>
