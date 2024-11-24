<template>
  <div class="create-post-container">
    <h1>{{ regionName }} 글 등록</h1>

    <form @submit.prevent="submitPost">
      <div class="form-group">
        <label for="title">제목</label>
        <input
          id="title"
          v-model="post.title"
          type="text"
          placeholder="제목을 입력하세요"
          required
        />
      </div>

      <div class="form-group">
        <label for="content">내용</label>
        <textarea
          id="content"
          v-model="post.content"
          placeholder="내용을 입력하세요"
          required
        ></textarea>
      </div>

      <button type="submit" class="submit-button">등록하기</button>
    </form>
  </div>
</template>

<script>
import axios from "@/utils/authAxios"; // Axios 인스턴스 가져오기

export default {
  name: "PostCreateView",
  data() {
    return {
      regionName: this.$route.params.region,
      post: {
        title: "",
        content: "",
      },
    };
  },
  methods: {
    async submitPost() {
      try {
        await axios.post("/api/board", {
          ...this.post,
          region: this.regionName,
        });
        alert("글이 성공적으로 등록되었습니다!");
        this.$router.push(`/board/${this.regionName}`);
      } catch (error) {
        console.error("글 등록 중 오류가 발생했습니다.", error);
        alert("글 등록에 실패했습니다. 다시 시도해주세요.");
      }
    },
  },
};
</script>

<style scoped>
.create-post-container {
  padding: 2rem;
}

h1 {
  font-size: 2rem;
  margin-bottom: 1rem;
}

.form-group {
  margin-bottom: 1rem;
}

label {
  display: block;
  font-weight: bold;
  margin-bottom: 0.5rem;
}

input,
textarea {
  width: 100%;
  padding: 0.5rem;
  border: 1px solid #ddd;
  border-radius: 5px;
}

textarea {
  height: 150px;
  resize: none;
}

.submit-button {
  padding: 0.5rem 1rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  font-size: 1rem;
}

.submit-button:hover {
  background-color: #0056b3;
}
</style>
