import request from '@/utils/request'

// 查询队员列表
export function listTeamMembers(query) {
  return request({
    url: '/manage/teamMembers/list',
    method: 'get',
    params: query
  })
}

// 查询队员详细
export function getTeamMembers(id) {
  return request({
    url: '/manage/teamMembers/' + id,
    method: 'get'
  })
}

// 新增队员
export function addTeamMembers(data) {
  return request({
    url: '/manage/teamMembers',
    method: 'post',
    data: data
  })
}

// 修改队员
export function updateTeamMembers(data) {
  return request({
    url: '/manage/teamMembers',
    method: 'put',
    data: data
  })
}

// 删除队员
export function delTeamMembers(id) {
  return request({
    url: '/manage/teamMembers/' + id,
    method: 'delete'
  })
}

// 导入队员
export function importTeamMembers(data) {
  return request({
    url: '/manage/teamMembers/importData',
    method: 'post',
    data: data
  })
}

// 下载队员导入模板
export function importTemplateTeamMembers() {
  return request({
    url: '/manage/teamMembers/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
