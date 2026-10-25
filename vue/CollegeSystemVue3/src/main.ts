import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { RouterView, RouterLink } from 'vue-router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'

const app = createApp(App)

// vue-router 5.x 需要手动注册全局组件
app.component('RouterView', RouterView)
app.component('RouterLink', RouterLink)

app.use(router)          // 注册路由
app.use(ElementPlus)     // 注册 UI 组件库
app.mount('#app')
