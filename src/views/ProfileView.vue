<template>
  <div class="profile-container">
    <div class="profile-header">
      <h2>프로필 관리</h2>
    </div>
    <form class="profile-form" @submit.prevent="saveProfile">
      <div class="form-group">
        <label for="nickname">닉네임</label>
        <input
          id="nickname"
          v-model="nickname"
          type="text"
          placeholder="닉네임 입력"
        />
      </div>
      <div class="form-group">
        <label for="email">이메일</label>
        <input
          id="email"
          v-model="email"
          type="email"
          placeholder="이메일 입력"
          disabled
        />
      </div>
      <div class="form-group">
        <label for="profile-image">프로필 이미지</label>
        <input id="profile-image" type="file" @change="onFileChange" />
      </div>
      <div class="buttons">
        <button type="button" @click="goBack">돌아가기</button>
        <button type="submit">저장</button>
      </div>
    </form>
  </div>
</template>

<script>
import { useAuthStore } from "@/stores/auth"; // Pinia store for authentication

export default {
  data() {
    return {
      nickname: "",
      email: "",
      profileImage: null,
    };
  },
  methods: {
    async fetchUserProfile() {
      try {
        // Pinia store에서 fetchMyPageData 호출
        const authStore = useAuthStore();
        const userData = await authStore.fetchMyInfo();
        console.log("유저 데이터:", userData);
        // 유저 데이터 설정
        this.nickname = userData.nickname;
        this.email = userData.email;
        this.profileImage = userData.profileImage; // 프로필 이미지 URL
      } catch (error) {
        console.error("프로필 데이터를 가져오는 중 오류 발생:", error);
      }
    },
    onFileChange(event) {
      const file = event.target.files[0];
      if (file) {
        this.profileImage = file;
      }
    },
    saveProfile() {
      // 프로필 업데이트 로직 추가 (예: API 호출)
      alert("프로필이 저장되었습니다!");
    },
    goBack() {
      this.$router.push("/mypage"); // 마이페이지로 돌아가기
    },
  },
  async mounted() {
    // 마운트 시 유저 데이터 가져오기
    await this.fetchUserProfile();
  },
};
</script>

<style scoped>
/* 기존 스타일 유지 */
.profile-container {
  max-width: 600px;
  margin: 2rem auto;
  padding: 1rem;
  background-color: #ffffff;
  border: 1px solid #e5e5e5;
  border-radius: 8px;
}
.profile-header {
  text-align: center;
  margin-bottom: 1.5rem;
}
.profile-form .form-group {
  margin-bottom: 1rem;
}
.profile-form label {
  display: block;
  font-weight: bold;
  margin-bottom: 0.5rem;
}
.profile-form input {
  width: 100%;
  padding: 0.5rem;
  border: 1px solid #e5e5e5;
  border-radius: 4px;
}
.buttons {
  display: flex;
  justify-content: space-between;
  margin-top: 1rem;
}
.buttons button {
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.buttons button[type="button"] {
  background-color: #e5e5e5;
  color: #333;
}
.buttons button[type="submit"] {
  background-color: #4ecdc4;
  color: #fff;
}
</style>
