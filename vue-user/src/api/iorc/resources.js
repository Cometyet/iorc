import request from '@/utils/request'

// 查询红色资源列表
export function listResources(query) {
  return request({
    url: '/iorc/resources/list',
    method: 'get',
    params: query
  })
}

// 查询红色资源详细
export function getResources(resourcesId) {
  return request({
    url: '/iorc/resources/' + resourcesId,
    method: 'get'
  })
}

// 新增红色资源
export function addResources(data) {
  return request({
    url: '/iorc/resources',
    method: 'post',
    data: data
  })
}

// 修改红色资源
export function updateResources(data) {
  return request({
    url: '/iorc/resources',
    method: 'put',
    data: data
  })
}

// 删除红色资源
export function delResources(resourcesId) {
  return request({
    url: '/iorc/resources/' + resourcesId,
    method: 'delete'
  })
}

// 提取唯一分类字段并返回给前端
export function selectOnlyCategories() {
    return request({
        url: '/iorc/resources/selectOnlyCategories',
        method: 'get'
    })
}
