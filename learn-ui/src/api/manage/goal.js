import request from '@/utils/request'

// 查询目标列表
export function listGoal(query) {
  return request({
    url: '/manage/goal/list',
    method: 'get',
    params: query
  })
}

// 查询目标详细
export function getGoal(id) {
  return request({
    url: '/manage/goal/' + id,
    method: 'get'
  })
}

// 新增目标
export function addGoal(data) {
  return request({
    url: '/manage/goal',
    method: 'post',
    data: data
  })
}

// 修改目标
export function updateGoal(data) {
  return request({
    url: '/manage/goal',
    method: 'put',
    data: data
  })
}

// 删除目标
export function delGoal(id) {
  return request({
    url: '/manage/goal/' + id,
    method: 'delete'
  })
}

// 导入目标
export function importGoal(data) {
  return request({
    url: '/manage/goal/importData',
    method: 'post',
    data: data
  })
}

// 下载目标导入模板
export function importTemplateGoal() {
  return request({
    url: '/manage/goal/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
