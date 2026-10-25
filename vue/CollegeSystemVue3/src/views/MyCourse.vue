<template>
  <div class="course-list">
    <el-card>
      <template #header>
        <span>{{ isStudent ? '我的课程' : '课程列表' }}</span>
      </template>

      <!-- 搜索框 -->
      <el-form :inline="true" :model="searchForm" style="margin-bottom: 12px">
        <el-form-item label="课程名称">
          <el-input v-model="searchForm.courseName" placeholder="请输入课程名称" clearable />
        </el-form-item>
        <el-form-item label="课程编号">
          <el-input v-model="searchForm.courseCode" placeholder="请输入课程编号" clearable />
        </el-form-item>
        <el-form-item label="授课教师">
          <el-input v-model="searchForm.teacherName" placeholder="请输入教师姓名" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="list" border>
        <el-table-column prop="courseCode" label="课程编号" width="120" />
        <el-table-column prop="courseName" label="课程名称" min-width="150" />
        <el-table-column prop="teacherName" label="授课教师" width="120" />
        <el-table-column prop="credit" label="学分" width="80" />
        <el-table-column prop="classHour" label="课时" width="80" />
        <el-table-column prop="semester" label="学期" width="140" />
        <el-table-column prop="classroom" label="教室" width="120" />
        <el-table-column prop="weekTime" label="上课时间" min-width="180" />
        <el-table-column prop="deptName" label="开课院系" width="140" />
      </el-table>
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 16px; justify-content: flex-end"
        @size-change="handleSizeChange"
        @current-change="handlePageChange"
      />
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { getCourseList } from '@/api/course'

const list = ref<any[]>([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

// 搜索表单
const searchForm = ref({ courseName: '', courseCode: '', teacherName: '' })

// 获取当前用户角色
const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
const roles: string[] = userInfo.roles || []
const isStudent = computed(() => roles.includes('student'))

const loadList = async () => {
  try {
    const res: any = await getCourseList(pageNum.value, pageSize.value, searchForm.value)
    list.value = res.records || []
    total.value = res.total || 0
  } catch (e) {
    // 错误由拦截器处理
  }
}

const handleSizeChange = (size: number) => {
  pageSize.value = size
  pageNum.value = 1
  loadList()
}

const handlePageChange = (page: number) => {
  pageNum.value = page
  loadList()
}

// 搜索：重置到第1页并查询
const handleSearch = () => {
  pageNum.value = 1
  loadList()
}

// 重置搜索条件
const handleReset = () => {
  searchForm.value = { courseName: '', courseCode: '', teacherName: '' }
  pageNum.value = 1
  loadList()
}

onMounted(() => {
  loadList()
})
</script>

<style scoped>
.course-list {
  padding: 16px;
}
</style>
