<template>
  <div class="student-list">
    <!-- 搜索框 -->
    <el-form :inline="true" :model="searchForm" style="margin-bottom: 12px">
      <el-form-item label="姓名">
        <el-input v-model="searchForm.realName" placeholder="请输入姓名" clearable />
      </el-form-item>
      <el-form-item label="学号">
        <el-input v-model="searchForm.stuId" placeholder="请输入学号" clearable />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
        <el-button @click="handleReset">重置</el-button>
      </el-form-item>
    </el-form>

    <div style="margin-bottom: 12px">
      <el-button type="primary" @click="handleAdd" v-if="canEdit">新增学生</el-button>
      <el-button @click="loadList">刷新</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="stuId" label="学号" width="140" />
      <el-table-column prop="realName" label="姓名" width="100" />
      <el-table-column prop="deptName" label="院系" width="160" />
      <el-table-column prop="className" label="班级" width="140" />
      <el-table-column prop="gender" label="性别" width="80" />
      <el-table-column prop="birthday" label="生日" width="120" />
      <el-table-column prop="address" label="住址" />
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)" v-if="canEdit">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row.id)" v-if="isAdmin">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页组件 -->
    <el-pagination
      v-model:current-page="pageNum"
      v-model:page-size="pageSize"
      :page-sizes="[10, 20, 50, 100]"
      :total="total"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="loadList"
      @current-change="loadList"
      style="margin-top: 16px; justify-content: flex-end"
    />

    <!-- 新增/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="学号">
          <el-input v-model="form.stuId" />
        </el-form-item>
        <el-form-item label="班级">
          <el-input v-model="form.className" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.gender">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="生日">
          <el-date-picker v-model="form.birthday" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="住址">
          <el-input v-model="form.address" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStudentList, addStudent, updateStudent, deleteStudent } from '@/api/student'

const list = ref<any[]>([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const form = ref<any>({})
// 搜索表单
const searchForm = ref({ realName: '', stuId: '' })

// 获取当前用户角色
const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
const roles: string[] = userInfo.roles || []
const isAdmin = computed(() => roles.includes('admin'))
const canEdit = computed(() => roles.includes('admin') || roles.includes('teacher') || roles.includes('leader'))

onMounted(() => {
  loadList()
})

const loadList = async () => {
  try {
    const res: any = await getStudentList(pageNum.value, pageSize.value, searchForm.value.realName, searchForm.value.stuId)
    list.value = res.records || []
    total.value = res.total || 0
  } catch (e) {
    // 错误由拦截器处理
  }
}

// 搜索：重置到第1页并查询
const handleSearch = () => {
  pageNum.value = 1
  loadList()
}

// 重置搜索条件
const handleReset = () => {
  searchForm.value = { realName: '', stuId: '' }
  pageNum.value = 1
  loadList()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增学生'
  form.value = { stuId: '', className: '', gender: '男', birthday: '', address: '' }
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  isEdit.value = true
  dialogTitle.value = '编辑学生'
  form.value = { ...row }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  try {
    if (isEdit.value) {
      await updateStudent(form.value)
      ElMessage.success('修改成功')
    } else {
      await addStudent(form.value)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadList()
  } catch (e) {
    // 错误由拦截器处理
  }
}

const handleDelete = async (id: number) => {
  await ElMessageBox.confirm('确定删除该学生吗？', '提示', { type: 'warning' })
  const res: any = await deleteStudent(id)
  ElMessage.success(res)
  loadList()
}
</script>
