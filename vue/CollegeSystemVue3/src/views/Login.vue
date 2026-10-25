<template>
  <div class="login-page">
    <!-- 背景装饰圆 -->
    <div class="bg-circle circle-1"></div>
    <div class="bg-circle circle-2"></div>

    <div class="login-card">
      <!-- Logo 区域 -->
      <div class="login-header">
        <div class="logo-icon">
          <svg viewBox="0 0 64 64" width="48" height="48">
            <path d="M32 14 L54 24 L32 34 L10 24 Z" fill="#ffffff" />
            <path d="M20 27 V36 C20 40 26 43 32 43 C38 43 44 40 44 36 V27" fill="none" stroke="#ffffff" stroke-width="3" stroke-linecap="round" />
            <circle cx="50" cy="22" r="2.5" fill="#fbbf24" />
            <line x1="50" y1="22" x2="50" y2="30" stroke="#fbbf24" stroke-width="2" stroke-linecap="round" />
          </svg>
        </div>
        <h1 class="login-title">教务管理系统</h1>
        <p class="login-subtitle">College Management System</p>
      </div>

      <!-- 表单区域 -->
      <el-form :model="form" class="login-form" @keyup.enter="handleLogin">
        <el-form-item>
          <el-input
            v-model="form.username"
            placeholder="请输入用户名"
            size="large"
            :prefix-icon="User"
          />
        </el-form-item>
        <el-form-item>
          <el-input
            v-model="form.password"
            type="password"
            show-password
            placeholder="请输入密码"
            size="large"
            :prefix-icon="Lock"
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            class="login-btn"
            size="large"
            :loading="loading"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
        </el-form-item>
      </el-form>

      <!-- 底部提示 -->
      <div class="login-tip">
        <span>管理员 / 教师 / 学生 统一登录入口</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { login } from '@/api/auth'

const router = useRouter()
const form = reactive({ username: '', password: '' })
const loading = ref(false)

const handleLogin = async () => {
  if (!form.username) {
    ElMessage.warning('请输入用户名')
    return
  }
  if (!form.password) {
    ElMessage.warning('请输入密码')
    return
  }
  loading.value = true
  try {
    const res: any = await login(form)
    if (res.code === 200) {
      localStorage.setItem('token', res.data.token)
      localStorage.setItem('userInfo', JSON.stringify(res.data))
      ElMessage.success('登录成功')
      router.push('/home')
    } else {
      ElMessage.error(res.message)
    }
  } catch (e) {
    // 错误已由响应拦截器处理
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  position: relative;
  overflow: hidden;
}

/* 背景装饰圆 */
.bg-circle {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
}
.circle-1 {
  width: 500px;
  height: 500px;
  top: -150px;
  left: -150px;
}
.circle-2 {
  width: 600px;
  height: 600px;
  bottom: -200px;
  right: -200px;
}

/* 登录卡片 */
.login-card {
  width: 420px;
  background: #ffffff;
  border-radius: 20px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.25);
  padding: 48px 40px 36px;
  position: relative;
  z-index: 1;
}

/* 头部 Logo */
.login-header {
  text-align: center;
  margin-bottom: 36px;
}
.logo-icon {
  width: 72px;
  height: 72px;
  margin: 0 auto 16px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 8px 20px rgba(102, 126, 234, 0.4);
}
.login-title {
  font-size: 26px;
  font-weight: 700;
  color: #1f2937;
  margin: 0 0 6px 0;
  letter-spacing: 2px;
}
.login-subtitle {
  font-size: 13px;
  color: #9ca3af;
  margin: 0;
  letter-spacing: 1px;
}

/* 表单 */
.login-form {
  margin-bottom: 8px;
}
.login-form :deep(.el-input__wrapper) {
  border-radius: 10px;
  padding: 4px 12px;
}
.login-form :deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.25);
}

/* 登录按钮 */
.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  letter-spacing: 4px;
  border-radius: 10px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
}
.login-btn:hover {
  opacity: 0.92;
}

/* 底部提示 */
.login-tip {
  text-align: center;
  font-size: 12px;
  color: #9ca3af;
  padding-top: 12px;
  border-top: 1px solid #f3f4f6;
}
</style>
