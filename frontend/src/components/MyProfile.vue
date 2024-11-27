<template>
  <div class="profile-container">
    <!-- 헤더 -->
    <div class="profile-header">
      <h2>프로필 관리</h2>
    </div>

    <!-- 폼 -->
    <div class="profile-form">
      <!-- 닉네임 변경 -->
      <div class="form-group">
        <label for="nickname">닉네임</label>
        <div class="inline-input">
          <input
            id="nickname"
            v-model="nickname"
            type="text"
            placeholder="닉네임 입력"
          />
          <button @click="updateNickname">저장</button>
        </div>
      </div>

      <!-- 이메일 -->
      <div class="form-group">
        <label for="email">이메일</label>
        <input
          id="email"
          v-model="email"
          type="email"
          disabled
          placeholder="이메일 입력"
        />
      </div>

      <!-- 비밀번호 재설정 -->
      <div class="form-group">
        <label for="password-reset">비밀번호 재설정</label>
        <div>
          <button
            class="request-code-button"
            @click="requestResetCode"
            v-if="!isCodeSent"
          >
            인증 코드 요청
          </button>
          <div v-else>
            <input
              v-model="authCode"
              type="text"
              placeholder="인증 코드 입력"
            />
            <input
              v-model="newPassword"
              type="password"
              placeholder="새 비밀번호 입력"
            />
            <input
              v-model="confirmPassword"
              type="password"
              placeholder="비밀번호 확인"
            />
            <button @click="resetPassword">비밀번호 재설정</button>
          </div>
        </div>
      </div>

      <!-- 회원 탈퇴 -->
      <div class="form-group delete-section">
        <label>회원탈퇴</label>
        <button @click="deleteAccount" class="delete-button">회원탈퇴</button>
      </div>

      <!-- 돌아가기 버튼 -->
      <div class="form-group">
        <button @click="goBack" class="back-button">돌아가기</button>
      </div>
    </div>
  </div>
</template>

<script>
import { useAuthStore } from "@/stores/auth";
import authAxios from "@/utils/authAxios";

export default {
  data() {
    return {
      nickname: "",
      email: "",
      isCodeSent: false,
      authCode: "",
      newPassword: "",
      confirmPassword: "",
    };
  },
  methods: {
    async fetchUserProfile() {
      const authStore = useAuthStore();
      const userData = await authStore.fetchMyInfo();
      this.nickname = userData.nickname;
      this.email = userData.email;
    },
    async updateNickname() {
      if (!this.nickname.trim()) {
        alert("닉네임을 입력해주세요.");
        return;
      }
      try {
        await authAxios.patch("/api/users/nickname", {
          nickname: this.nickname,
        });
        alert("닉네임이 성공적으로 변경되었습니다.");
        // 페이지 강제 새로고침
        setTimeout(() => {
          window.location.reload(); // 새로고침으로 최신 상태 반영
        }, 10);
      } catch (error) {
        console.error("닉네임 변경 실패:", error);
        alert("닉네임 변경 중 문제가 발생했습니다.");
      }
    },
    async requestResetCode() {
      try {
        const response = await authAxios.post("/api/mail/send-reset-code", {
          email: this.email,
        });
        alert(response.data.message);
        this.isCodeSent = true;
      } catch (error) {
        console.error("코드 요청 실패:", error);
        alert("코드 요청 중 문제가 발생했습니다.");
      }
    },
    async resetPassword() {
      if (this.newPassword !== this.confirmPassword) {
        alert("비밀번호가 일치하지 않습니다.");
        return;
      }
      try {
        await authAxios.post("/api/users/password", {
          email: this.email,
          code: this.authCode,
          newPassword: this.newPassword,
        });
        alert("비밀번호가 성공적으로 재설정되었습니다.");
        this.isCodeSent = false;
        this.authCode = "";
        this.newPassword = "";
        this.confirmPassword = "";
      } catch (error) {
        console.error("비밀번호 재설정 실패:", error);
        alert("비밀번호 재설정 중 문제가 발생했습니다.");
      }
    },
    async deleteAccount() {
      if (confirm("정말로 회원 탈퇴를 진행하시겠습니까?")) {
        try {
          await authAxios.delete("/api/users/delete");
          alert("회원 탈퇴가 완료되었습니다.");
          const authStore = useAuthStore();
          authStore.logout();
          this.$router.push("/");
        } catch (error) {
          console.error("회원 탈퇴 실패:", error);
          alert("회원 탈퇴 중 문제가 발생했습니다.");
        }
      }
    },
    goBack() {
      this.$router.push("/mypage");
    },
  },
  async mounted() {
    await this.fetchUserProfile();
  },
};
</script>

<style scoped>
.profile-container {
  max-width: 700px;
  margin: 2rem auto;
  padding: 2rem;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.profile-header {
  text-align: center;
  margin-bottom: 2rem;
}

.profile-form .form-group {
  margin-bottom: 1.5rem;
}

.form-group label {
  display: block;
  font-weight: bold;
  margin-bottom: 0.5rem;
}

.inline-input {
  display: flex;
  gap: 10px;
}

input[type="text"],
input[type="email"],
input[type="password"] {
  flex: 1;
  padding: 0.7rem;
  border: 1px solid #ddd;
  border-radius: 5px;
}

button {
  padding: 0.7rem 1.5rem;
  border: none;
  border-radius: 5px;
  background-color: #4ecdc4;
  color: white;
  cursor: pointer;
  transition: background 0.3s;
}

button:hover {
  background-color: #3ab7a8;
}

.delete-button {
  background-color: #e74c3c;
}

.delete-button:hover {
  background-color: #c0392b;
}

.back-button {
  background-color: #ddd;
}

.back-button:hover {
  background-color: #bbb;
}
</style>
