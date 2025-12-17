import request from '@/utils/request'

// 查询组队打卡列表
export function listTeamCheckin(query) {
  return request({
    url: '/manage/teamCheckin/list',
    method: 'get',
    params: query
  })
}

// 查询组队打卡详细
export function getTeamCheckin(id) {
  return request({
    url: '/manage/teamCheckin/' + id,
    method: 'get'
  })
}

// 新增组队打卡
export function addTeamCheckin(data) {
  return request({
    url: '/manage/teamCheckin',
    method: 'post',
    data: data
  })
}

// 修改组队打卡
export function updateTeamCheckin(data) {
  return request({
    url: '/manage/teamCheckin',
    method: 'put',
    data: data
  })
}

// 删除组队打卡
export function delTeamCheckin(id) {
  return request({
    url: '/manage/teamCheckin/' + id,
    method: 'delete'
  })
}

// 导入组队打卡
export function importTeamCheckin(data) {
  return request({
    url: '/manage/teamCheckin/importData',
    method: 'post',
    data: data
  })
}

// 下载组队打卡导入模板
export function importTemplateTeamCheckin() {
  return request({
    url: '/manage/teamCheckin/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
