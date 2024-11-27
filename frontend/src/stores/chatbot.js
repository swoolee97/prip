import { defineStore } from "pinia";

export const useChatbotStore = defineStore("chatbot", {
  state: () => ({
    isChatbotOpen: false, // 챗봇 창 열림 여부
  }),
  actions: {
    toggleChatbot() {
      this.isChatbotOpen = !this.isChatbotOpen;
    },
    closeChatbot() {
      this.isChatbotOpen = false;
    },
  },
});
