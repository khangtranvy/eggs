import Vue from 'vue';
import VueRouter from 'vue-router';
import store from '../store';

// Components
import Login from '../components/Login.vue';
import Home from '../components/Home.vue';
import DetailTraiGa from '../components/DetailTraiGa.vue';
import DetailDanGa from '../components/DetailDanGa.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { requiresAuth: true }
  },
  {
    path: '/trai-ga/:farmId',
    name: 'DetailTraiGa',
    component: DetailTraiGa,
    meta: { requiresAuth: true }
  },
  {
    path: '/dan-ga/:danGaId',
    name: 'DetailDanGa',
    component: DetailDanGa,
    meta: { requiresAuth: true }
  },
  {
    path: '*',
    redirect: '/'
  }
];

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
});

// Navigation Guard - Bảo vệ các route yêu cầu xác thực
router.beforeEach((to, from, next) => {
  const isLoggedIn = store.getters['auth/isLoggedIn'];
  const requiresAuth = to.meta.requiresAuth !== false;

  if (requiresAuth && !isLoggedIn) {
    // Chưa đăng nhập - chuyển hướng đến login
    next('/login');
  } else if (to.path === '/login' && isLoggedIn) {
    // Đã đăng nhập mà truy cập login - chuyển hướng đến home
    next('/');
  } else {
    next();
  }
});

export default router;
