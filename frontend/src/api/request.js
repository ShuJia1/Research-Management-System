
import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器
request.interceptors.request.use(
  config => config,
  error => Promise.reject(error)
)

// 响应拦截器
request.interceptors.response.use(
  response => {
    const result = response.data

    if (result.code !== 200) {
      return Promise.reject(new Error(result.message || '请求失败'))
    }

    return result.data
  },
  error => {
    console.error('API request error:', error)
    return Promise.reject(error)
  }
)

export default request
