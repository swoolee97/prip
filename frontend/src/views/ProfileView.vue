<template>
  <div class="profile-container">
    <div class="profile-header">
      <h2>프로필 관리</h2>
    </div>
    <div class="profile-form">
      <!-- 닉네임 변경 -->
      <div class="form-group">
        <label for="nickname">닉네임</label>
        <input
          id="nickname"
          v-model="nickname"
          type="text"
          placeholder="닉네임 입력"
        />
        <button type="button" @click="updateNickname">닉네임 저장</button>
      </div>

      <!-- 이메일 (수정 불가) -->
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

      <!-- 비밀번호 재설정 -->
      <div class="form-group">
        <label for="reset-password">비밀번호 재설정</label>
        <div>
          <button type="button" @click="requestResetCode">
            인증 코드 요청
          </button>
          <input
            v-if="isCodeSent"
            v-model="authCode"
            type="text"
            placeholder="인증 코드 입력"
          />
          <input
            v-if="isCodeSent"
            v-model="newPassword"
            type="password"
            placeholder="새 비밀번호 입력"
          />
          <input
            v-if="isCodeSent"
            v-model="confirmPassword"
            type="password"
            placeholder="비밀번호 확인"
          />
          <button v-if="isCodeSent" type="button" @click="resetPassword">
            비밀번호 재설정
          </button>
        </div>
      </div>

      <!-- 회원탈퇴 -->
      <div class="form-group">
        <label for="delete-account">회원탈퇴</label>
        <button type="button" @click="deleteAccount" class="delete-button">
          회원탈퇴
        </button>
      </div>
      <div class="form-group">
        <label for="go-back">돌아가기</label>
        <button type="button" @click="goBack">돌아가기</button>
      </div>
    </div>
  </div>
</template>

<script>
import { useAuthStore } from "@/stores/auth"; // Pinia store for authentication
import axios from "axios";
import authAxios from "@/utils/authAxios"; // Axios instance with authentication header

export default {
  data() {
    return {
      nickname: "",
      email: "",
      isCodeSent: false, // 인증 코드 전송 여부
      authCode: "", // 입력받은 인증 코드
      newPassword: "", // 새 비밀번호
      confirmPassword: "", // 새 비밀번호 확인
    };
  },
  methods: {
    async fetchUserProfile() {
      try {
        const authStore = useAuthStore();
        const userData = await authStore.fetchMyInfo();
        this.nickname = userData.nickname;
        this.email = userData.email;
      } catch (error) {
        console.error("프로필 데이터를 가져오는 중 오류 발생:", error);
      }
    },
    // 닉네임 업데이트
    async updateNickname() {
      if (!this.nickname.trim()) {
        alert("닉네임을 입력해주세요.");
        return;
      }

      try {
        const response = await authAxios.patch("/api/users/nickname", {
          nickname: this.nickname,
        });
        console.log(response);
        alert("닉네임이 성공적으로 저장되었습니다.");
      } catch (error) {
        console.error("닉네임 저장 실패:", error);
        alert("닉네임 저장 중 오류가 발생했습니다.");
      }
    },
    async requestResetCode() {
      try {
        const response = await axios.post("/api/mail/send-reset-code", {
          email: this.email,
        });
        alert(response.data.message); // 인증번호 전송 성공 메시지
        this.isCodeSent = true; // 인증 코드 전송 상태 변경
      } catch (error) {
        console.error("인증 코드 요청 실패:", error);
        alert("인증 코드 요청 중 오류가 발생했습니다.");
      }
    },
    async resetPassword() {
      if (this.newPassword !== this.confirmPassword) {
        alert("새 비밀번호와 확인 비밀번호가 일치하지 않습니다.");
        return;
      }
      try {
        const response = await authAxios.post("/api/users/password", {
          email: this.email,
          code: this.authCode,
          newPassword: this.newPassword,
        });
        alert(response.data.message); // 비밀번호 변경 성공 메시지
        this.isCodeSent = false; // 상태 초기화
        this.authCode = "";
        this.newPassword = "";
        this.confirmPassword = "";
      } catch (error) {
        console.error("비밀번호 재설정 실패:", error);
        alert("비밀번호 재설정 중 오류가 발생했습니다.");
      }
    },
    async deleteAccount() {
      if (confirm("정말로 회원탈퇴 하시겠습니까?")) {
        try {
          await authAxios.delete("/api/users/delete"); // 회원탈퇴 API 호출
          alert("계정이 성공적으로 삭제되었습니다.");
          useAuthStore().logout(); // 로그아웃
          this.$router.push("/"); // 홈으로 리다이렉트
        } catch (error) {
          console.error("회원탈퇴 실패:", error);
          alert("회원탈퇴 중 오류가 발생했습니다.");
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
.form-group div {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 10px;
}
</style>
