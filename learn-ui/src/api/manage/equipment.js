import request from '@/utils/request'

// 查询设备信息列表
export function listEquipment(query) {
  return request({
    url: '/manage/equipment/list',
    method: 'get',
    params: query
  })
}

// 查询设备信息详细
export function getEquipment(id) {
  return request({
    url: '/manage/equipment/' + id,
    method: 'get'
  })
}

// 新增设备信息
export function addEquipment(data) {
  return request({
    url: '/manage/equipment',
    method: 'post',
    data: data
  })
}

// 修改设备信息
export function updateEquipment(data) {
  return request({
    url: '/manage/equipment',
    method: 'put',
    data: data
  })
}

// 删除设备信息
export function delEquipment(id) {
  return request({
    url: '/manage/equipment/' + id,
    method: 'delete'
  })
}

// 导入设备信息
export function importEquipment(data) {
  return request({
    url: '/manage/equipment/importData',
    method: 'post',
    data: data
  })
}

// 下载设备信息导入模板
export function importTemplateEquipment() {
  return request({
    url: '/manage/equipment/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
