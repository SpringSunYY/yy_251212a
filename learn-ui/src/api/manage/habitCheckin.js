import request from '@/utils/request'

// 查询习惯打卡列表
export function listHabitCheckin(query) {
  return request({
    url: '/manage/habitCheckin/list',
    method: 'get',
    params: query
  })
}

// 查询习惯打卡详细
export function getHabitCheckin(id) {
  return request({
    url: '/manage/habitCheckin/' + id,
    method: 'get'
  })
}

// 新增习惯打卡
export function addHabitCheckin(data) {
  return request({
    url: '/manage/habitCheckin',
    method: 'post',
    data: data
  })
}

// 修改习惯打卡
export function updateHabitCheckin(data) {
  return request({
    url: '/manage/habitCheckin',
    method: 'put',
    data: data
  })
}

// 删除习惯打卡
export function delHabitCheckin(id) {
  return request({
    url: '/manage/habitCheckin/' + id,
    method: 'delete'
  })
}

// 导入习惯打卡
export function importHabitCheckin(data) {
  return request({
    url: '/manage/habitCheckin/importData',
    method: 'post',
    data: data
  })
}

// 下载习惯打卡导入模板
export function importTemplateHabitCheckin() {
  return request({
    url: '/manage/habitCheckin/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
