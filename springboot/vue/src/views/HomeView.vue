<template>
  <div>
    <header>
      <div class="header-content">
        <h1>铸牢中华民族共同体意识数据平台</h1>
        <nav>
          <ul>
            <li><router-link to="/" class="active">首页</router-link></li>
            <li><router-link to="/literature">文献检索</router-link></li>
            <li><router-link to="/graph">知识图谱</router-link></li>
            <li><router-link to="/map">故事地图</router-link></li>
          </ul>
        </nav>
      </div>
    </header>

    <section class="recommended-stories">
      <div class="story-card">
        <div class="story-details">
          <h2>最热故事推荐</h2>
          <img src="../assets/images/彝海结盟图.jpg" alt="推荐故事图片">
          <p>刘伯承带领的红军在经过彝族聚居区时...</p>
          <div class="more-stories">
            <router-link to="/literature" class="read-more">查看更多</router-link>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script>

export default {
  name: 'HomeView',
}
</script>

<style scoped>
header {
  padding: 20px 0;
  text-align: center;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
}

header h1 {
  margin: 0;
  color: #ffffff;
  font-size: 2em;
}

nav ul {
  list-style-type: none;
  padding: 0;
  display: flex;
}

nav ul li {
  margin: 0 15px;
}

nav ul li a {
  color: #fff;
  text-decoration: none;
  padding: 10px;
}

nav ul li a.active {
  background-color: transparent;
  color: #fffb00;
  border-radius: 20px;
}

.recommended-stories {
  margin-top:50px;
  display: flex;
  justify-content: center;
  gap: 50px;
  flex-wrap: wrap;
}

.story-card {
  background-color: #ffffff;
  border: 1px solid #a4a1a1;
  padding: 20px;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  width: 500px;
}

.story-details {
  margin-top: 0px;
}

.story-details h2 {
  margin: 0;
  font-size: 1.2em;
}

.story-details img {
  margin-top: 10px;
  width: 100%;
  height: auto;
  border: 1px solid #a4a1a1;
  border-radius: 20px;
}

.story-details p {
  margin: 10px 0;
  text-align: center;
}

.more-stories {
  text-align: center;
}

.read-more {
  color: #ff7300;
  text-decoration: none;
}
</style>