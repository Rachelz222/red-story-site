// src/main.js (Vue 2 正确写法)
import Vue from 'vue'
import App from './App.vue'
import router from './router'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css'; // 必须引入样式！
import './assets/styles/global.css'

Vue.use(ElementUI,{size: "small"});

Vue.config.productionTip = false

new Vue({
    router,
    render: h => h(App)
}).$mount('#app')