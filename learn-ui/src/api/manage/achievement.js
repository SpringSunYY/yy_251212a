import request from '@/utils/request'

// 查询成就定义列表
export function listAchievement(query) {
  return request({
    url: '/manage/achievement/list',
    method: 'get',
    params: query
  })
}

// 查询成就定义详细
export function getAchievement(id) {
  return request({
    url: '/manage/achievement/' + id,
    method: 'get'
  })
}

// 新增成就定义
export function addAchievement(data) {
  return request({
    url: '/manage/achievement',
    method: 'post',
    data: data
  })
}

// 修改成就定义
export function updateAchievement(data) {
  return request({
    url: '/manage/achievement',
    method: 'put',
    data: data
  })
}

// 删除成就定义
export function delAchievement(id) {
  return request({
    url: '/manage/achievement/' + id,
    method: 'delete'
  })
}

// 导入成就定义
export function importAchievement(data) {
  return request({
    url: '/manage/achievement/importData',
    method: 'post',
    data: data
  })
}

// 下载成就定义导入模板
export function importTemplateAchievement() {
  return request({
    url: '/manage/achievement/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
