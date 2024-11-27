<template>
  <div class="qna-form">
    <h2>게시글 작성</h2>
    <form @submit.prevent="handleSubmit">
      <div class="form-group">
        <label for="title">제목</label>
        <input type="text" id="title" v-model="qna.title" required />
      </div>
      <div class="form-group">
        <label for="content">내용</label>
        <textarea id="content" v-model="qna.content" required></textarea>
      </div>
      <button type="submit" class="submit-button">등록하기</button>
    </form>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "QnaForm",
  data() {
    return {
      qna: {
        title: "",
        content: "",
        userId: 1, // 사용자 ID (고정값으로 설정, 로그인 연동 시 변경 필요)
      },
    };
  },
  methods: {
    async handleSubmit() {
      try {
        // 서버에 데이터 저장
        await axios.post("/api/qna", this.qna);
        alert("게시글이 등록되었습니다.");
        // 게시판 페이지로 이동
        this.$router.push("/qna");
      } catch (error) {
        console.error("게시글 등록 중 오류 발생:", error);
      }
    },
  },
};
</script>

<style scoped>
.qna-form {
  max-width: 600px;
  margin: 2rem auto;
}
.form-group {
  margin-bottom: 1rem;
}
.form-group label {
  display: block;
  margin-bottom: 0.5rem;
}
.form-group input,
.form-group textarea {
  width: 100%;
  padding: 0.5rem;
  border: 1px solid #ccc;
  border-radius: 0.25rem;
}
.submit-button {
  padding: 0.6rem 1.2rem;
  background-color: #4ecdc4;
  color: white;
  border: none;
  border-radius: 0.25rem;
  cursor: pointer;
}
.submit-button:hover {
  background-color: #3fb7a8;
}
</style>
