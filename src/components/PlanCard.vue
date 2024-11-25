<template>
  <div class="plan-card" @click="handleClick">
    <img :src="computedImageUrl" alt="플랜 이미지" />
    <div class="info">
      <h3>{{ title }}</h3>
      <p>{{ description }}</p>
    </div>
  </div>
</template>

<script>
import defaultImage from "@/assets/plan-default-image.png"; // 기본 이미지 경로를 import

export default {
  name: "PlanCard",
  props: {
    id: {
      type: [String, Number],
      required: true,
    },
    title: String,
    description: String,
    imageUrl: String,
  },
  computed: {
    computedImageUrl() {
      // imageUrl이 null이거나 비어 있으면 기본 이미지 사용
      return this.imageUrl || defaultImage;
    },
  },
  methods: {
    handleClick() {
      this.$emit("plan-click", this.id);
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
