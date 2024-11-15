<template>
  <div class="plan-card" @click="goToDetail">
    <img :src="imageUrl" alt="Plan Image" class="plan-image" />
    <div class="plan-info">
      <h2 class="plan-title">{{ title }}</h2>
      <p class="plan-description">{{ description }}</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "PlanCard",
  props: {
    title: {
      type: String,
      required: true,
    },
    description: {
      type: String,
      required: false,
      default: "이 플랜에 대한 간단한 설명입니다.",
    },
    imageUrl: {
      type: String,
      required: true,
    },
  },
  methods: {
    goToDetail() {
      // 상세 페이지로 이동하는 로직. 예시로 'plan-detail' 라우트 사용
      this.$router.push({ name: "plan-detail", params: { title: this.title } });
    },
  },
};
</script>

<style scoped>
.plan-card {
  width: 100%;
  max-width: 300px;
  border: 1px solid #ddd;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: transform 0.2s ease-in-out;
}

.plan-card:hover {
  transform: scale(1.05);
}

.plan-image {
  width: 100%;
  height: 150px;
  object-fit: cover;
}

.plan-info {
  padding: 1rem;
  text-align: left;
}

.plan-title {
  font-size: 1.2rem;
  font-weight: bold;
  margin-bottom: 0.5rem;
}

.plan-description {
  font-size: 1rem;
  color: #666;
}
</style>
