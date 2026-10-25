<template>
  <el-container class="layout">
    <!-- 侧边栏 -->
    <el-aside width="220px" class="aside">
      <div class="logo">高校管理系统</div>
      <el-menu
        :default-active="activeMenu"
        router
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
      >
        <el-menu-item index="/home">
          <el-icon><House /></el-icon>
          <span>首页</span>
        </el-menu-item>
        <!-- 学生管理：admin / teacher / leader 可见 -->
        <el-menu-item index="/home/student" v-if="isAdmin || isTeacher || isLeader">
          <el-icon><User /></el-icon>
          <span>学生管理</span>
        </el-menu-item>
        <!-- 教师管理：admin / leader 可见 -->
        <el-menu-item index="/home/teacher" v-if="isAdmin || isLeader">
          <el-icon><Avatar /></el-icon>
          <span>教师管理</span>
        </el-menu-item>
        <!-- 课程管理：admin/teacher/leader 看"课程管理"，student 看"我的课程" -->
        <el-menu-item index="/home/course">
          <el-icon><Reading /></el-icon>
          <span>{{ isStudent ? '我的课程' : '课程管理' }}</span>
        </el-menu-item>
        <!-- 成绩管理：admin/teacher/leader 看"成绩管理"，student 看"我的成绩" -->
        <el-menu-item index="/home/score">
          <el-icon><Document /></el-icon>
          <span>{{ isStudent ? '我的成绩' : '成绩管理' }}</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 右侧主区域 -->
    <el-container>
      <!-- 顶部栏 -->
      <el-header class="header">
        <span class="welcome">欢迎，{{ roleName }} {{ realName }}</span>
        <el-button type="danger" size="small" @click="handleLogout">退出登录</el-button>
      </el-header>

      <!-- 内容区 -->
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { House, User, Avatar, Reading, Document } from '@element-plus/icons-vue'
import { logout } from '@/api/auth'

const router = useRouter()
const route = useRoute()

const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
const realName = userInfo.realName || ''

// 角色判断
const roles: string[] = userInfo.roles || []
const isAdmin = computed(() => roles.includes('admin'))
const isTeacher = computed(() => roles.includes('teacher'))
const isStudent = computed(() => roles.includes('student'))
const isLeader = computed(() => roles.includes('leader'))

// 角色中文名
const roleName = computed(() => {
  if (isAdmin.value) return '系统管理员'
  if (isLeader.value) return '学院领导'
  if (isTeacher.value) return '教师'
  if (isStudent.value) return '学生'
  return ''
})

const activeMenu = computed(() => route.path)

const handleLogout = async () => {
  try {
    await logout()
  } catch (e) {
    // 忽略登出接口错误
  }
  localStorage.removeItem('token')
  localStorage.removeItem('userInfo')
  router.push('/login')
}
</script>

<style scoped>
.layout {
  height: 100vh;
}
.aside {
  background-color: #304156;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid #1f2d3d;
}
.el-menu {
  border-right: none;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
}
.welcome {
  font-size: 14px;
  color: #606266;
}
.main {
  background-color: #f0f2f5;
}
</style>
