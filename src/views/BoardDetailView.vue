<template>
  <div class="detail-container">
    <!-- 기존 게시글 내용 -->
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
    <div class="detail-content">
      <p>{{ post.content }}</p>
    </div>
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

    <!-- 댓글 입력란 -->
    <div class="comment-input">
      <textarea
        v-model="newComment"
        placeholder="댓글을 입력하세요..."
        rows="3"
      ></textarea>
      <button @click="createComment">댓글 작성</button>
    </div>

    <!-- 댓글 목록 -->
    <div class="comment-list">
      <h2>댓글 ({{ comments.totalElements }})</h2>
      <div
        v-for="comment in comments.content"
        :key="comment.id"
        class="comment"
      >
        <div class="comment-header">
          <span class="comment-writer">{{ comment.writerNickname }}</span>
          <span class="comment-time">
            {{ formatDate(comment.createdAt) }}
            <span v-if="comment.lastModifiedAt">(수정됨)</span>
          </span>
        </div>
        <div class="comment-body">
          <p>{{ comment.content }}</p>
        </div>
      </div>
    </div>

    <!-- 페이징 처리 -->
    <div class="pagination">
      <button
        :disabled="comments.first"
        @click="fetchComments(comments.number - 1)"
      >
        이전
      </button>
      <span>{{ comments.number + 1 }} / {{ comments.totalPages }}</span>
      <button
        :disabled="comments.last"
        @click="fetchComments(comments.number + 1)"
      >
        다음
      </button>
    </div>
  </div>
</template>


<script>
import authAxios from "@/utils/authAxios";
import axios from "axios";
import { useAuthStore } from "@/stores/auth"; // Pinia 스토어 사용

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
      comments: {
        content: [],
        totalElements: 0,
        number: 0,
        totalPages: 0,
        first: true,
        last: true,
      },
      newComment: "",
      isLiking: false,
    };
  },
  methods: {
    async fetchPost() {
      try {
        const authStore = useAuthStore();
        console.log(authStore.isMyContent(2));
        if (authStore.isAuthorized()) {
          const response = await authAxios.get(`/api/board/${this.postId}`);
          this.post = response.data;
        } else {
          const response = await axios.get(`/api/board/${this.postId}`);
          this.post = response.data;
        }

        console.log(this.post);
        this.post = response.data;
      } catch (error) {
        console.error("게시글을 불러오는 중 오류가 발생했습니다.", error);
      }
    },
    async fetchComments(page = 0) {
      try {
        const response = await axios.get("/api/comment", {
          params: {
            boardId: this.postId,
            page,
          },
        });
        this.comments = response.data;
      } catch (error) {
        console.error("댓글을 불러오는 중 오류가 발생했습니다.", error);
      }
    },
    async createComment() {
      if (!this.newComment.trim()) {
        alert("댓글 내용을 입력하세요.");
        return;
      }
      try {
        await authAxios.post("/api/comment", {
          boardId: this.postId,
          content: this.newComment,
        });
        this.newComment = "";
        this.fetchComments(); // 댓글 작성 후 목록 갱신
      } catch (error) {
        alert("댓글 작성 중 오류가 발생했습니다.");
        console.error("Error creating comment:", error);
      }
    },
    async likePost() {
      try {
        this.isLiking = true;
        const response = await authAxios.post(
          `/api/board/${this.post.id}/like`,
          {
            id: this.post.id,
          }
        );
        this.post.liked = !this.post.liked;
        this.post.likes += this.post.liked ? 1 : -1;
      } catch (error) {
        alert("로그인 후 이용해주세요");
        console.error("Error liking post:", error);
      } finally {
        this.isLiking = false;
      }
    },
    editPost() {
      this.$router.push(
        `/board/${this.$route.params.region}/edit/${this.postId}`
      );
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
  },
  created() {
    this.fetchPost();
    this.fetchComments(); // 댓글 목록 초기화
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
/* 댓글 입력란 */
.comment-input {
  margin-top: 2rem;
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.comment-input textarea {
  resize: none;
  width: 100%;
  border: 1px solid #ddd;
  border-radius: 5px;
  padding: 0.5rem;
}

.comment-input button {
  align-self: flex-end;
  padding: 0.5rem 1rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

.comment-input button:hover {
  background-color: #0056b3;
}

/* 댓글 목록 */
.comment-list {
  margin-top: 2rem;
}

.comment {
  border-bottom: 1px solid #eee;
  padding: 1rem 0;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 0.5rem;
}

.comment-writer {
  font-weight: bold;
}

.comment-time {
  font-size: 0.9rem;
  color: #666;
}

.comment-body {
  font-size: 1rem;
  line-height: 1.4;
}

/* 페이징 처리 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
  margin-top: 1rem;
}

.pagination button {
  padding: 0.5rem 1rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

.pagination button:disabled {
  background-color: #ddd;
  color: #aaa;
  cursor: not-allowed;
}
</style>
