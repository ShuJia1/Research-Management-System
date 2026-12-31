import request from './request'

// 获取所有数据集
export function getDatasets() {
  return request.get('/datasets')
}

// 新增数据集
export function addDataset(data) {
  return request.post('/datasets', data)
}
