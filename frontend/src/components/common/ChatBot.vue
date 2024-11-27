<template>
  <div id="chatbot-container">
    <!-- 챗봇 대화창 -->
    <div :class="['chatbot-dialog', { hidden: !isChatbotOpen }]" @click.stop>
      <div class="chatbot-header">
        <span>ChatBot</span>
        <button class="close-btn" @click="toggleChatbot">X</button>
      </div>
      <div class="chatbot-body" ref="chatBody">
        <div
          v-for="(message, index) in messages"
          :key="index"
          class="chatbot-message"
        >
          <p>
            <strong>{{ message.role }}:</strong>
            <span
              :class="{
                animated: message.role === 'AI' && message.text === '...',
              }"
            >
              {{ message.text }}
            </span>
          </p>
        </div>
      </div>
      <div class="chatbot-footer">
        <input
          v-model="userMessage"
          @keyup.enter="sendMessage"
          type="text"
          placeholder="메시지를 입력하세요..."
        />
        <button @click="sendMessage">전송</button>
      </div>
    </div>

    <!-- 우측 하단 아이콘 -->
    <button class="chatbot-icon" @click="toggleChatbot">
      <img src="@/assets/chat-icon.png" alt="Chatbot Icon" />
    </button>

    <!-- 배경 클릭 닫기 -->
    <div
      v-if="isChatbotOpen"
      class="chatbot-overlay"
      @click="toggleChatbot"
    ></div>
  </div>
</template>

<script>
import { useChatbotStore } from "@/stores/chatbot";
import axios from "axios";

export default {
  data() {
    return {
      userMessage: "",
      messages: [],
    };
  },
  computed: {
    isChatbotOpen() {
      return useChatbotStore().isChatbotOpen;
    },
  },
  watch: {
    messages() {
      this.scrollToBottom();
    },
  },
  methods: {
    toggleChatbot() {
      useChatbotStore().toggleChatbot();
    },
    async sendMessage() {
      if (!this.userMessage.trim()) return;

      this.messages.push({ role: "사용자", text: this.userMessage });

      try {
        this.messages.push({ role: "AI", text: "..." });
        const response = await axios.post("/api/chatbot/search", {
          question: this.userMessage,
        });
        this.messages.pop(); // "..." 메시지 제거
        this.messages.push({ role: "AI", text: response.data.answer });
        this.userMessage = "";
      } catch (error) {
        console.error("AI 응답 오류:", error);
        this.messages.pop(); // "..." 메시지 제거
        this.messages.push({
          role: "AI",
          text: "죄송합니다. 오류가 발생했습니다.",
        });
      }
    },
    scrollToBottom() {
      this.$nextTick(() => {
        const chatBody = this.$refs.chatBody;
        chatBody.scrollTop = chatBody.scrollHeight;
      });
    },
  },
};
</script>

<style>
#chatbot-container {
  position: fixed;
  bottom: 20px;
  right: 20px;
  z-index: 1000;
}

/* 챗봇 아이콘 */
.chatbot-icon {
  width: 60px;
  height: 60px;
  background-color: transparent;
  border: none;
  cursor: pointer;
}

.chatbot-icon img {
  width: 100%;
  height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
}

.chatbot-icon:hover img {
  transform: scale(1.1);
}

/* 챗봇 대화창 */
.chatbot-dialog {
  width: 350px;
  height: 500px;
  background-color: white;
  border: 1px solid #ddd;
  border-radius: 15px;
  box-shadow: 0 8px 15px rgba(0, 0, 0, 0.2);
  position: fixed;
  bottom: 80px;
  right: 20px;
  display: flex;
  flex-direction: column;
  opacity: 0;
  transform: translateY(20px);
  animation: chatbot-slide-in 0.4s forwards ease-out;
  z-index: 1100;
}

@keyframes chatbot-slide-in {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.chatbot-dialog.hidden {
  animation: chatbot-slide-out 0.4s forwards ease-in;
}

@keyframes chatbot-slide-out {
  from {
    opacity: 1;
    transform: translateY(0);
  }
  to {
    opacity: 0;
    transform: translateY(20px);
  }
}

/* 챗봇 헤더 */
.chatbot-header {
  background-color: #4ecdc4;
  color: white;
  padding: 10px;
  border-top-left-radius: 15px;
  border-top-right-radius: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  font-size: 18px;
}

.chatbot-header .close-btn {
  background-color: transparent;
  border: none;
  color: white;
  font-size: 18px;
  cursor: pointer;
}

/* 챗봇 바디 */
.chatbot-body {
  flex: 1;
  padding: 15px;
  overflow-y: auto;
}

/* 메시지 스타일 */
.chatbot-message {
  margin-bottom: 10px;
  animation: message-fade-in 0.3s ease-out;
}

.chatbot-message .animated {
  animation: fadeInOut 1s infinite alternate;
}

@keyframes message-fade-in {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

@keyframes fadeInOut {
  from {
    opacity: 0.5;
  }
  to {
    opacity: 1;
  }
}

/* 챗봇 입력창 */
.chatbot-footer {
  padding: 10px;
  border-top: 1px solid #ddd;
  display: flex;
  gap: 10px;
}

.chatbot-footer input {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 8px;
}

.chatbot-footer button {
  background-color: #4ecdc4;
  color: white;
  border: none;
  padding: 10px 15px;
  border-radius: 8px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.chatbot-footer button:hover {
  background-color: #3ab5a1;
}

/* 배경 클릭 닫기 */
.chatbot-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background: rgba(0, 0, 0, 0);
  z-index: 1000;
}
</style>
