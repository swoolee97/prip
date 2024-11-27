<template>
  <div class="mypage-container">
    <!-- 사이드바 -->
    <aside class="sidebar">
      <!-- 프로필 이미지 및 닉네임 -->
      <div class="profile">
        <div class="profile-image-wrapper">
          <!-- 프로필 이미지 -->
          <img
            :src="profileImage ? profileImage : defaultImage"
            alt="Profile"
            class="profile-image"
            @click="triggerFileUpload"
          />
          <!-- 프로필 변경 오버레이 -->
          <div class="image-overlay" @click="triggerFileUpload">
            프로필 변경
          </div>
        </div>
        <input
          type="file"
          ref="fileInput"
          @change="uploadProfileImage"
          style="display: none"
        />
        <h2>{{ username }}</h2>
      </div>

      <!-- 네비게이션 바 -->
      <nav class="nav">
        <ul>
          <li
            v-for="tab in tabs"
            :key="tab.id"
            :class="{ active: activeTab === tab.id }"
            @click="selectTab(tab.id)"
          >
            <i :class="tab.icon"></i> {{ tab.label }}
          </li>
        </ul>
      </nav>
    </aside>

    <!-- 메인 콘텐츠 -->
    <main class="content">
      <component :is="currentComponent" />
    </main>
  </div>
</template>

<script>
import { useAuthStore } from "@/stores/auth";
import auth from "@/utils/authAxios";
import MyProfile from "@/components/MyProfile.vue";
import MySchedule from "@/components/MyPlan.vue";
import MyLikedSchedules from "@/components/MyLikedPlan.vue";
import defaultImage from "@/assets/default-profile.png";

export default {
  name: "MyPageView",
  components: {
    MyProfile,
    MySchedule,
    MyLikedSchedules,
  },
  data() {
    return {
      username: "",
      profileImage: "",
      activeTab: "profile", // 기본 탭
      tabs: [
        { id: "profile", label: "프로필 관리", icon: "fas fa-user" },
        { id: "schedule", label: "나의 일정", icon: "fas fa-calendar" },
        { id: "liked", label: "좋아요한 일정", icon: "fas fa-heart" },
      ],
    };
  },
  computed: {
    currentComponent() {
      // 현재 탭에 따라 렌더링할 컴포넌트를 동적으로 설정
      return {
        profile: "MyProfile",
        schedule: "MySchedule",
        liked: "MyLikedSchedules",
      }[this.activeTab];
    },
  },
  methods: {
    async fetchUserData() {
      const authStore = useAuthStore();
      const userData = await authStore.fetchMyInfo();
      this.username = userData.nickname;
      this.profileImage =
        userData.profileImage == null ? defaultImage : userData.profileImage;
    },
    selectTab(tabId) {
      this.activeTab = tabId;
    },
    // 파일 업로드 트리거
    triggerFileUpload() {
      console.log("파일 업로드 트리거");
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

        const response = await auth.post("/api/users/profile-image", formData, {
          headers: {
            "Content-Type": "multipart/form-data",
          },
        });

        console.log("S3 업로드 성공:", response.data);
        this.profileImage = response.data.imageUrl; // S3에서 반환된 이미지 URL 설정
        // 페이지 강제 새로고침
        setTimeout(() => {
          window.location.reload(); // 새로고침으로 최신 상태 반영
        }, 100);
      } catch (error) {
        console.error("S3 업로드 실패:", error);
      }
    },
  },
  async mounted() {
    await this.fetchUserData();
  },
};
</script>

<style scoped>
.mypage-container {
  display: flex;
  margin-top: 64px; /* 헤더 높이 */
}

/* 사이드바 스타일 */
.sidebar {
  width: 250px;
  background-color: #f8f9fa;
  border-right: 1px solid #ddd;
  padding: 20px;
}

.profile {
  text-align: center;
  margin-bottom: 30px;
}

.profile-image-wrapper {
  position: relative;
  display: inline-block;
  cursor: pointer;
}

.profile-image {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  margin-bottom: 10px;
  object-fit: cover;
}

.image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 120px;
  height: 120px;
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

.profile-image-wrapper:hover .image-overlay {
  opacity: 1; /* 호버 시 텍스트 나타남 */
}

.profile h2 {
  font-size: 1.5rem;
  margin: 0;
}

.nav ul {
  list-style: none;
  padding: 0;
}

.nav ul li {
  display: flex;
  align-items: center;
  padding: 10px 15px;
  margin-bottom: 10px;
  border-radius: 8px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.nav ul li.active {
  background-color: #4ecdc4;
  color: white;
}

.nav ul li:hover {
  background-color: #eaeaea;
}

.nav ul li i {
  margin-right: 10px;
  font-size: 1.2rem;
}

/* 메인 콘텐츠 */
.content {
  flex: 1;
  padding: 20px;
  background-color: #ffffff;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}
</style>
