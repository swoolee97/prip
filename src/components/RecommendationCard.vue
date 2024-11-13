<!-- components/RecommendationCard.vue -->
<script setup>
import { defineProps } from "vue";

const props = defineProps({
  title: {
    type: String,
    required: true,
  },
});
</script>

<template>
  <div class="card">
    <h2>{{ title }}</h2>
    <p>여행지를 소개하는 간단한 설명입니다.</p>
  </div>
</template>

<style scoped>
.card {
  width: 200px;
  padding: 1rem;
  background-color: #f5f5f5;
  border-radius: 8px;
  text-align: center;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
}
.card h2 {
  font-size: 1.2rem;
  margin-bottom: 0.5rem;
}
.card p {
  font-size: 0.9rem;
  color: #555;
}
</style>
