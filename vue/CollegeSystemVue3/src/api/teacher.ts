import request from '@/utils/request'

// 分页查询教师列表，支持按姓名、工号搜索
export const getTeacherList = (pageNum = 1, pageSize = 10, realName = '', teacherNo = '') => {
  return request.get('/school/teacher/list', { params: { pageNum, pageSize, realName, teacherNo } })
}

// 根据ID查询教师
export const getTeacherById = (id: number) => {
  return request.get(`/school/teacher/${id}`)
}

// 新增教师
export const addTeacher = (data: any) => {
  return request.post('/school/teacher', data)
}

// 修改教师
export const updateTeacher = (data: any) => {
  return request.put('/school/teacher', data)
}

// 删除教师
export const deleteTeacher = (id: number) => {
  return request.delete(`/school/teacher/${id}`)
}
