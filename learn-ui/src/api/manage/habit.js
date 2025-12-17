import request from '@/utils/request'

// 查询习惯列表
export function listHabit(query) {
  return request({
    url: '/manage/habit/list',
    method: 'get',
    params: query
  })
}

// 查询习惯详细
export function getHabit(id) {
  return request({
    url: '/manage/habit/' + id,
    method: 'get'
  })
}

// 新增习惯
export function addHabit(data) {
  return request({
    url: '/manage/habit',
    method: 'post',
    data: data
  })
}

// 修改习惯
export function updateHabit(data) {
  return request({
    url: '/manage/habit',
    method: 'put',
    data: data
  })
}

// 删除习惯
export function delHabit(id) {
  return request({
    url: '/manage/habit/' + id,
    method: 'delete'
  })
}

// 导入习惯
export function importHabit(data) {
  return request({
    url: '/manage/habit/importData',
    method: 'post',
    data: data
  })
}

// 下载习惯导入模板
export function importTemplateHabit() {
  return request({
    url: '/manage/habit/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
