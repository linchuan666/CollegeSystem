import request from '@/utils/request'

// 分页查询学生列表，支持按姓名、学号搜索
export const getStudentList = (pageNum = 1, pageSize = 10, realName = '', stuId = '') => {
  return request.get('/school/student/list', { params: { pageNum, pageSize, realName, stuId } })
}

// 根据ID查询学生
export const getStudentById = (id: number) => {
  return request.get(`/school/student/${id}`)
}

// 新增学生
export const addStudent = (data: any) => {
  return request.post('/school/student', data)
}

// 修改学生
export const updateStudent = (data: any) => {
  return request.put('/school/student', data)
}

// 删除学生
export const deleteStudent = (id: number) => {
  return request.delete(`/school/student/${id}`)
}
