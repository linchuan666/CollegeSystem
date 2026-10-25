import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/home',
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    redirect: '/home/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
      },
      {
        path: 'student',
        name: 'Student',
        component: () => import('@/views/StudentList.vue'),
      },
      {
        path: 'teacher',
        name: 'Teacher',
        component: () => import('@/views/TeacherList.vue'),
      },
      {
        path: 'course',
        name: 'Course',
        component: () => import('@/views/MyCourse.vue'),
      },
      {
        path: 'score',
        name: 'Score',
        component: () => import('@/views/MyScore.vue'),
      },
    ],
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

// ========== 路由守卫：未登录跳转登录页 ==========
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path === '/login') {
    next()
  } else if (!token) {
    next('/login')
  } else {
    next()
  }
})

export default router
