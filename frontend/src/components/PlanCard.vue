<template>
  <div class="plan-card" @click="handleClick">
    <!-- 하트 아이콘 -->
    <div class="like-icon" @click.stop="toggleLike">
      <i :class="isLiked ? 'fas fa-heart liked' : 'far fa-heart'"></i>
    </div>
    <img :src="computedImageUrl" alt="플랜 이미지" />
    <div class="info">
      <h3>{{ title }}</h3>
      <p>{{ description }}</p>
    </div>
  </div>
</template>

<script>
import defaultImage from "@/assets/plan-default-image.png"; // 기본 이미지 경로를 import
import authAxios from "@/utils/authAxios";

export default {
  name: "PlanCard",
  props: {
    id: {
      type: [String, Number],
      required: true,
    },
    title: String,
    description: String,
    imageUrl: String,
    liked: {
      type: Boolean,
      default: false, // 기본값은 '좋아요 안 누름'
    },
  },
  computed: {
    computedImageUrl() {
      // imageUrl이 null이거나 비어 있으면 기본 이미지 사용
      return this.imageUrl || defaultImage;
    },
  },
  methods: {
    handleClick() {
      this.$emit("plan-click", this.id);
    },
    async toggleLike() {
      try {
        // 1. 서버 요청 전 즉시 로컬 상태 업데이트
        this.isLiked = !this.isLiked;

        // 2. 서버로 좋아요 요청 보내기
        await authAxios.post("/api/plan/like", {
          id: this.id, // PlanLikeRequest와 매핑
        });
      } catch (error) {
        console.error("좋아요 요청 중 오류 발생:", error);

        // 3. 요청 실패 시 상태 복구
        this.isLiked = !this.isLiked;
      }
    },
  },
  data() {
    return {
      isLiked: this.liked, // props로 전달된 liked 값 초기화
    };
  },
};
</script>


<style scoped>
.plan-card {
  position: relative; /* 하트 아이콘 위치 고정을 위한 상대 위치 설정 */
  cursor: pointer;
  border: 1px solid #ddd;
  border-radius: 10px;
  overflow: hidden;
  text-align: left;
  transition: transform 0.2s ease;
}

.plan-card:hover {
  transform: scale(1.05);
}

.plan-card img {
  width: 100%;
  height: 150px;
  object-fit: cover;
}

.info {
  padding: 1rem;
}

/* 하트 아이콘 스타일 */
.like-icon {
  position: absolute;
  top: 10px;
  right: 10px;
  font-size: 1.5rem;
  color: #ccc;
  cursor: pointer;
}

.like-icon .liked {
  color: red; /* 좋아요 클릭된 상태 */
}

.like-icon:hover {
  color: #ff6666; /* 마우스 오버 시 색 변경 */
}
</style>
