<template>
  <div class="map-container">
    <header>
      <!-- 保留原有导航结构 -->
      <div class="header-content">
        <h1>铸牢中华民族共同体意识数据平台</h1>
        <nav>
          <ul>
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/literature">文献检索</router-link></li>
            <li><router-link to="/graph">知识图谱</router-link></li>
            <li><router-link to="/map" class="active">故事地图</router-link></li>
          </ul>
        </nav>
      </div>
    </header>
    <main>
      <div class="content-area">
        <div id="leaflet-map" ref="leafletMap"></div>
      </div>
    </main>
  </div>
</template>

<script>
import L from 'leaflet'
import 'leaflet/dist/leaflet.css'

export default {
  data() {
    return {
      map: null,
      zoom: 11,
      center: [31.230378, 121.473658],
    }
  },
  mounted() {
    this.initMap();
  },

  methods: {
    initMap() {
      this.map = L.map(this.$refs.leafletMap, {
        center: this.center,
        zoom: this.zoom,
        zoomControl: false,
        attributionControl: false
      });

      L.tileLayer('https://webrd0{s}.is.autonavi.com/appmaptile?lang=zh_cn&size=1&scale=1&style=8&x={x}&y={y}&z={z}', {
        subdomains: '1234',
        maxZoom: 19,
        minZoom: 10
      }).addTo(this.map);

      const icon = L.icon({
        iconUrl: 'https://img2.baidu.com/it/u=1017327473,3649258168&fm=253&fmt=auto&app=138&f=PNG?w=500&h=500',
        iconSize: [50, 50],
      });
    }
  }
};
</script>

<style scoped>
#leaflet-map {
  width: 960px;
  height: 600px;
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