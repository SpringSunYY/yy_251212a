import request from '@/utils/request'

// 查询专注音效列表
export function listFocusSound(query) {
  return request({
    url: '/manage/focusSound/list',
    method: 'get',
    params: query
  })
}

// 查询专注音效详细
export function getFocusSound(id) {
  return request({
    url: '/manage/focusSound/' + id,
    method: 'get'
  })
}

// 新增专注音效
export function addFocusSound(data) {
  return request({
    url: '/manage/focusSound',
    method: 'post',
    data: data
  })
}

// 修改专注音效
export function updateFocusSound(data) {
  return request({
    url: '/manage/focusSound',
    method: 'put',
    data: data
  })
}

// 删除专注音效
export function delFocusSound(id) {
  return request({
    url: '/manage/focusSound/' + id,
    method: 'delete'
  })
}

// 导入专注音效
export function importFocusSound(data) {
  return request({
    url: '/manage/focusSound/importData',
    method: 'post',
    data: data
  })
}

// 下载专注音效导入模板
export function importTemplateFocusSound() {
  return request({
    url: '/manage/focusSound/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
