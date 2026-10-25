import request from '@/utils/request'

// 登录
export const login = (data: { username: string; password: string }) => {
  return request.post('/auth/login', data)
}

// 登出
export const logout = () => {
  return request.post('/auth/logout')
}
