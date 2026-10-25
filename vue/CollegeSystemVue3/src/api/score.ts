import request from '@/utils/request'

// 分页查询成绩列表（后端根据当前登录角色自动过滤：学生看自己成绩，教师看自己教课成绩）
// params 支持：courseName、courseCode、studentName、stuId、className、sortBy、order
export const getScoreList = (pageNum = 1, pageSize = 10, params = {}) => {
  return request.get('/school/score/list', {
    params: {
      pageNum,
      pageSize,
      ...params
    }
  })
}

// 修改学生成绩（教师改分+备注，后端自动计算等级）
// data: { id, usualScore, examScore, totalScore, remark }
export const updateScore = (data: any) => {
  return request.put('/school/score', data)
}

// 按课程+班级统计成绩分布（及格人数、不及格人数、及格率、平均分等）
export const getScoreStats = (courseId: number, className: string) => {
  return request.get('/school/score/stats', {
    params: { courseId, className }
  })
}

// 按教师统计其所有教学班的整体成绩分布（总人数、及格人数、及格率、平均分等）
// 数据权限：admin可查任意教师；leader只能查本院系教师；teacher只能查自己
export const getTeacherScoreStats = (teacherId: number) => {
  return request.get('/school/score/teacher-stats', {
    params: { teacherId }
  })
}
