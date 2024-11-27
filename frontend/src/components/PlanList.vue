<template>
  <div class="plan-list">
    <PlanCard
      v-for="(plan, index) in plans"
      :key="index"
      :id="plan.id"
      :title="plan.title"
      :description="plan.description"
      :imageUrl="plan.imageUrl"
      :liked="plan.liked"
      @plan-click="$emit('plan-click', $event)"
      @like-toggle="$emit('like-toggle', $event)"
    />
  </div>
</template>

<script>
import PlanCard from "@/components/PlanCard.vue";

export default {
  name: "PlanList",
  components: {
    PlanCard,
  },
  props: {
    plans: {
      type: Array,
      required: true,
    },
  },
};
</script>

<style scoped>
.plan-list {
  display: grid;
  grid-template-columns: repeat(4, 1fr); /* 4열 그리드 */
  gap: 1.5rem; /* 카드 간의 간격 */
  max-width: 1200px;
  margin: 0 auto;
  padding: 1rem;
}
</style>
