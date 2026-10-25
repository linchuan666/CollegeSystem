import request from '@/utils/request'

// 分页查询课程列表（后端根据当前登录角色自动过滤：学生看自己选课，教师看自己教课）
// params 支持：courseName、courseCode、teacherName
export const getCourseList = (pageNum = 1, pageSize = 10, params = {}) => {
  return request.get('/school/course/list', {
    params: {
      pageNum,
      pageSize,
      ...params
    }
  })
}
