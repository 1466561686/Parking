import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    username: localStorage.getItem('username') || '',
    token: localStorage.getItem('token') || '',
    role: localStorage.getItem('role') || '普通用户'
  }),
  getters: {
    isLogin: (state) => !!state.token
  },
  actions: {
    loginSuccess(userInfo) {
      this.username = userInfo.username
      this.token = userInfo.token
      this.role = userInfo.role
      localStorage.setItem('username', userInfo.username)
      localStorage.setItem('token', userInfo.token)
      localStorage.setItem('role', userInfo.role)
    },
    logout() {
      this.username = ''
      this.token = ''
      this.role = '普通用户'
      localStorage.removeItem('username')
      localStorage.removeItem('token')
      localStorage.removeItem('role')
    }
  }
})
