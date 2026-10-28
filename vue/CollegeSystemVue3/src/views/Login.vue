<template>
  <div id="login-page">
    <!-- 左侧面板：动画角色 -->
    <div class="left-panel">
      <div class="logo">
        <svg viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="2">
          <path d="M12 2L15 9H9L12 2Z" />
          <path d="M12 22L9 15H15L12 22Z" />
          <path d="M2 12L9 9V15L2 12Z" />
          <path d="M22 12L15 15V9L22 12Z" />
        </svg>
        <span>教务管理系统</span>
      </div>

      <div class="characters-wrapper">
        <div class="characters-scene" id="characters-scene">
          <!-- 紫色角色 -->
          <div class="character char-purple" id="char-purple">
            <div class="eyes" id="purple-eyes" style="left:45px;top:40px;gap:28px;">
              <div class="eyeball" id="purple-eye-l" style="width:18px;height:18px;">
                <div class="pupil" id="purple-pupil-l" style="width:7px;height:7px;"></div>
              </div>
              <div class="eyeball" id="purple-eye-r" style="width:18px;height:18px;">
                <div class="pupil" id="purple-pupil-r" style="width:7px;height:7px;"></div>
              </div>
            </div>
          </div>
          <!-- 黑色角色 -->
          <div class="character char-black" id="char-black">
            <div class="eyes" id="black-eyes" style="left:26px;top:32px;gap:20px;">
              <div class="eyeball" id="black-eye-l" style="width:16px;height:16px;">
                <div class="pupil" id="black-pupil-l" style="width:6px;height:6px;"></div>
              </div>
              <div class="eyeball" id="black-eye-r" style="width:16px;height:16px;">
                <div class="pupil" id="black-pupil-r" style="width:6px;height:6px;"></div>
              </div>
            </div>
          </div>
          <!-- 橙色角色 -->
          <div class="character char-orange" id="char-orange">
            <div class="eyes" id="orange-eyes" style="left:82px;top:90px;gap:28px;">
              <div class="bare-pupil" id="orange-pupil-l"></div>
              <div class="bare-pupil" id="orange-pupil-r"></div>
            </div>
            <div class="orange-mouth" id="orange-mouth" style="left:90px;top:120px;"></div>
          </div>
          <!-- 黄色角色 -->
          <div class="character char-yellow" id="char-yellow">
            <div class="eyes" id="yellow-eyes" style="left:52px;top:40px;gap:20px;">
              <div class="bare-pupil" id="yellow-pupil-l"></div>
              <div class="bare-pupil" id="yellow-pupil-r"></div>
            </div>
            <div class="yellow-mouth" id="yellow-mouth" style="left:40px;top:88px;"></div>
          </div>
        </div>
      </div>

    </div>

    <!-- 右侧面板：登录表单 -->
    <div class="right-panel">
      <div class="form-container">
        <div class="sparkle-icon">
          <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
            <path d="M12 2L13.5 9H10.5L12 2Z" fill="#1a1a2e" />
            <path d="M12 22L10.5 15H13.5L12 22Z" fill="#1a1a2e" />
            <path d="M2 12L9 10.5V13.5L2 12Z" fill="#1a1a2e" />
            <path d="M22 12L15 13.5V10.5L22 12Z" fill="#1a1a2e" />
          </svg>
        </div>
        <div class="form-header">
          <h1>教务管理系统</h1>
          <p>欢迎登录，请输入账号密码</p>
        </div>

        <form @submit.prevent="handleLogin">
          <div class="form-group">
            <label id="username-label" for="username">用户名</label>
            <div class="input-wrapper">
              <input
                id="username"
                v-model="form.username"
                type="text"
                placeholder="请输入用户名"
                autocomplete="off"
                @focus="onUsernameFocus"
                @blur="onUsernameBlur"
                @input="updateCharacters"
              />
            </div>
          </div>

          <div class="form-group">
            <label id="password-label" for="password">密码</label>
            <div class="input-wrapper">
              <input
                id="password"
                v-model="form.password"
                :type="passwordVisible ? 'text' : 'password'"
                placeholder="请输入密码"
                @focus="onPasswordFocus"
                @blur="onPasswordBlur"
                @input="updateCharacters"
              />
              <button type="button" class="toggle-password" @click="togglePassword">
                <svg v-show="!passwordVisible" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                  <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
                  <circle cx="12" cy="12" r="3"></circle>
                </svg>
                <svg v-show="passwordVisible" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                  <path d="M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19m-6.72-1.07a3 3 0 1 1-4.24-4.24"></path>
                  <line x1="1" y1="1" x2="23" y2="23"></line>
                </svg>
              </button>
            </div>
          </div>

          <div class="form-options">
            <label class="remember-me">
              <input type="checkbox" /> 记住我
            </label>
          </div>

          <div class="error-msg" v-show="showError">{{ errorMsg }}</div>

          <button type="submit" class="btn-login" :disabled="loading">
            <span class="btn-text">{{ loading ? '登录中...' : '登 录' }}</span>
            <div class="btn-hover-content">
              <span>{{ loading ? '登录中...' : '登 录' }}</span>
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                <line x1="5" y1="12" x2="19" y2="12" />
                <polyline points="12 5 19 12 12 19" />
              </svg>
            </div>
          </button>
        </form>

        <div class="login-tip">管理员 / 教师 / 学生 统一登录入口</div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, onBeforeUnmount, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '@/api/auth'

const router = useRouter()
const form = reactive({ username: '', password: '' })
const loading = ref(false)
const passwordVisible = ref(false)
const errorMsg = ref('')
const showError = ref(false)

// ---- 动画状态（直接操作 DOM，无需 Vue 响应式） ----
let mouseX = 0
let mouseY = 0
let isTyping = false
let isLookingAtEachOther = false
let isPurpleBlinking = false
let isBlackBlinking = false
let isPurplePeeking = false
let isLoginError = false
let isPasswordFocused = false
let typingTimer: number | undefined
let errorRecoverTimer: number | undefined
let disposed = false

const $ = (id: string) => document.getElementById(id) as HTMLElement
const $input = (id: string) => document.getElementById(id) as HTMLInputElement

function calcPosition(el: HTMLElement) {
  const rect = el.getBoundingClientRect()
  const cx = rect.left + rect.width / 2
  const cy = rect.top + rect.height / 3
  const dx = mouseX - cx
  const dy = mouseY - cy
  const faceX = Math.max(-15, Math.min(15, dx / 20))
  const faceY = Math.max(-10, Math.min(10, dy / 30))
  const bodySkew = Math.max(-6, Math.min(6, -dx / 120))
  return { faceX, faceY, bodySkew }
}

function calcPupilOffset(el: HTMLElement, maxDist: number) {
  const rect = el.getBoundingClientRect()
  const cx = rect.left + rect.width / 2
  const cy = rect.top + rect.height / 2
  const dx = mouseX - cx
  const dy = mouseY - cy
  const dist = Math.min(Math.sqrt(dx * dx + dy * dy), maxDist)
  const angle = Math.atan2(dy, dx)
  return { x: Math.cos(angle) * dist, y: Math.sin(angle) * dist }
}

function updateCharacters() {
  if (disposed) return
  const purple = $('char-purple')
  const black = $('char-black')
  const orange = $('char-orange')
  const yellow = $('char-yellow')

  const purplePos = calcPosition(purple)
  const blackPos = calcPosition(black)
  const orangePos = calcPosition(orange)
  const yellowPos = calcPosition(yellow)

  const pwdLen = form.password.length
  const isShowingPwd = pwdLen > 0 && passwordVisible.value
  const isLookingAway = isPasswordFocused && !passwordVisible.value

  // ---- 紫色身体 ----
  if (isShowingPwd) {
    purple.style.transform = 'skewX(0deg)'
    purple.style.height = '370px'
  } else if (isLookingAway) {
    purple.style.transform = 'skewX(-14deg) translateX(-20px)'
    purple.style.height = '410px'
  } else if (isTyping) {
    purple.style.transform = `skewX(${(purplePos.bodySkew || 0) - 12}deg) translateX(40px)`
    purple.style.height = '410px'
  } else {
    purple.style.transform = `skewX(${purplePos.bodySkew}deg)`
    purple.style.height = '370px'
  }

  // 紫色眼睛
  const purpleEyes = $('purple-eyes')
  const purpleEyeL = $('purple-eye-l')
  const purpleEyeR = $('purple-eye-r')
  const purplePupilL = $('purple-pupil-l')
  const purplePupilR = $('purple-pupil-r')

  purpleEyeL.style.height = isPurpleBlinking ? '2px' : '18px'
  purpleEyeR.style.height = isPurpleBlinking ? '2px' : '18px'

  if (isLoginError) {
    purpleEyes.style.left = '30px'
    purpleEyes.style.top = '55px'
    purplePupilL.style.transform = 'translate(-3px, 4px)'
    purplePupilR.style.transform = 'translate(-3px, 4px)'
  } else if (isLookingAway) {
    purpleEyes.style.left = '20px'
    purpleEyes.style.top = '25px'
    purplePupilL.style.transform = 'translate(-5px, -5px)'
    purplePupilR.style.transform = 'translate(-5px, -5px)'
  } else if (isShowingPwd) {
    purpleEyes.style.left = '20px'
    purpleEyes.style.top = '35px'
    const px = isPurplePeeking ? 4 : -4
    const py = isPurplePeeking ? 5 : -4
    purplePupilL.style.transform = `translate(${px}px, ${py}px)`
    purplePupilR.style.transform = `translate(${px}px, ${py}px)`
  } else if (isLookingAtEachOther) {
    purpleEyes.style.left = '55px'
    purpleEyes.style.top = '65px'
    purplePupilL.style.transform = 'translate(3px, 4px)'
    purplePupilR.style.transform = 'translate(3px, 4px)'
  } else {
    purpleEyes.style.left = (45 + purplePos.faceX) + 'px'
    purpleEyes.style.top = (40 + purplePos.faceY) + 'px'
    const po = calcPupilOffset(purpleEyeL, 5)
    purplePupilL.style.transform = `translate(${po.x}px, ${po.y}px)`
    purplePupilR.style.transform = `translate(${po.x}px, ${po.y}px)`
  }

  // ---- 黑色身体 ----
  if (isShowingPwd) {
    black.style.transform = 'skewX(0deg)'
  } else if (isLookingAway) {
    black.style.transform = 'skewX(12deg) translateX(-10px)'
  } else if (isLookingAtEachOther) {
    black.style.transform = `skewX(${(blackPos.bodySkew || 0) * 1.5 + 10}deg) translateX(20px)`
  } else if (isTyping) {
    black.style.transform = `skewX(${(blackPos.bodySkew || 0) * 1.5}deg)`
  } else {
    black.style.transform = `skewX(${blackPos.bodySkew}deg)`
  }

  // 黑色眼睛
  const blackEyes = $('black-eyes')
  const blackEyeL = $('black-eye-l')
  const blackEyeR = $('black-eye-r')
  const blackPupilL = $('black-pupil-l')
  const blackPupilR = $('black-pupil-r')

  blackEyeL.style.height = isBlackBlinking ? '2px' : '16px'
  blackEyeR.style.height = isBlackBlinking ? '2px' : '16px'

  if (isLoginError) {
    blackEyes.style.left = '15px'
    blackEyes.style.top = '40px'
    blackPupilL.style.transform = 'translate(-3px, 4px)'
    blackPupilR.style.transform = 'translate(-3px, 4px)'
  } else if (isLookingAway) {
    blackEyes.style.left = '10px'
    blackEyes.style.top = '20px'
    blackPupilL.style.transform = 'translate(-4px, -5px)'
    blackPupilR.style.transform = 'translate(-4px, -5px)'
  } else if (isShowingPwd) {
    blackEyes.style.left = '10px'
    blackEyes.style.top = '28px'
    blackPupilL.style.transform = 'translate(-4px, -4px)'
    blackPupilR.style.transform = 'translate(-4px, -4px)'
  } else if (isLookingAtEachOther) {
    blackEyes.style.left = '32px'
    blackEyes.style.top = '12px'
    blackPupilL.style.transform = 'translate(0px, -4px)'
    blackPupilR.style.transform = 'translate(0px, -4px)'
  } else {
    blackEyes.style.left = (26 + blackPos.faceX) + 'px'
    blackEyes.style.top = (32 + blackPos.faceY) + 'px'
    const bo = calcPupilOffset(blackEyeL, 4)
    blackPupilL.style.transform = `translate(${bo.x}px, ${bo.y}px)`
    blackPupilR.style.transform = `translate(${bo.x}px, ${bo.y}px)`
  }

  // ---- 橙色身体 ----
  const orangeMouth = $('orange-mouth')
  if (isLoginError) {
    orangeMouth.style.left = (80 + orangePos.faceX) + 'px'
    orangeMouth.style.top = '130px'
  }
  if (isShowingPwd) {
    orange.style.transform = 'skewX(0deg)'
  } else {
    orange.style.transform = `skewX(${orangePos.bodySkew}deg)`
  }

  // 橙色眼睛
  const orangeEyes = $('orange-eyes')
  const orangePupilL = $('orange-pupil-l')
  const orangePupilR = $('orange-pupil-r')

  if (isLoginError) {
    orangeEyes.style.left = '60px'
    orangeEyes.style.top = '95px'
    orangePupilL.style.transform = 'translate(-3px, 4px)'
    orangePupilR.style.transform = 'translate(-3px, 4px)'
  } else if (isLookingAway) {
    orangeEyes.style.left = '50px'
    orangeEyes.style.top = '75px'
    orangePupilL.style.transform = 'translate(-5px, -5px)'
    orangePupilR.style.transform = 'translate(-5px, -5px)'
  } else if (isShowingPwd) {
    orangeEyes.style.left = '50px'
    orangeEyes.style.top = '85px'
    orangePupilL.style.transform = 'translate(-5px, -4px)'
    orangePupilR.style.transform = 'translate(-5px, -4px)'
  } else {
    orangeEyes.style.left = (82 + orangePos.faceX) + 'px'
    orangeEyes.style.top = (90 + orangePos.faceY) + 'px'
    const oo = calcPupilOffset(orangePupilL, 5)
    orangePupilL.style.transform = `translate(${oo.x}px, ${oo.y}px)`
    orangePupilR.style.transform = `translate(${oo.x}px, ${oo.y}px)`
  }

  // ---- 黄色身体 ----
  if (isShowingPwd) {
    yellow.style.transform = 'skewX(0deg)'
  } else {
    yellow.style.transform = `skewX(${yellowPos.bodySkew}deg)`
  }

  // 黄色眼睛与嘴巴
  const yellowEyes = $('yellow-eyes')
  const yellowPupilL = $('yellow-pupil-l')
  const yellowPupilR = $('yellow-pupil-r')
  const yellowMouth = $('yellow-mouth')

  if (isLoginError) {
    yellowEyes.style.left = '35px'
    yellowEyes.style.top = '45px'
    yellowPupilL.style.transform = 'translate(-3px, 4px)'
    yellowPupilR.style.transform = 'translate(-3px, 4px)'
    yellowMouth.style.left = '30px'
    yellowMouth.style.top = '92px'
    yellowMouth.style.transform = 'rotate(-8deg)'
  } else if (isLookingAway) {
    yellowEyes.style.left = '20px'
    yellowEyes.style.top = '30px'
    yellowPupilL.style.transform = 'translate(-5px, -5px)'
    yellowPupilR.style.transform = 'translate(-5px, -5px)'
    yellowMouth.style.left = '15px'
    yellowMouth.style.top = '78px'
    yellowMouth.style.transform = 'rotate(0deg)'
  } else if (isShowingPwd) {
    yellowEyes.style.left = '20px'
    yellowEyes.style.top = '35px'
    yellowPupilL.style.transform = 'translate(-5px, -4px)'
    yellowPupilR.style.transform = 'translate(-5px, -4px)'
    yellowMouth.style.left = '10px'
    yellowMouth.style.top = '88px'
    yellowMouth.style.transform = 'rotate(0deg)'
  } else {
    yellowEyes.style.left = (52 + yellowPos.faceX) + 'px'
    yellowEyes.style.top = (40 + yellowPos.faceY) + 'px'
    const yo = calcPupilOffset(yellowPupilL, 5)
    yellowPupilL.style.transform = `translate(${yo.x}px, ${yo.y}px)`
    yellowPupilR.style.transform = `translate(${yo.x}px, ${yo.y}px)`
    yellowMouth.style.left = (40 + yellowPos.faceX) + 'px'
    yellowMouth.style.top = (88 + yellowPos.faceY) + 'px'
    yellowMouth.style.transform = 'rotate(0deg)'
  }
}

// 随机眨眼（紫色、黑色独立计时）
function scheduleBlinkPurple() {
  if (disposed) return
  setTimeout(() => {
    if (disposed) return
    isPurpleBlinking = true
    updateCharacters()
    setTimeout(() => {
      if (disposed) return
      isPurpleBlinking = false
      updateCharacters()
      scheduleBlinkPurple()
    }, 150)
  }, Math.random() * 4000 + 3000)
}

function scheduleBlinkBlack() {
  if (disposed) return
  setTimeout(() => {
    if (disposed) return
    isBlackBlinking = true
    updateCharacters()
    setTimeout(() => {
      if (disposed) return
      isBlackBlinking = false
      updateCharacters()
      scheduleBlinkBlack()
    }, 150)
  }, Math.random() * 4000 + 3000)
}

// 显示密码时，紫色角色周期性偷看
function schedulePeek() {
  if (disposed) return
  if (form.password.length > 0 && passwordVisible.value) {
    setTimeout(() => {
      if (disposed) return
      if (form.password.length > 0 && passwordVisible.value) {
        isPurplePeeking = true
        updateCharacters()
        setTimeout(() => {
          if (disposed) return
          isPurplePeeking = false
          updateCharacters()
          schedulePeek()
        }, 800)
      }
    }, Math.random() * 3000 + 2000)
  }
}

function setTyping(typing: boolean) {
  isTyping = typing
  if (typing) {
    isLookingAtEachOther = true
    if (typingTimer) clearTimeout(typingTimer)
    typingTimer = window.setTimeout(() => {
      isLookingAtEachOther = false
      updateCharacters()
    }, 800)
  } else {
    isLookingAtEachOther = false
  }
  updateCharacters()
}

// 登录失败摇头动画
const shakeIds = ['purple-eyes', 'black-eyes', 'orange-eyes', 'yellow-eyes', 'yellow-mouth', 'orange-mouth']

function triggerLoginError() {
  if (errorRecoverTimer) {
    clearTimeout(errorRecoverTimer)
    errorRecoverTimer = undefined
  }

  const shakeEls = shakeIds.map((id) => $(id))
  shakeEls.forEach((el) => el.classList.remove('shake-head'))
  // 强制回流以在连续点击时重新播放动画
  void document.body.offsetHeight

  isLoginError = true
  isPasswordFocused = false
  updateCharacters()

  $('orange-mouth').classList.add('visible')

  setTimeout(() => {
    shakeEls.forEach((el) => el.classList.add('shake-head'))
  }, 350)

  errorRecoverTimer = window.setTimeout(() => {
    isLoginError = false
    errorRecoverTimer = undefined
    $('orange-mouth').classList.remove('visible')
    shakeEls.forEach((el) => el.classList.remove('shake-head'))
    updateCharacters()
  }, 2500)
}

// ---- 表单交互 ----
function onUsernameFocus() {
  setTyping(true)
}
function onUsernameBlur() {
  setTyping(false)
}
function onPasswordFocus() {
  isPasswordFocused = true
  updateCharacters()
}
function onPasswordBlur() {
  isPasswordFocused = false
  updateCharacters()
}
function togglePassword() {
  passwordVisible.value = !passwordVisible.value
  updateCharacters()
  if (passwordVisible.value) schedulePeek()
}

// ---- 鼠标跟随 ----
function onMousemove(e: MouseEvent) {
  mouseX = e.clientX
  mouseY = e.clientY
  if (!isTyping && !isLoginError) updateCharacters()
}

onMounted(() => {
  document.addEventListener('mousemove', onMousemove)
  scheduleBlinkPurple()
  scheduleBlinkBlack()
  updateCharacters()
})

onBeforeUnmount(() => {
  disposed = true
  document.removeEventListener('mousemove', onMousemove)
  if (typingTimer) clearTimeout(typingTimer)
  if (errorRecoverTimer) clearTimeout(errorRecoverTimer)
})

// ---- 登录 ----
function setError(msg: string) {
  errorMsg.value = msg
  showError.value = true
}

const handleLogin = async () => {
  showError.value = false
  if (!form.username) {
    setError('请输入用户名')
    triggerLoginError()
    return
  }
  if (!form.password) {
    setError('请输入密码')
    triggerLoginError()
    return
  }
  loading.value = true
  try {
    const res: any = await login(form)
    localStorage.setItem('token', res.token)
    localStorage.setItem('userInfo', JSON.stringify(res))
    ElMessage.success('登录成功')
    router.push('/home')
  } catch (e) {
    setError('登录失败，请检查用户名或密码')
    triggerLoginError()
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
*,
*::before,
*::after {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

#login-page {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  display: grid;
  grid-template-columns: 1fr 1fr;
  min-height: 100vh;
  overflow: hidden;
}

/* ============ 左侧面板 ============ */
.left-panel {
  position: relative;
  display: flex;
  flex-direction: column;
  justify-content: center;
  background: linear-gradient(135deg, #d4d0dc 0%, #c8c4d0 50%, #bbb7c5 100%);
  padding: 40px 48px;
  overflow: hidden;
}

.left-panel .logo {
  position: absolute;
  top: 40px;
  left: 48px;
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 16px;
  font-weight: 600;
  color: #fff;
  z-index: 10;
}

.left-panel .logo svg {
  width: 28px;
  height: 28px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(8px);
  padding: 4px;
  border-radius: 6px;
}

.characters-wrapper {
  position: relative;
  z-index: 10;
  display: flex;
  align-items: flex-end;
  justify-content: center;
  height: 420px;
}

/* 装饰性模糊光圈 */
.left-panel::after {
  content: '';
  position: absolute;
  top: 20%;
  right: 15%;
  width: 260px;
  height: 260px;
  background: rgba(180, 170, 200, 0.25);
  border-radius: 50%;
  filter: blur(80px);
}

.left-panel::before {
  content: '';
  position: absolute;
  bottom: 15%;
  left: 10%;
  width: 350px;
  height: 350px;
  background: rgba(200, 195, 210, 0.2);
  border-radius: 50%;
  filter: blur(100px);
}

/* ============ 右侧面板 ============ */
.right-panel {
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  padding: 40px;
}

.form-container {
  width: 100%;
  max-width: 400px;
}

.sparkle-icon {
  display: flex;
  justify-content: center;
  margin-bottom: 24px;
}

.sparkle-icon svg {
  width: 32px;
  height: 32px;
}

.form-header {
  text-align: center;
  margin-bottom: 36px;
}

.form-header h1 {
  font-size: 28px;
  font-weight: 700;
  color: #1a1a2e;
  letter-spacing: -0.5px;
  margin-bottom: 6px;
}

.form-header p {
  font-size: 14px;
  color: #888;
}

/* 表单字段 */
.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  font-size: 13px;
  font-weight: 500;
  color: #333;
  margin-bottom: 8px;
}

.form-group .input-wrapper {
  position: relative;
}

.form-group input {
  width: 100%;
  height: 48px;
  border: none;
  border-bottom: 1.5px solid #e0e0e0;
  padding: 0 40px 0 0;
  font-size: 15px;
  font-family: inherit;
  color: #1a1a2e;
  background: transparent;
  outline: none;
  transition: border-color 0.3s;
}

.form-group input:focus {
  border-bottom-color: #5b21b6;
}

.form-group input::placeholder {
  color: #ccc;
}

.form-group input[type='password']:not(:placeholder-shown) {
  letter-spacing: 2px;
}

.form-group input.error {
  border-bottom-color: #dc2626;
}

.form-group label.error-label {
  color: #dc2626;
}

.toggle-password {
  position: absolute;
  right: 0;
  top: 50%;
  transform: translateY(-50%);
  background: none;
  border: none;
  cursor: pointer;
  color: #666;
  padding: 6px;
  transition: color 0.2s;
}

.toggle-password:hover {
  color: #333;
}

/* 记住我 & 忘记密码 */
.form-options {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
}

.remember-me {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #555;
  cursor: pointer;
}

.remember-me input[type='checkbox'] {
  width: 16px;
  height: 16px;
  accent-color: #5b21b6;
  cursor: pointer;
}

/* 登录按钮 */
.btn-login {
  position: relative;
  width: 100%;
  height: 50px;
  border-radius: 25px;
  border: 1.5px solid #1a1a2e;
  background: #1a1a2e;
  color: #fff;
  font-size: 15px;
  font-weight: 600;
  font-family: inherit;
  cursor: pointer;
  overflow: hidden;
  margin-bottom: 14px;
  transition: all 0.3s;
}

.btn-login:disabled {
  cursor: not-allowed;
  opacity: 0.7;
}

.btn-login .btn-text {
  display: inline-block;
  transition: all 0.3s;
}

.btn-login .btn-hover-content {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  background: #5b21b6;
  color: #fff;
  opacity: 0;
  transition: all 0.3s;
  border-radius: 25px;
}

.btn-login:hover .btn-text {
  transform: translateX(40px);
  opacity: 0;
}

.btn-login:hover .btn-hover-content {
  opacity: 1;
}

/* 错误提示 */
.error-msg {
  padding: 10px 14px;
  font-size: 13px;
  color: #dc2626;
  background: rgba(220, 38, 38, 0.08);
  border: 1px solid rgba(220, 38, 38, 0.2);
  border-radius: 10px;
  margin-bottom: 16px;
}

/* 底部提示 */
.login-tip {
  text-align: center;
  font-size: 13px;
  color: #888;
  margin-top: 24px;
}

/* ============ 动画角色 ============ */
.characters-scene {
  position: relative;
  width: 480px;
  height: 360px;
}

.character {
  position: absolute;
  bottom: 0;
  transition: all 0.7s ease-in-out;
  transform-origin: bottom center;
}

.char-purple {
  left: 60px;
  width: 170px;
  height: 370px;
  background: #6c3ff5;
  border-radius: 10px 10px 0 0;
  z-index: 1;
}

.char-black {
  left: 220px;
  width: 115px;
  height: 290px;
  background: #2d2d2d;
  border-radius: 8px 8px 0 0;
  z-index: 2;
}

.char-orange {
  left: 0;
  width: 230px;
  height: 190px;
  background: #ff9b6b;
  border-radius: 115px 115px 0 0;
  z-index: 3;
}

.char-yellow {
  left: 290px;
  width: 135px;
  height: 215px;
  background: #e8d754;
  border-radius: 68px 68px 0 0;
  z-index: 4;
}

.eyes {
  position: absolute;
  display: flex;
  transition: all 0.7s ease-in-out;
}

.eyeball {
  border-radius: 50%;
  background: white;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: height 0.15s ease;
  overflow: hidden;
}

.pupil {
  border-radius: 50%;
  background: #2d2d2d;
  transition: transform 0.1s ease-out;
}

.bare-pupil {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: #2d2d2d;
  transition: transform 0.7s ease-in-out;
}

.yellow-mouth {
  position: absolute;
  width: 50px;
  height: 4px;
  background: #2d2d2d;
  border-radius: 2px;
  transition: all 0.7s ease-in-out;
}

/* 摇头动画 */
@keyframes shakeHead {
  0%, 100% { translate: 0 0; }
  10% { translate: -9px 0; }
  20% { translate: 7px 0; }
  30% { translate: -6px 0; }
  40% { translate: 5px 0; }
  50% { translate: -4px 0; }
  60% { translate: 3px 0; }
  70% { translate: -2px 0; }
  80% { translate: 1px 0; }
  90% { translate: -0.5px 0; }
}

.eyes.shake-head,
.yellow-mouth.shake-head,
.orange-mouth.shake-head {
  animation: shakeHead 0.8s cubic-bezier(0.36, 0.07, 0.19, 0.97) both;
}

.orange-mouth {
  position: absolute;
  width: 28px;
  height: 14px;
  border: 3px solid #2d2d2d;
  border-top: none;
  border-radius: 0 0 14px 14px;
  opacity: 0;
  transition: all 0.7s ease-in-out;
}

.orange-mouth.visible {
  opacity: 1;
}

/* ============ 响应式 ============ */
@media (max-width: 900px) {
  #login-page {
    grid-template-columns: 1fr;
  }
  .left-panel {
    display: none;
  }
}
</style>
