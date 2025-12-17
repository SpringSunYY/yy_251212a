import request from '@/utils/request'

// 查询用户成就列表
export function listUserAchievement(query) {
  return request({
    url: '/manage/userAchievement/list',
    method: 'get',
    params: query
  })
}

// 查询用户成就详细
export function getUserAchievement(id) {
  return request({
    url: '/manage/userAchievement/' + id,
    method: 'get'
  })
}

// 新增用户成就
export function addUserAchievement(data) {
  return request({
    url: '/manage/userAchievement',
    method: 'post',
    data: data
  })
}

// 修改用户成就
export function updateUserAchievement(data) {
  return request({
    url: '/manage/userAchievement',
    method: 'put',
    data: data
  })
}

// 删除用户成就
export function delUserAchievement(id) {
  return request({
    url: '/manage/userAchievement/' + id,
    method: 'delete'
  })
}

// 导入用户成就
export function importUserAchievement(data) {
  return request({
    url: '/manage/userAchievement/importData',
    method: 'post',
    data: data
  })
}

// 下载用户成就导入模板
export function importTemplateUserAchievement() {
  return request({
    url: '/manage/userAchievement/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
