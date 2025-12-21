import request from '@/utils/request'

// 查询模式信息列表
export function listModel(query) {
  return request({
    url: '/manage/model/list',
    method: 'get',
    params: query
  })
}

// 查询模式信息详细
export function getModel(id) {
  return request({
    url: '/manage/model/' + id,
    method: 'get'
  })
}

// 新增模式信息
export function addModel(data) {
  return request({
    url: '/manage/model',
    method: 'post',
    data: data
  })
}

// 修改模式信息
export function updateModel(data) {
  return request({
    url: '/manage/model',
    method: 'put',
    data: data
  })
}

// 删除模式信息
export function delModel(id) {
  return request({
    url: '/manage/model/' + id,
    method: 'delete'
  })
}

// 导入模式信息
export function importModel(data) {
  return request({
    url: '/manage/model/importData',
    method: 'post',
    data: data
  })
}

// 下载模式信息导入模板
export function importTemplateModel() {
  return request({
    url: '/manage/model/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
