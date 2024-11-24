<template>
  <div class="detail-container">
    <!-- 제목 섹션 -->
    <div class="detail-header">
      <h1 class="detail-title">{{ post.title }}</h1>
      <div class="detail-meta">
        <span>작성자: {{ post.writerNickname }}</span>
        <span>·</span>
        <span>작성일: {{ formatDate(post.createdAt) }}</span>
        <span v-if="post.lastModifiedAt">
          (수정됨: {{ formatDate(post.lastModifiedAt) }})
        </span>
      </div>
    </div>

    <!-- 콘텐츠 섹션 -->
    <div class="detail-content">
      <p>{{ post.content }}</p>
    </div>

    <!-- 버튼 섹션 -->
    <div class="detail-actions">
      <button
        @click="likePost"
        :class="{ liked: post.liked }"
        :disabled="isLiking"
      >
        👍 좋아요 {{ post.likes }}
      </button>
      <button v-if="post.isWriter" @click="editPost">✏️ 수정</button>
      <button v-if="post.isWriter" @click="deletePost">🗑️ 삭제</button>
    </div>
  </div>
</template>


<script>
import authAxios from "@/utils/authAxios";
import axios from "axios";

export default {
  name: "BoardDetail",
  data() {
    return {
      postId: this.$route.params.postId,
      post: {
        id: null,
        title: "",
        content: "",
        writerNickname: "",
        liked: false,
        likes: 0,
        createdAt: "",
        lastModifiedAt: null,
        isWriter: false,
      },
      isLiking: false,
    };
  },
  methods: {
    async fetchPost() {
      try {
        const response = await axios.get(`/api/board/${this.postId}`);
        this.post = response.data;
      } catch (error) {
        console.error("게시글을 불러오는 중 오류가 발생했습니다.", error);
      }
    },
    async likePost() {
      try {
        this.isLiking = true;
        // 요청 경로에 ID 포함 및 요청 본문 전달
        const response = await authAxios.post(
          `/api/board/${this.post.id}/like`,
          {
            id: this.post.id,
          }
        );

        // 상태 업데이트
        this.post.liked = !this.post.liked; // 토글 상태 변경
        this.post.likes += this.post.liked ? 1 : -1; // 좋아요 숫자 업데이트
      } catch (error) {
        alert("로그인 후 이용해주세요");
        console.error("Error liking post:", error);
      } finally {
        this.isLiking = false;
      }
    },

    editPost() {
      this.$router.push(`/board/${this.post.region}/edit/${this.post.id}`);
    },
    async deletePost() {
      if (confirm("정말로 삭제하시겠습니까?")) {
        try {
          await axios.delete(`/api/board/${this.postId}`);
          alert("게시글이 삭제되었습니다.");
          this.$router.push(`/board/${this.post.region}`);
        } catch (error) {
          console.error("게시글 삭제 중 오류가 발생했습니다.", error);
        }
      }
    },
    formatDate(dateString) {
      const date = new Date(dateString);
      return date.toLocaleDateString("ko-KR", {
        year: "numeric",
        month: "2-digit",
        day: "2-digit",
        hour: "2-digit",
        minute: "2-digit",
      });
    },
    editPost() {
      this.$router.push(
        `/board/${this.$route.params.region}/edit/${this.postId}`
      );
    },
  },
  created() {
    this.fetchPost();
  },
};
</script>

<style scoped>
/* 전체 컨테이너 */
.detail-container {
  padding: 2rem;
  max-width: 800px;
  margin: 0 auto;
  background-color: #ffffff;
  border: 1px solid #e6e6e6;
  border-radius: 10px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

/* 제목 섹션 */
.detail-header {
  text-align: center;
}

.detail-title {
  font-size: 1.8rem;
  font-weight: bold;
  color: #333;
  margin-bottom: 0.5rem;
}

.detail-meta {
  font-size: 0.9rem;
  color: #666;
  display: flex;
  justify-content: center;
  gap: 0.5rem;
}

/* 콘텐츠 섹션 */
.detail-content {
  font-size: 1.1rem;
  line-height: 1.6;
  color: #444;
  padding: 1rem;
  background-color: #f9f9f9;
  border: 1px solid #ddd;
  border-radius: 8px;
  min-height: 150px; /* 최소 높이 설정 */
  white-space: pre-wrap;
}

/* 버튼 섹션 */
.detail-actions {
  display: flex;
  justify-content: center;
  gap: 1rem;
}

.detail-actions button {
  padding: 0.5rem 1.5rem;
  font-size: 1rem;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.detail-actions button:hover {
  opacity: 0.9;
}

.detail-actions button:disabled {
  background-color: #ddd;
  color: #aaa;
  cursor: not-allowed;
}

.detail-actions button.liked {
  background-color: #007bff;
  color: #fff;
}

.detail-actions button:not(.liked) {
  background-color: #f4f4f4;
  color: #333;
}
</style>
