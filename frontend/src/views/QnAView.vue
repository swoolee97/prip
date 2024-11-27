<template>
  <div class="qna-container">
    <h1>QnA 게시판</h1>
    <p>여행 관련 질문과 답변을 나누어 보세요.</p>

    <!-- QnA Table -->
    <div class="table-container">
      <table class="qna-table">
        <thead>
          <tr>
            <th>No</th>
            <th>제목</th>
            <th>글쓴이</th>
            <th>작성시간</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(post, index) in posts" :key="post.id">
            <td>{{ index + 1 }}</td>
            <td>{{ post.title }}</td>
            <td>{{ post.userId }}</td>
            <td>{{ new Date(post.createdAt).toLocaleDateString() }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Search and Write Section -->
    <div class="actions">
      <input
        type="text"
        class="search-input"
        placeholder="제목으로 검색하세요."
        v-model="searchQuery"
        @input="searchPosts"
      />
      <button class="write-button" @click="writePost">글쓰기</button>
    </div>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "QnAView",
  data() {
    return {
      searchQuery: "",
      posts: [], // 서버에서 가져온 QnA 데이터 저장
    };
  },
  methods: {
    // 서버에서 전체 QnA 데이터 가져오기
    async fetchPosts() {
      try {
        const response = await axios.get("/api/qna");
        this.posts = response.data;
      } catch (error) {
        console.error("QnA 데이터를 가져오는 중 오류 발생:", error);
      }
    },

    // 제목으로 검색
    async searchPosts() {
      try {
        if (this.searchQuery.trim() === "") {
          // 검색어가 없으면 전체 데이터 가져오기
          await this.fetchPosts();
        } else {
          const response = await axios.get("/api/qna/search", {
            params: { keyword: this.searchQuery.trim() },
          });
          this.posts = response.data;
        }
      } catch (error) {
        console.error("QnA 검색 중 오류 발생:", error);
      }
    },

    // 글쓰기 버튼 동작
    writePost() {
      this.$router.push({ name: "CreateQna" }); // "CreateQna" 페이지로 이동
    },
  },
  mounted() {
    // 컴포넌트가 마운트될 때 전체 데이터 가져오기
    this.fetchPosts();
  },
};
</script>

<style scoped>
.qna-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding-top: 2rem;
}

h1 {
  font-size: 2rem;
  margin-bottom: 1rem;
}

p {
  font-size: 1.2rem;
  color: #555;
  margin-bottom: 2rem;
}

.table-container {
  width: 80%;
  margin-bottom: 2rem;
}

.qna-table {
  width: 100%;
  border-collapse: collapse;
  text-align: left;
}

.qna-table th,
.qna-table td {
  padding: 0.8rem;
  border: 1px solid #ddd;
}

.qna-table th {
  background-color: #f8f8f8;
  font-weight: bold;
}

.qna-table tr:nth-child(even) {
  background-color: #f9f9f9;
}

.actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 80%;
}

.search-input {
  flex: 1;
  padding: 0.5rem 1rem;
  border: 1px solid #ccc;
  border-radius: 0.5rem;
  margin-right: 1rem;
}

.write-button {
  background-color: #4ecdc4;
  color: white;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 0.5rem;
  cursor: pointer;
  font-weight: bold;
  transition: background-color 0.3s ease;
}

.write-button:hover {
  background-color: #3fb7a8;
}
</style>
