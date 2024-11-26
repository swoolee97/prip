<template>
  <div class="mypage-container">
    <div class="mypage-header">
      <div class="profile">
        <img
          :src="profileImage ? profileImage : '@/assets/default-profile.png'"
          alt="Profile"
          @click="triggerFileUpload"
          class="profile-image"
        />
        <input
          type="file"
          ref="fileInput"
          @change="uploadProfileImage"
          style="display: none"
        />
        <h2>{{ username }}</h2>
        <button class="profile-edit" @click="goToProfile">프로필 관리</button>
      </div>
    </div>
    <div class="mypage-content">
      <nav class="tabs">
        <button
          class="tab"
          :class="{ active: activeTab === 'plans' }"
          @click="activeTab = 'plans'"
        >
          나의 일정
        </button>
        <button
          class="tab"
          :class="{ active: activeTab === 'cities' }"
          @click="activeTab = 'cities'"
        >
          나의 여행 도시 목록
        </button>
      </nav>
      <div class="tab-content">
        <div v-if="activeTab === 'plans'">
          <div
            class="plan"
            v-for="plan in plans"
            :key="plan.id"
            @click="goToPlan(plan.id)"
          >
            <img :src="plan.imageUrl" alt="Plan Image" />
            <div>
              <h3>{{ plan.title }}</h3>
              <p>{{ plan.description }}</p>
            </div>
          </div>
        </div>
        <div v-if="activeTab === 'cities'">
          <!-- 나의 여행 도시 목록 콘텐츠 -->
          <p>도시 리스트 준비 중...</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import authAxios from "@/utils/authAxios";
import { useAuthStore } from "@/stores/auth";
export default {
  data() {
    return {
      username: "",
      activeTab: "plans", // 기본 탭: 나의 일정
      profileImage: "",
      plans: [
        {
          id: 1,
          title: "도쿄 여행",
          dates: "2024-12-01 ~ 2024-12-04",
          image: "https://via.placeholder.com/200",
        },
        {
          id: 2,
          title: "서울 여행",
          dates: "2024-12-10 ~ 2024-12-12",
          image: "https://via.placeholder.com/200",
        },
      ],
    };
  },
  methods: {
    async fetchUserData() {
      const authStore = useAuthStore();
      const userData = await authStore.fetchMyInfo();
      this.userId = userData.userId;
      this.username = userData.username;
      this.profileImage = userData.profileImage;
    },
    async fetchPlanList() {
      try {
        const response = await authAxios.get(`/api/plan/user/${this.userId}`);
        console.log("일정 데이터 API 호출 성공: ", response.data);

        // imageUrl이 없는 경우 기본값 설정
        this.plans = response.data.map((plan) => ({
          ...plan,
          imageUrl: plan.imageUrl || "https://via.placeholder.com/200",
        }));
      } catch (error) {
        console.error("일정 데이터 API 오류 발생: ", error);
      }
    },
    goToPlan(planId) {
      this.$router.push({ name: "MyPlanView", params: { id: planId } });
    },
    goToProfile() {
      this.$router.push("/profile");
    },
    // 파일 업로드 트리거
    triggerFileUpload() {
      const fileInput = this.$refs.fileInput; // ref로 DOM 요소 참조
      if (fileInput) {
        fileInput.click(); // 파일 선택 창 열기
      } else {
        console.error("fileInput 참조를 찾을 수 없습니다.");
      }
    },

    // 파일 업로드 처리
    uploadProfileImage(event) {
      const file = event.target.files[0];
      if (file) {
        const reader = new FileReader();
        reader.onload = (e) => {
          this.profileImage = e.target.result; // 로컬 미리보기 설정
          this.uploadToS3(file); // 서버로 이미지 업로드
        };
        reader.readAsDataURL(file);
      }
    },
    // S3에 이미지 업로드
    async uploadToS3(file) {
      try {
        const formData = new FormData();
        formData.append("image", file);
        console.log("formData:", formData);

        const response = await authAxios.post(
          "/api/users/profile-image",
          formData,
          {
            headers: {
              "Content-Type": "multipart/form-data",
            },
          }
        );

        console.log("S3 업로드 성공:", response.data);
        this.profileImage = response.data.imageUrl; // S3에서 반환된 이미지 URL 설정
      } catch (error) {
        console.error("S3 업로드 실패:", error);
      }
    },
  },
  async mounted() {
    await this.fetchUserData();
    await this.fetchPlanList();
  },
};
</script>

<style scoped>
.mypage-container {
  margin-top: 64px; /* 헤더의 높이 */
  padding: 20px;
}

.mypage-header {
  background-color: #4ecdc4;
  color: white;
  padding: 20px;
  text-align: center;
}

.profile {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.profile img {
  width: 150px;
  height: 150px;
  border-radius: 50%;
  margin-bottom: 10px;
}

.profile h2 {
  font-size: 1.5rem;
  margin: 0;
}

.profile-edit {
  margin-top: 10px;
  padding: 10px 20px;
  border: none;
  border-radius: 20px;
  background-color: white;
  color: #4ecdc4;
  cursor: pointer;
}

.profile-edit:hover {
  background-color: #f0f0f0;
}

.mypage-content {
  margin-top: 20px;
}

.tabs {
  display: flex;
  justify-content: center;
  border-bottom: 1px solid #ddd;
  margin-bottom: 20px;
}

.tab {
  padding: 10px 20px;
  cursor: pointer;
  background: none;
  border: none;
  border-bottom: 2px solid transparent;
  font-size: 1rem;
}

.tab.active {
  border-bottom-color: #4ecdc4;
  font-weight: bold;
}

.tab-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.plan {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 10px;
  background-color: #f9f9f9;
}

.plan img {
  width: 100px;
  height: 100px;
  border-radius: 10px;
  object-fit: cover;
}

.plan h3 {
  margin: 0;
  font-size: 1.2rem;
}

.plan p {
  margin: 5px 0 0;
  color: #888;
}

.profile-image {
  width: 150px;
  height: 150px;
  border-radius: 50%;
  margin-bottom: 10px;
  cursor: pointer; /* 커서 변경 */
  position: relative;
  transition: 0.3s; /* 부드러운 효과 */
}

.profile-image:hover {
  opacity: 0.8; /* 호버 시 이미지 투명도 변경 */
}

.image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 150px;
  height: 150px;
  display: flex;
  justify-content: center;
  align-items: center;
  color: white;
  font-size: 1rem;
  background: rgba(0, 0, 0, 0.5); /* 반투명 검은 배경 */
  border-radius: 50%;
  opacity: 0;
  transition: 0.3s;
}

.profile-image-wrapper {
  position: relative;
  display: inline-block;
}

.profile-image-wrapper:hover .image-overlay {
  opacity: 1; /* 호버 시 텍스트 나타남 */
}
</style>
