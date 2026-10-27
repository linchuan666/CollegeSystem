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
  (response) => {
    const res = response.data
    // 后端统一返回 Result<T>：code === 200 表示成功，直接返回业务数据 data
    if (res && res.code === 200) {
      return res.data
    }
    // 业务失败（code !== 200）：统一弹错并中断
    ElMessage.error(res?.message || '操作失败')
    return Promise.reject(new Error(res?.message || '操作失败'))
  },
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
