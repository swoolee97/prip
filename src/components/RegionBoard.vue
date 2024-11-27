<template>
  <div class="region-board">
    <RegionCard
      v-for="region in regions"
      :key="region.englishName"
      :englishName="region.englishName"
      :koreanName="region.koreanName"
      :image="region.image"
    />
  </div>
</template>

<script>
import RegionCard from "@/components/RegionCard.vue";
import boardRegions from "@/data/boardRegions.json";

export default {
  name: "RegionBoard",
  components: {
    RegionCard,
  },
  data() {
    return {
      boardRegions,
      regions: [
        {
          englishName: "SEOUL",
          koreanName: "서울",
          image: "/images/seoul.jpg",
        },
        {
          englishName: "BUSAN",
          koreanName: "부산",
          image: "/images/busan.jpg",
        },
        { englishName: "JEJU", koreanName: "제주", image: "/images/jeju.jpg" },
        {
          englishName: "DAEGU",
          koreanName: "대구",
          image: "/images/daegu.jpg",
        },
        {
          englishName: "GWANGJU",
          koreanName: "광주",
          image: "/images/gwangju.jpg",
        },
        {
          englishName: "INCHEON",
          koreanName: "인천",
          image: "/images/incheon.jpg",
        },
        {
          englishName: "DAEJEON",
          koreanName: "대전",
          image: "/images/daejeon.jpg",
        },
        {
          englishName: "ULSAN",
          koreanName: "울산",
          image: "/images/ulsan.jpg",
        },
        {
          englishName: "GANGWON",
          koreanName: "강원",
          image: "/images/gangwon.jpg",
        },
      ],
    };
  },
};
</script>

<style scoped>
.region-board {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
  padding: 20px;
}
</style>
