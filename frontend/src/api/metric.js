
import request from './request'

// 获取所有指标记录
export function getMetrics() {
  return request.get('/metrics')
}

// 新增指标记录
export function addMetric(data) {
  return request.post('/metrics', data)
}

// 删除指标记录
export function deleteMetric(id) {
  return request.delete(`/metrics/${id}`)
}
