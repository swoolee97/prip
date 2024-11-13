<!-- components/Header.vue -->
<template>
  <nav class="navbar">
    <router-link to="/" class="navbar-item">홈</router-link>
    <router-link to="/plan " class="navbar-item">여행 일정 만들기</router-link>
    <router-link to="/board" class="navbar-item">지역별 게시판</router-link>
    <router-link to="/auth" class="navbar-item">로그인</router-link>
  </nav>
</template>

<script>
export default {
  name: "Header",
};
</script>

<style scoped>
.navbar {
  display: flex;
  justify-content: space-around;
  align-items: center;
  background-color: #333;
  padding: 1rem;
  position: fixed; /* 화면 상단 고정 */
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000; /* 다른 요소 위에 표시되도록 z-index 설정 */
}
.navbar-item {
  color: white;
  text-decoration: none;
  font-size: 1.2rem;
}
.navbar-item:hover {
  color: #ffcc00;
}
</style>
