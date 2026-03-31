import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import router from '../router'

const service = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '/api',
  timeout: 5000,
  headers: {
    'Content-Type': 'application/json;charset=utf-8'
  }
})

service.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

service.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code !== 200) {
      ElMessage.error(res.message || '操作失败')
      if (res.code === 401) {
        ElMessageBox.confirm('您的登录状态已过期，请重新登录', '提示', {
          confirmButtonText: '重新登录',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          localStorage.removeItem('token')
          localStorage.removeItem('username')
          localStorage.removeItem('role')
          router.push('/login')
        })
      }
      return Promise.reject(res)
    } else {
      return res
    }
  },
  (error) => {
    let message = '请求失败，请重试'
    if (error.response) {
      switch (error.response.status) {
        case 400:
          message = '请求参数错误'
          break
        case 404:
          message = '接口不存在'
          break
        case 500:
          message = '服务器内部错误'
          break
        default:
          message = error.response.data.message || message
      }
    } else if (error.message.includes('timeout')) {
      message = '请求超时，请重试'
    }
    ElMessage.error(message)
    return Promise.reject(error)
  }
)

export const get = (url, params = {}) => {
  return service({
    url,
    method: 'get',
    params
  })
}

export const post = (url, data = {}) => {
  return service({
    url,
    method: 'post',
    data
  })
}

export const put = (url, data = {}) => {
  return service({
    url,
    method: 'put',
    data
  })
}

export const del = (url, params = {}) => {
  return service({
    url,
    method: 'delete',
    params
  })
}

export default service
