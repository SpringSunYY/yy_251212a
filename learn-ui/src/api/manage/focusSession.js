import request from '@/utils/request'

// 查询专注记录列表
export function listFocusSession(query) {
  return request({
    url: '/manage/focusSession/list',
    method: 'get',
    params: query
  })
}

//专注记录统计
export function statisticsFocusSession() {
  return request({
    url: '/manage/focusSession/statistics',
    method: 'get'
  })
}

// 查询专注记录详细
export function getFocusSession(id) {
  return request({
    url: '/manage/focusSession/' + id,
    method: 'get'
  })
}

// 新增专注记录
export function addFocusSession(data) {
  return request({
    url: '/manage/focusSession',
    method: 'post',
    data: data
  })
}

// 修改专注记录
export function updateFocusSession(data) {
  return request({
    url: '/manage/focusSession',
    method: 'put',
    data: data
  })
}

// 删除专注记录
export function delFocusSession(id) {
  return request({
    url: '/manage/focusSession/' + id,
    method: 'delete'
  })
}

// 导入专注记录
export function importFocusSession(data) {
  return request({
    url: '/manage/focusSession/importData',
    method: 'post',
    data: data
  })
}

// 下载专注记录导入模板
export function importTemplateFocusSession() {
  return request({
    url: '/manage/focusSession/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
