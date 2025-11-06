import Vue from 'vue'
import VueRouter from 'vue-router'
import routes from './router/router'
import store from './store/'
import ajax from './config/ajax'
import './style/common'
import './config/rem'

Vue.use(VueRouter)
const router = new VueRouter({
	routes
})

// 添加路由守卫
router.beforeEach((to, from, next) => {
  // 判断路由是否需要登录权限
  if (to.matched.some(record => record.meta.requiresAuth)) {
    // 检查是否已登录
    const token = localStorage.getItem('token')
    if (token) {
      next()
    } else {
      // 未登录，跳转到登录页
      next({ path: '/login' })
    }
  } else {
    next()
  }
})

// 将ajax方法挂载到Vue原型上
Vue.prototype.$http = ajax

new Vue({
	router,
	store,
}).$mount('#app')