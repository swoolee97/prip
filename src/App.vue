<script>
import Header from "@/components/Header.vue";

export default {
  name: "App",
  components: {
    Header,
  },
};
</script>

<template>
  <div>
    <Header></Header>
    <div>
      <RouterView />
    </div>
  </div>
</template>

<style scoped>

</style>
