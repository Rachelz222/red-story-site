<template>
  <div class="iframe-container">
  <iframe :src="htmlSrc" frameborder="0" style="width: 100%; height: 100%;" ></iframe>
  </div>
</template>

<script>
export default {
  data() {
    return {
      htmlSrc: '/story.html' // 指定HTML文件的路径
    };
  }
};
</script>

<style scoped>
.iframe-container {
  position: absolute; /* 或 fixed */
  top: 0;
  left: 0;
  right: 0;
  bottom: 0; /* 关键：占满父容器 */
  overflow: auto; /* 允许内部滚动 */
}
</style>