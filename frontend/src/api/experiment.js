
import request from './request'

// 获取所有实验
export function getExperiments() {
  return request.get('/experiments')
}

// 新增实验
export function addExperiment(data) {
  return request.post('/experiments', data)
}

// 修改实验状态
export function updateExperimentStatus(id, status) {
  return request.put(`/experiments/${id}/status`, { status })
}

// 删除实验
export function deleteExperiment(id) {
  return request.delete(`/experiments/${id}`)
}
