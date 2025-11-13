<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script>

export default {
  name: 'App',

}
</script>

<style>
@import url('./assets/styles/global.css');

body {
  margin: 0;
  font-family: Arial, sans-serif;
  background: linear-gradient(135deg, #ff2200d3, #ffcc00);
}

main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}
</style>