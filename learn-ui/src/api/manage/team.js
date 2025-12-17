import request from '@/utils/request'

// 查询组队列表
export function listTeam(query) {
  return request({
    url: '/manage/team/list',
    method: 'get',
    params: query
  })
}

// 查询组队详细
export function getTeam(id) {
  return request({
    url: '/manage/team/' + id,
    method: 'get'
  })
}

// 新增组队
export function addTeam(data) {
  return request({
    url: '/manage/team',
    method: 'post',
    data: data
  })
}

// 修改组队
export function updateTeam(data) {
  return request({
    url: '/manage/team',
    method: 'put',
    data: data
  })
}

// 删除组队
export function delTeam(id) {
  return request({
    url: '/manage/team/' + id,
    method: 'delete'
  })
}

// 导入组队
export function importTeam(data) {
  return request({
    url: '/manage/team/importData',
    method: 'post',
    data: data
  })
}

// 下载组队导入模板
export function importTemplateTeam() {
  return request({
    url: '/manage/team/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
