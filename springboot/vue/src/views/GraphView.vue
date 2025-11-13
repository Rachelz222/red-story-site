<template>
  <div class="graph-container">
    <header>
      <div class="header-content">
        <h1>铸牢中华民族共同体意识数据平台</h1>
        <nav>
          <ul>
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/literature">文献检索</router-link></li>
            <li><router-link to="/graph" class="active">知识图谱</router-link></li>
            <li><router-link to="/map">故事地图</router-link></li>
          </ul>
        </nav>
      </div>
    </header>
    <main>
      <div class="content-area">
        <iframe :src="this.txtUrl" frameborder="0" width="100%" :style="{height: calHeight }" scrolling="auto"></iframe>
      </div>
    </main>
  </div>
</template>

<script>
export default {
  name: 'GraphPage',
  data() {
    return {
      searchQuery: '',
      txtUrl: "https://b.datav.run/share/page/157fea9236e545d035e64163cb6d4797",
    }
  },
  computed: {
    calHeight() {
      return (window.innerHeight - 220) + 'px';
    }
  },
  methods: {
    handleSearch() {
      console.log('执行搜索:', this.searchQuery);
      // 实际项目中这里会调用API进行搜索
    }
  }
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

/* 从graph-styles.css复制的样式 */
body {
  margin: 0;
  font-family: Arial, sans-serif;
  background: linear-gradient(135deg, #ff2200d3, #ffcc00);
}
.content-area {
  padding: 20px;
  border: 1px solid #a4a1a1;
  background-color: #ffffff;
  border-radius: 20px;
  margin: 20px auto;
  width: 80%;
  max-width: 1200px;
  height: 80%;
  min-height: 600px;
  text-align: center;
  display: flex;
  justify-content: space-between;
}
</style>