import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'

// 创建 axios 实例
const request = axios.create({
  baseURL: '/api',       // 所有请求自动加 /api 前缀
  timeout: 10000,        // 10秒超时
})

// ========== 请求拦截器：自动加 token ==========
request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      // 在请求头加上 Authorization
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

// ========== 响应拦截器：统一处理错误 ==========
request.interceptors.response.use(
  (response) => response.data,   // 直接返回 data，省去每次写 .data
  (error) => {
    const status = error.response?.status
    switch (status) {
      case 401:
        ElMessage.error('登录已过期，请重新登录')
        localStorage.removeItem('token')
        router.push('/login')
        break
      case 403:
        ElMessage.error('没有权限访问')
        break
      default:
        ElMessage.error(error.response?.data?.message || '请求失败')
    }
    return Promise.reject(error)
  }
)

export default request
