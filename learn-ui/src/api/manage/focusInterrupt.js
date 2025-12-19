import request from '@/utils/request'

// 查询干扰屏蔽列表
export function listFocusInterrupt(query) {
  return request({
    url: '/manage/focusInterrupt/list',
    method: 'get',
    params: query
  })
}

//统计
export function statisticsFocusInterrupt() {
  return request({
    url: '/manage/focusInterrupt/statistics',
    method: 'get'
  })
}

// 查询干扰屏蔽详细
export function getFocusInterrupt(id) {
  return request({
    url: '/manage/focusInterrupt/' + id,
    method: 'get'
  })
}

// 新增干扰屏蔽
export function addFocusInterrupt(data) {
  return request({
    url: '/manage/focusInterrupt',
    method: 'post',
    data: data
  })
}

// 修改干扰屏蔽
export function updateFocusInterrupt(data) {
  return request({
    url: '/manage/focusInterrupt',
    method: 'put',
    data: data
  })
}

// 删除干扰屏蔽
export function delFocusInterrupt(id) {
  return request({
    url: '/manage/focusInterrupt/' + id,
    method: 'delete'
  })
}

// 导入干扰屏蔽
export function importFocusInterrupt(data) {
  return request({
    url: '/manage/focusInterrupt/importData',
    method: 'post',
    data: data
  })
}

// 下载干扰屏蔽导入模板
export function importTemplateFocusInterrupt() {
  return request({
    url: '/manage/focusInterrupt/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
