import request from '@/utils/request'

// 查询待办事项列表
export function listTask(query) {
  return request({
    url: '/manage/task/list',
    method: 'get',
    params: query
  })
}

// 查询待办事项详细
export function getTask(id) {
  return request({
    url: '/manage/task/' + id,
    method: 'get'
  })
}

// 新增待办事项
export function addTask(data) {
  return request({
    url: '/manage/task',
    method: 'post',
    data: data
  })
}

// 修改待办事项
export function updateTask(data) {
  return request({
    url: '/manage/task',
    method: 'put',
    data: data
  })
}

// 删除待办事项
export function delTask(id) {
  return request({
    url: '/manage/task/' + id,
    method: 'delete'
  })
}

// 导入待办事项
export function importTask(data) {
  return request({
    url: '/manage/task/importData',
    method: 'post',
    data: data
  })
}

// 下载待办事项导入模板
export function importTemplateTask() {
  return request({
    url: '/manage/task/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
