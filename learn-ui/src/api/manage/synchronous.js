import request from '@/utils/request'

// 查询同步信息列表
export function listSynchronous(query) {
  return request({
    url: '/manage/synchronous/list',
    method: 'get',
    params: query
  })
}

// 查询同步信息详细
export function getSynchronous(id) {
  return request({
    url: '/manage/synchronous/' + id,
    method: 'get'
  })
}

// 新增同步信息
export function addSynchronous(data) {
  return request({
    url: '/manage/synchronous',
    method: 'post',
    data: data
  })
}

// 修改同步信息
export function updateSynchronous(data) {
  return request({
    url: '/manage/synchronous',
    method: 'put',
    data: data
  })
}

// 删除同步信息
export function delSynchronous(id) {
  return request({
    url: '/manage/synchronous/' + id,
    method: 'delete'
  })
}

// 导入同步信息
export function importSynchronous(data) {
  return request({
    url: '/manage/synchronous/importData',
    method: 'post',
    data: data
  })
}

// 下载同步信息导入模板
export function importTemplateSynchronous() {
  return request({
    url: '/manage/synchronous/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
