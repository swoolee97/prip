<template>
  <div class="input-box">
    <input
      type="text"
      placeholder="국가명이나 도시명으로 검색해보세요."
      v-model="searchQuery"
      @input="onInput"
    />
  </div>
</template>

<script>
export default {
  name: "InputBox",
  data() {
    return {
      searchQuery: "",
    };
  },
  methods: {
    onInput() {
      this.$emit("search", this.searchQuery); // 검색 이벤트 전달
    },
  },
};
</script>

<style scoped>
.input-box {
  display: flex;
  align-items: center;
  background-color: #f8f8f8;
  padding: 0.5rem 1rem;
  border-radius: 1rem;
  box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1);
  margin-bottom: 2rem;
  max-width: 600px;
  width: 100%;
}

.input-box input {
  flex: 1;
  border: none;
  outline: none;
  padding: 0.5rem;
  font-size: 1rem;
  background-color: transparent;
}
</style>
