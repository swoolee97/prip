<template>
  <div class="plan-card" @click="handleClick">
    <img src="/images/good_eye_deer.jpg" alt="플랜 이미지" />
    <div class="info">
      <h3>{{ title }}</h3>
      <p>{{ description }}</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "PlanCard",
  props: {
    id: {
      type: [String, Number],
      required: true, // ID를 필수로 설정
    },
    title: String,
    description: String,
    imageUrl: String,
  },
  methods: {
    handleClick() {
      this.$emit("plan-click", this.id); // 클릭 이벤트 발생
    },
  },
};
</script>

<style scoped>
.plan-card {
  cursor: pointer;
  border: 1px solid #ddd;
  border-radius: 10px;
  overflow: hidden;
  text-align: left;
  transition: transform 0.2s ease;
}

.plan-card:hover {
  transform: scale(1.05);
}

.plan-card img {
  width: 100%;
  height: 150px;
  object-fit: cover;
}

.info {
  padding: 1rem;
}
</style>
