<template>
  <div class="dashboard">
    <el-card>
      <template #header>
        <span>系统概览</span>
      </template>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card class="stat-card" shadow="hover">
            <div class="stat-title">学生总数</div>
            <div class="stat-value">{{ studentCount }}</div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card class="stat-card" shadow="hover">
            <div class="stat-title">教师总数</div>
            <div class="stat-value">{{ teacherCount }}</div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card class="stat-card" shadow="hover">
            <div class="stat-title">当前用户</div>
            <div class="stat-value">{{ username }}</div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>

    <el-card style="margin-top: 20px">
      <template #header>
        <span>欢迎使用</span>
      </template>
      <p>高校管理系统，支持学生、教师信息的增删改查管理。</p>
      <p>左侧菜单可切换不同管理模块。</p>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getStudentList } from '@/api/student'
import { getTeacherList } from '@/api/teacher'

const studentCount = ref(0)
const teacherCount = ref(0)
const username = ref('')

const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
username.value = userInfo.username || ''

onMounted(async () => {
  try {
    const students: any = await getStudentList(1, 1)
    studentCount.value = students.total || 0
  } catch (e) {
    // ignore
  }
  try {
    const teachers: any = await getTeacherList(1, 1)
    teacherCount.value = teachers.total || 0
  } catch (e) {
    // ignore
  }
})
</script>

<style scoped>
.stat-card {
  text-align: center;
}
.stat-title {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}
.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #409EFF;
}
</style>
