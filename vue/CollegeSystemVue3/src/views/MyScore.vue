<template>
  <div class="score-list">
    <el-card>
      <template #header>
        <span>{{ isStudent ? '我的成绩' : '成绩列表' }}</span>
      </template>

      <!-- 搜索框 -->
      <el-form :inline="true" :model="searchForm" style="margin-bottom: 12px">
        <el-form-item label="课程名称">
          <el-input v-model="searchForm.courseName" placeholder="请输入课程名称" clearable />
        </el-form-item>
        <el-form-item label="课程编号">
          <el-input v-model="searchForm.courseCode" placeholder="请输入课程编号" clearable />
        </el-form-item>
        <el-form-item label="班级" v-if="!isStudent">
          <el-input v-model="searchForm.className" placeholder="请输入班级" clearable />
        </el-form-item>
        <el-form-item label="学生姓名" v-if="!isStudent">
          <el-input v-model="searchForm.studentName" placeholder="请输入学生姓名" clearable />
        </el-form-item>
        <el-form-item label="学号" v-if="!isStudent">
          <el-input v-model="searchForm.stuId" placeholder="请输入学号" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 成绩统计面板（教师/admin） -->
      <el-card v-if="!isStudent" shadow="never" style="margin-bottom: 16px; background: #f5f7fa">
        <el-form :inline="true" :model="statsForm" size="small">
          <el-form-item label="课程">
            <el-select v-model="statsForm.courseId" placeholder="选择课程" style="width: 220px">
              <el-option v-for="c in courseOptions" :key="c.id" :label="`${c.courseName}（${c.courseCode}）`" :value="c.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="班级">
            <el-select v-model="statsForm.className" placeholder="选择班级" style="width: 180px">
              <el-option v-for="cn in classOptions" :key="cn" :label="cn" :value="cn" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="success" @click="loadStats">统计</el-button>
          </el-form-item>
        </el-form>
        <el-row v-if="stats" :gutter="16" style="margin-top: 8px">
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ stats.totalCount }}</div><div class="stat-label">总人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box pass"><div class="stat-num">{{ stats.passCount }}</div><div class="stat-label">及格人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box fail"><div class="stat-num">{{ stats.failCount }}</div><div class="stat-label">不及格人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ stats.passRate }}%</div><div class="stat-label">及格率</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ stats.avgScore }}</div><div class="stat-label">平均分</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ stats.maxScore }}</div><div class="stat-label">最高分</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ stats.minScore }}</div><div class="stat-label">最低分</div></div></el-col>
        </el-row>
      </el-card>

      <!-- 教师整体成绩统计面板（admin / leader 可见） -->
      <el-card v-if="isAdmin || isLeader" shadow="never" style="margin-bottom: 16px; background: #ecf5ff">
        <div style="font-weight: bold; margin-bottom: 8px; color: #409eff">教师整体成绩统计（所有教学班汇总）</div>
        <el-form :inline="true" :model="teacherStatsForm" size="small">
          <el-form-item label="选择教师">
            <el-select v-model="teacherStatsForm.teacherId" placeholder="选择教师" style="width: 240px" filterable>
              <el-option v-for="t in teacherOptions" :key="t.id" :label="`${t.realName}（${t.teacherNo}）`" :value="t.id" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="loadTeacherStats">统计</el-button>
          </el-form-item>
        </el-form>
        <el-row v-if="teacherStats" :gutter="16" style="margin-top: 8px">
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ teacherStats.totalCount }}</div><div class="stat-label">总人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box pass"><div class="stat-num">{{ teacherStats.passCount }}</div><div class="stat-label">及格人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box fail"><div class="stat-num">{{ teacherStats.failCount }}</div><div class="stat-label">不及格人数</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ teacherStats.passRate }}%</div><div class="stat-label">及格率</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ teacherStats.avgScore }}</div><div class="stat-label">平均分</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ teacherStats.maxScore }}</div><div class="stat-label">最高分</div></div></el-col>
          <el-col :span="3"><div class="stat-box"><div class="stat-num">{{ teacherStats.minScore }}</div><div class="stat-label">最低分</div></div></el-col>
        </el-row>
      </el-card>

      <!-- 成绩表格 -->
      <el-table :data="list" border @sort-change="handleSortChange">
        <el-table-column prop="stuId" label="学号" width="120" v-if="!isStudent" sortable="custom" />
        <el-table-column prop="studentName" label="学生姓名" width="110" v-if="!isStudent" />
        <el-table-column prop="className" label="班级" width="120" v-if="!isStudent" />
        <el-table-column prop="courseCode" label="课程编号" width="110" />
        <el-table-column prop="courseName" label="课程名称" min-width="130" />
        <el-table-column prop="teacherName" label="授课教师" width="110" v-if="isStudent" />
        <el-table-column prop="semester" label="学期" width="130" />
        <el-table-column prop="usualScore" label="平时成绩" width="100" sortable="custom" />
        <el-table-column prop="examScore" label="考试成绩" width="100" sortable="custom" />
        <el-table-column prop="totalScore" label="总评成绩" width="100" sortable="custom">
          <template #default="{ row }">
            <span :class="{ 'score-pass': row.totalScore >= 60, 'score-fail': row.totalScore < 60 }">{{ row.totalScore }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="gradeLevel" label="等级" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.gradeLevel" :type="gradeTagType(row.gradeLevel)" size="small">{{ row.gradeLevel }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" min-width="120" show-overflow-tooltip />
        <!-- 操作列：教师/admin 可修改成绩 -->
        <el-table-column label="操作" width="100" fixed="right" v-if="!isStudent">
          <template #default="{ row }">
            <el-button type="primary" size="small" link @click="handleEdit(row)">修改</el-button>
          </template>
        </el-table-column>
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

    <!-- 修改成绩对话框 -->
    <el-dialog v-model="editVisible" title="修改学生成绩" width="500px" @open="onDialogOpen">
      <el-form ref="editFormRef" :model="editForm" :rules="editRules" label-width="100px">
        <el-form-item label="学生姓名">
          <span>{{ editForm.studentName }}</span>
        </el-form-item>
        <el-form-item label="课程名称">
          <span>{{ editForm.courseName }}</span>
        </el-form-item>
        <el-form-item label="平时成绩" prop="usualScore">
          <el-input-number v-model="editForm.usualScore" :min="0" :max="100" :precision="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="考试成绩" prop="examScore">
          <el-input-number v-model="editForm.examScore" :min="0" :max="100" :precision="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="总评成绩" prop="totalScore">
          <el-input-number v-model="editForm.totalScore" :min="0" :max="100" :precision="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="等级">
          <el-tag :type="gradeTagType(currentGrade)" size="small">{{ currentGrade || '自动计算' }}</el-tag>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="editForm.remark" type="textarea" :rows="3" placeholder="请输入备注（选填）" maxlength="200" show-word-limit />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editVisible = false">取消</el-button>
        <el-button type="primary" :loading="editLoading" @click="submitEdit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { getScoreList, updateScore, getScoreStats, getTeacherScoreStats } from '@/api/score'
import { getCourseList } from '@/api/course'
import { getTeacherList } from '@/api/teacher'

const list = ref<any[]>([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

// 搜索表单
const searchForm = ref({ courseName: '', courseCode: '', className: '', studentName: '', stuId: '' })
// 排序参数
const sortBy = ref('')
const order = ref('')

// 获取当前用户角色
const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
const roles: string[] = userInfo.roles || []
const isStudent = computed(() => roles.includes('student'))
const isLeader = computed(() => roles.includes('leader'))
const isAdmin = computed(() => roles.includes('admin'))

const loadList = async () => {
  try {
    const params: any = { ...searchForm.value }
    if (sortBy.value) params.sortBy = sortBy.value
    if (order.value) params.order = order.value
    const res: any = await getScoreList(pageNum.value, pageSize.value, params)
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

// 搜索
const handleSearch = () => {
  pageNum.value = 1
  loadList()
}

// 重置
const handleReset = () => {
  searchForm.value = { courseName: '', courseCode: '', className: '', studentName: '', stuId: '' }
  sortBy.value = ''
  order.value = ''
  pageNum.value = 1
  loadList()
}

// 排序
const handleSortChange = ({ prop, order: sortOrder }: any) => {
  if (sortOrder) {
    sortBy.value = prop
    order.value = sortOrder === 'ascending' ? 'asc' : 'desc'
  } else {
    sortBy.value = ''
    order.value = ''
  }
  loadList()
}

// 等级对应的 tag 颜色
const gradeTagType = (grade: string) => {
  const map: Record<string, string> = { A: 'success', B: '', C: 'warning', D: 'info', F: 'danger' }
  return map[grade] || 'info'
}

// ========== 修改成绩 ==========
const editVisible = ref(false)
const editLoading = ref(false)
const editFormRef = ref()
const editForm = ref<any>({})
const editRules = {
  totalScore: [{ required: true, message: '请输入总评成绩', trigger: 'blur' }]
}

// 根据总评成绩实时计算等级
const currentGrade = computed(() => {
  if (editForm.value.totalScore === null || editForm.value.totalScore === undefined) return ''
  const s = Number(editForm.value.totalScore)
  if (s >= 90) return 'A'
  if (s >= 80) return 'B'
  if (s >= 70) return 'C'
  if (s >= 60) return 'D'
  return 'F'
})

const handleEdit = (row: any) => {
  editForm.value = { ...row }
  editVisible.value = true
}

const onDialogOpen = () => {
  editFormRef.value?.clearValidate()
}

const submitEdit = async () => {
  await editFormRef.value.validate()
  editLoading.value = true
  try {
    const res: any = await updateScore({
      id: editForm.value.id,
      usualScore: editForm.value.usualScore,
      examScore: editForm.value.examScore,
      totalScore: editForm.value.totalScore,
      remark: editForm.value.remark
    })
    if (res.success) {
      ElMessage.success(res.message || '修改成功')
      editVisible.value = false
      loadList()
    } else {
      ElMessage.error(res.message || '修改失败')
    }
  } catch (e) {
    // 拦截器处理
  } finally {
    editLoading.value = false
  }
}

// ========== 成绩统计 ==========
const courseOptions = ref<any[]>([])
const classOptions = ref<string[]>([])
const statsForm = ref({ courseId: null as number | null, className: '' })
const stats = ref<any>(null)

// 加载课程下拉（教师只看到自己教的课）
const loadCourseOptions = async () => {
  try {
    const res: any = await getCourseList(1, 1000)
    courseOptions.value = res.records || []
  } catch (e) { /* ignore */ }
}

// 监听当前列表中的班级，填充班级下拉
watch(list, (rows) => {
  const set = new Set<string>()
  rows.forEach(r => { if (r.className) set.add(r.className) })
  classOptions.value = Array.from(set)
}, { immediate: true })

const loadStats = async () => {
  if (!statsForm.value.courseId || !statsForm.value.className) {
    ElMessage.warning('请选择课程和班级')
    return
  }
  try {
    const res: any = await getScoreStats(statsForm.value.courseId, statsForm.value.className)
    stats.value = res
  } catch (e) { /* ignore */ }
}

// ========== 教师整体成绩统计（admin / leader） ==========
const teacherOptions = ref<any[]>([])
const teacherStatsForm = ref({ teacherId: null as number | null })
const teacherStats = ref<any>(null)

// 加载教师下拉（leader 只看到本院系教师）
const loadTeacherOptions = async () => {
  try {
    const res: any = await getTeacherList(1, 1000)
    teacherOptions.value = res.records || []
  } catch (e) { /* ignore */ }
}

const loadTeacherStats = async () => {
  if (!teacherStatsForm.value.teacherId) {
    ElMessage.warning('请选择教师')
    return
  }
  try {
    const res: any = await getTeacherScoreStats(teacherStatsForm.value.teacherId)
    if (res && res.error) {
      ElMessage.error(res.error)
      teacherStats.value = null
      return
    }
    teacherStats.value = res
  } catch (e) { /* ignore */ }
}

onMounted(() => {
  loadList()
  if (!isStudent.value) loadCourseOptions()
  if (isAdmin.value || isLeader.value) loadTeacherOptions()
})
</script>

<style scoped>
.score-list {
  padding: 16px;
}
.score-pass {
  color: #67c23a;
  font-weight: bold;
}
.score-fail {
  color: #f56c6c;
  font-weight: bold;
}
.stat-box {
  text-align: center;
  padding: 12px 0;
  background: #fff;
  border-radius: 6px;
}
.stat-box.pass { background: #f0f9eb; }
.stat-box.fail { background: #fef0f0; }
.stat-num {
  font-size: 22px;
  font-weight: bold;
  color: #303133;
}
.stat-label {
  font-size: 13px;
  color: #909399;
  margin-top: 4px;
}
</style>
