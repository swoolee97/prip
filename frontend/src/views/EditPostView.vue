<template>
  <div class="edit-container">
    <h1 class="edit-title">게시글 수정</h1>

    <form @submit.prevent="updatePost">
      <div class="form-group">
        <label for="title">제목</label>
        <input type="text" id="title" v-model="post.title" required />
      </div>

      <div class="form-group">
        <label for="content">내용</label>
        <textarea
          id="content"
          v-model="post.content"
          rows="10"
          required
        ></textarea>
      </div>

      <div class="form-actions">
        <button type="submit">저장</button>
        <button type="button" @click="cancelEdit">취소</button>
      </div>
    </form>
  </div>
</template>
<script>
import axios from "@/utils/authAxios";

export default {
  name: "EditPostView",
  props: ["region", "postId"],
  data() {
    return {
      post: {
        title: "",
        content: "",
      },
    };
  },
  methods: {
    async fetchPost() {
      try {
        const response = await axios.get(`/api/board/${this.postId}`);
        this.post = {
          title: response.data.title,
          content: response.data.content,
        };
      } catch (error) {
        console.error("게시글 정보를 가져오는 중 오류가 발생했습니다.", error);
      }
    },
    async updatePost() {
      try {
        await axios.patch(`/api/board/${this.postId}`, this.post);
        alert("게시글이 성공적으로 수정되었습니다.");
        this.$router.push(`/board/${this.region}/detail/${this.postId}`);
      } catch (error) {
        console.error("게시글 수정 중 오류가 발생했습니다.", error);
      }
    },
    cancelEdit() {
      this.$router.push(`/board/${this.region}/detail/${this.postId}`);
    },
  },
  created() {
    this.fetchPost();
  },
};
</script>
<style scoped>
.edit-container {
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

.edit-title {
  font-size: 1.8rem;
  font-weight: bold;
  color: #333;
  text-align: center;
}

.form-group {
  display: flex;
  flex-direction: column;
  margin-bottom: 1.5rem;
}

.form-group label {
  font-size: 1rem;
  margin-bottom: 0.5rem;
  color: #666;
}

.form-group input,
.form-group textarea {
  font-size: 1rem;
  padding: 0.5rem;
  border: 1px solid #ddd;
  border-radius: 5px;
  width: 100%;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 1rem;
}

.form-actions button {
  padding: 0.5rem 1rem;
  font-size: 1rem;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.form-actions button[type="submit"] {
  background-color: #007bff;
  color: #fff;
}

.form-actions button[type="submit"]:hover {
  background-color: #0056b3;
}

.form-actions button[type="button"] {
  background-color: #f4f4f4;
  color: #333;
}

.form-actions button[type="button"]:hover {
  background-color: #ddd;
}
</style>
