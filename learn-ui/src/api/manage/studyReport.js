import request from '@/utils/request'

// 查询学习报告列表
export function listStudyReport(query) {
  return request({
    url: '/manage/studyReport/list',
    method: 'get',
    params: query
  })
}

// 查询学习报告详细
export function getStudyReport(id) {
  return request({
    url: '/manage/studyReport/' + id,
    method: 'get'
  })
}

// 新增学习报告
export function addStudyReport(data) {
  return request({
    url: '/manage/studyReport',
    method: 'post',
    data: data
  })
}

// 修改学习报告
export function updateStudyReport(data) {
  return request({
    url: '/manage/studyReport',
    method: 'put',
    data: data
  })
}

// 删除学习报告
export function delStudyReport(id) {
  return request({
    url: '/manage/studyReport/' + id,
    method: 'delete'
  })
}

// 导入学习报告
export function importStudyReport(data) {
  return request({
    url: '/manage/studyReport/importData',
    method: 'post',
    data: data
  })
}

// 下载学习报告导入模板
export function importTemplateStudyReport() {
  return request({
    url: '/manage/studyReport/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
