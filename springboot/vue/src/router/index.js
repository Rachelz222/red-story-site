import Vue from 'vue';
import VueRouter from 'vue-router';
// 导入页面组件（懒加载，提升首屏性能）
import Home from '@/views/HomeView.vue';
import Literature from '@/views/LiteratureView.vue';
import Graph from '@/views/GraphView.vue';
import Map from '@/views/MapView.vue';
import story from '@/views/htmlPage.vue';

Vue.use(VueRouter);  // 安装路由插件

// 定义路由规则
const routes = [
    {
        path: '/',
        name: 'Home',
        component: Home  // 首页组件
    },
    {
        path: '/literature',
        name: 'Literature',
        component: Literature  // 文献检索页组件
    },
    {
        path: '/graph',
        name: 'Graph',
        component: Graph  // 知识图谱页组件
    },
    {
        path: '/map',
        name: 'Map',
        component: Map  // 故事地图页组件
    },
    {
        path: '/detail',
        name: 'detail',
        component: story  // 故事详情页
    },
];

// 创建路由实例
const router = new VueRouter({
    mode: 'history',  // 使用 HTML5 History 模式（无 # 号）
    base: process.env.BASE_URL,  // 应用基路径（默认 '/'）
    routes  // 路由规则
});

export default router;