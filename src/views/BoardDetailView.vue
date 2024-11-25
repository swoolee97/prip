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

    <div class="comment-list">
      <h2>댓글 ({{ comments.totalElements }})</h2>
      <div
        v-for="(comment, index) in comments.content"
        :key="comment.id"
        class="comment"
      >
        <!-- 닉네임과 내용 -->
        <div class="comment-main">
          <div class="comment-header">
            <span class="comment-writer">{{ comment.writerNickname }}</span>
          </div>
          <div class="comment-body">
            <div v-if="comment.id === editingCommentId">
              <!-- 수정 중일 때 input -->
              <input
                v-model="editedCommentContent"
                class="comment-edit-input"
                type="text"
              />
              <button
                @click="saveEditedComment(comment.id)"
                class="save-button"
              >
                완료
              </button>
              <!-- <button @click="cancelEdit" class="cancel-button">취소</button> -->
            </div>
            <p v-else>{{ comment.content }}</p>
          </div>
        </div>

        <!-- 날짜와 수정/삭제 버튼 -->
        <div class="comment-footer">
          <div class="comment-time">
            {{ formatDate(comment.createdAt) }}
            <span v-if="comment.lastModifiedAt">(수정됨)</span>
          </div>

          <div v-if="isMyContent(comment.writerId)" class="comment-actions">
            <button
              v-if="comment.id !== editingCommentId"
              @click="editComment(comment)"
            >
              수정
            </button>
            <button v-if="comment.id === editingCommentId" @click="cancelEdit">
              취소
            </button>
            <button @click="deleteComment(comment.id)">삭제</button>
          </div>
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
      postId: this.$route.params.postId, // 현재 게시글 ID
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
      newComment: "", // 새 댓글 내용
      isLiking: false, // 좋아요 처리 상태
      editingCommentId: null, // 수정 중인 댓글 ID
      editedCommentContent: "", // 수정 중인 댓글 내용
      currentUser: null, // 현재 로그인한 사용자 정보
    };
  },
  methods: {
    // 게시글 데이터 가져오기
    async fetchPost() {
      try {
        const authStore = useAuthStore();
        const response = authStore.isAuthorized()
          ? await authAxios.get(`/api/board/${this.postId}`)
          : await axios.get(`/api/board/${this.postId}`);
        this.post = response.data;
      } catch (error) {
        console.error("게시글을 불러오는 중 오류가 발생했습니다.", error);
      }
    },
    // 댓글 목록 가져오기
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
    // 새 댓글 작성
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
        this.fetchComments(); // 댓글 목록 갱신
      } catch (error) {
        alert("댓글 작성 중 오류가 발생했습니다.");
        console.error("Error creating comment:", error);
      }
    },
    // 댓글 수정 시작
    editComment(comment) {
      this.editingCommentId = comment.id; // 수정할 댓글 ID 설정
      this.editedCommentContent = comment.content; // 수정 중인 댓글 내용 설정
    },
    // 댓글 수정 저장
    async saveEditedComment(commentId) {
      if (!this.editedCommentContent.trim()) {
        alert("내용을 입력하세요.");
        return;
      }
      try {
        await authAxios.put(`/api/comment/${commentId}`, {
          content: this.editedCommentContent,
        });
        // 로컬 상태 업데이트
        const comment = this.comments.content.find(
          (comment) => comment.id === commentId
        );
        if (comment) comment.content = this.editedCommentContent;
        this.editingCommentId = null; // 수정 상태 해제
        this.editedCommentContent = ""; // 수정 내용 초기화
        alert("댓글이 수정되었습니다.");
      } catch (error) {
        console.error("댓글 수정 중 오류가 발생했습니다.", error);
      }
    },
    // 댓글 수정 취소
    cancelEdit() {
      this.editingCommentId = null; // 수정 상태 해제
      this.editedCommentContent = ""; // 수정 내용 초기화
    },
    // 댓글 삭제
    async deleteComment(commentId) {
      if (!confirm("댓글을 삭제하시겠습니까?")) return;

      try {
        await authAxios.delete(`/api/comment/${commentId}`);
        this.fetchComments(); // 삭제 후 목록 갱신
        alert("댓글이 삭제되었습니다.");
      } catch (error) {
        console.error("댓글 삭제 중 오류가 발생했습니다.", error);
      }
    },
    // 좋아요 토글
    async likePost() {
      try {
        this.isLiking = true;
        await authAxios.post(`/api/board/${this.post.id}/like`, {
          id: this.post.id,
        });
        this.post.liked = !this.post.liked;
        this.post.likes += this.post.liked ? 1 : -1; // 좋아요 숫자 갱신
      } catch (error) {
        alert("로그인 후 이용해주세요");
        console.error("Error liking post:", error);
      } finally {
        this.isLiking = false;
      }
    },
    // 게시글 수정
    editPost() {
      this.$router.push(
        `/board/${this.$route.params.region}/edit/${this.postId}`
      );
    },
    // 게시글 삭제
    async deletePost() {
      if (confirm("정말로 삭제하시겠습니까?")) {
        try {
          await axios.delete(`/api/board/${this.postId}`);
          alert("게시글이 삭제되었습니다.");

          // 게시글 region이 없을 경우 기본 경로 설정
          const region = this.$route.params.region || "defaultRegion"; // 적절한 기본값 지정
          this.$router.push(`/board/${region}`);
        } catch (error) {
          console.error("게시글 삭제 중 오류가 발생했습니다.", error);
          alert("게시글 삭제에 실패했습니다.");
        }
      }
    },
    // 현재 로그인한 사용자 정보 가져오기
    async fetchCurrentUser() {
      const authStore = useAuthStore();
      if (authStore.isAuthorized()) {
        this.currentUser = authStore.user;
      }
    },
    // 날짜 형식 포맷팅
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
    // 현재 사용자가 댓글의 작성자인지 확인
    isMyContent(writerId) {
      const storedId = localStorage.getItem("id");
      return storedId == writerId;
    },
    isAuthorized(commentWriterId) {
      const authStore = useAuthStore();
      return authStore.isMyContent(commentWriterId);
    },
  },
  created() {
    this.fetchPost(); // 게시글 데이터 초기화
    this.fetchCurrentUser(); // 현재 사용자 정보 가져오기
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
  display: flex; /* Flexbox로 정렬 */
  justify-content: space-between; /* 양쪽 정렬 */
  align-items: flex-start; /* 위쪽 정렬 */
  border-bottom: 1px solid #eee;
  padding: 1rem 0;
}

.comment-main {
  flex: 1; /* 왼쪽 영역 차지 */
}

.comment-header {
  margin-bottom: 0.5rem;
}

.comment-writer {
  font-weight: bold;
}

.comment-body {
  font-size: 1rem;
  line-height: 1.4;
  white-space: pre-wrap;
}

.comment-footer {
  display: flex;
  flex-direction: column; /* 수직 정렬 */
  align-items: flex-end; /* 오른쪽 정렬 */
}

/* 댓글 시간 및 수정됨 스타일 */
.comment-time {
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 0.5rem; /* 버튼과 간격 */
}

.comment-time span {
  font-style: italic; /* 수정됨을 기울임체로 표시 */
  color: #999; /* 더 연한 회색 */
  margin-left: 0.3rem; /* 수정됨과 시간 사이 간격 */
}

.comment-actions {
  display: flex !important;
  gap: 0.5rem;
}

.comment-actions button {
  padding: 0.3rem 0.8rem;
  font-size: 0.9rem;
  border: 1px solid #ddd;
  border-radius: 5px;
  background-color: #f9f9f9;
  color: #333;
  cursor: pointer;
  transition: background-color 0.2s ease;
}

.comment-actions button:hover {
  background-color: #e0e0e0;
}

.pagination {
  display: flex;
  justify-content: center; /* 수평 가운데 정렬 */
  align-items: center; /* 수직 정렬 */
  gap: 1rem; /* 버튼 간격 */
  margin-top: 1rem;
}

.pagination button {
  padding: 0.5rem 1rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.pagination button:disabled {
  background-color: #ddd;
  color: #aaa;
  cursor: not-allowed;
}

.pagination span {
  font-size: 1rem;
  color: #333;
}

/* 댓글 수정 input */
.comment-edit-input {
  width: calc(100% - 120px); /* 버튼 크기 제외 */
  padding: 0.5rem;
  margin-right: 0.5rem;
  border: 1px solid #ddd;
  border-radius: 5px;
  font-size: 1rem;
  box-sizing: border-box;
}

/* 수정 완료 버튼 */
.save-button {
  padding: 0.5rem 1rem;
  font-size: 0.9rem;
  color: white;
  background-color: #28a745;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.2s ease;
}

.save-button:hover {
  background-color: #218838;
}

/* 취소 버튼 */
.cancel-button {
  padding: 0.5rem 1rem;
  font-size: 0.9rem;
  color: #333;
  background-color: #f8f9fa;
  border: 1px solid #ddd;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.2s ease;
  margin-left: 0.5rem;
}

.cancel-button:hover {
  background-color: #e2e6ea;
}
</style>
