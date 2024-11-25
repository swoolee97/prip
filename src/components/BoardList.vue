<template>
  <div class="region-board-container">
    <h1 class="board-title">{{ regionName }} 게시판</h1>
    <p class="board-subtitle">해당 지역에서 소통과 정보를 나누세요.</p>

    <!-- 등록하기 버튼 -->
    <div class="board-actions">
      <button class="create-post-button" @click="goToCreatePost">
        글 등록하기
      </button>
    </div>
    <!-- 게시판 테이블 -->
    <table class="board-table">
      <thead>
        <tr>
          <th>No</th>
          <th>제목</th>
          <th>글쓴이</th>
          <th>작성시간</th>
          <th>좋아요</th>
        </tr>
      </thead>
      <tbody>
        <tr
          v-for="(board, index) in boards.content"
          :key="board.id"
          @click="viewBoardDetail(board.id)"
        >
          <td>
            {{ boards.totalElements - (boards.number * boards.size + index) }}
          </td>
          <td>{{ board.title }}</td>
          <td>{{ board.writerNickname }}</td>
          <td>{{ formatDate(board.createdAt) }}</td>
          <td>{{ board.likes || 0 }}</td>
        </tr>
      </tbody>
    </table>

    <!-- 페이지네이션 -->
    <div class="pagination">
      <button :disabled="boards.number === 0" @click="fetchBoards(0)">«</button>
      <button :disabled="boards.first" @click="fetchBoards(boards.number - 1)">
        ‹
      </button>
      <span
        v-for="page in paginationNumbers"
        :key="page"
        :class="{ active: boards.number === page }"
        @click="fetchBoards(page)"
      >
        {{ page + 1 }}
      </span>
      <button :disabled="boards.last" @click="fetchBoards(boards.number + 1)">
        ›
      </button>
      <button
        :disabled="boards.number === boards.totalPages - 1"
        @click="fetchBoards(boards.totalPages - 1)"
      >
        »
      </button>
    </div>
  </div>
</template>

<script>
import axios from "axios";
import { useAuthStore } from "@/stores/auth";

export default {
  name: "RegionBoard",
  data() {
    return {
      regionName: this.$route.params.region,
      boards: {
        content: [],
        totalElements: 0,
        number: 0,
        size: 10,
        totalPages: 0,
        first: true,
        last: true,
      },
    };
  },
  computed: {
    paginationNumbers() {
      const totalPages = this.boards.totalPages;
      const currentPage = this.boards.number;
      const maxVisiblePages = 5; // 최대 5개의 페이지 버튼 표시

      const startPage = Math.max(
        0,
        currentPage - Math.floor(maxVisiblePages / 2)
      );
      const endPage = Math.min(totalPages, startPage + maxVisiblePages);

      return Array.from(
        { length: endPage - startPage },
        (_, i) => startPage + i
      );
    },
  },
  methods: {
    async fetchBoards(page = 0) {
      try {
        const response = await axios.get("/api/board", {
          params: {
            region: this.regionName,
            page: page,
            size: 10,
          },
        });
        console.log(response.data);
        this.boards = response.data;
      } catch (error) {
        console.error("게시글을 가져오는 중 오류가 발생했습니다.", error);
      }
    },
    viewBoardDetail(boardId) {
      this.$router.push(`/board/${this.regionName}/detail/${boardId}`);
    },
    formatDate(dateString) {
      const now = new Date();
      const date = new Date(dateString);

      if (
        date.getFullYear() === now.getFullYear() &&
        date.getMonth() === now.getMonth() &&
        date.getDate() === now.getDate()
      ) {
        return date.toLocaleTimeString("ko-KR", {
          hour: "2-digit",
          minute: "2-digit",
        });
      }
      return date.toLocaleDateString("ko-KR", {
        month: "2-digit",
        day: "2-digit",
      });
    },
    goToCreatePost() {
      // 로그인이 되어 있지 않으면 로그인 페이지로 이동
      const authStore = useAuthStore();
      if (authStore.isAuthorized()) {
        this.$router.push(`/board/${this.regionName}/create`);
      } else {
        alert("로그인이 필요합니다.");
        this.$router.push("/auth");
      }
    },
  },
  created() {
    this.fetchBoards();
  },
};
</script>

<style scoped>
.region-board-container {
  padding: 2rem;
  text-align: center;
}

.board-title {
  font-size: 2rem;
  font-weight: bold;
  margin-bottom: 1rem;
}

.board-subtitle {
  font-size: 1.2rem;
  color: #555;
  margin-bottom: 2rem;
}

/* 게시판 테이블 */
.board-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 2rem;
}

.board-table th,
.board-table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: center;
}

.board-table th {
  background-color: #f4f4f4;
  font-weight: bold;
}

.board-table tr:hover {
  background-color: #f9f9f9;
  cursor: pointer;
}

/* 페이지네이션 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 0.5rem;
  margin-top: 1rem;
}

.pagination button,
.pagination span {
  padding: 0.5rem 1rem;
  background-color: #fff;
  border: 1px solid #ddd;
  border-radius: 5px;
  cursor: pointer;
}

.pagination button:disabled {
  background-color: #f4f4f4;
  color: #aaa;
  cursor: not-allowed;
}

.pagination span {
  color: #555;
}

.pagination span.active {
  background-color: #007bff;
  color: #fff;
  font-weight: bold;
}

.pagination span:hover {
  background-color: #e9ecef;
}
.board-actions {
  margin-bottom: 1rem;
  text-align: right;
}

.create-post-button {
  padding: 0.5rem 1rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
  font-size: 1rem;
}

.create-post-button:hover {
  background-color: #0056b3;
}
</style>
