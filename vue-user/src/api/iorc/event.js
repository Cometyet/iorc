import request from '@/utils/request'

// 查询活动预告列表
export function listEvent(query) {
  return request({
    url: '/iorc/event/list',
    method: 'get',
    params: query
  })
}

// 查询活动预告详细
export function getEvent(eventId) {
  return request({
    url: '/iorc/event/' + eventId,
    method: 'get'
  })
}

// 新增活动预告
export function addEvent(data) {
  return request({
    url: '/iorc/event',
    method: 'post',
    data: data
  })
}

// 修改活动预告
export function updateEvent(data) {
  return request({
    url: '/iorc/event',
    method: 'put',
    data: data
  })
}

// 删除活动预告
export function delEvent(eventId) {
  return request({
    url: '/iorc/event/' + eventId,
    method: 'delete'
  })
}

// 查询所有大于当前日期的活动预告列表, 并根据日期正序排序
export function selectGreaterThanTheCurrentDateEventList() {
    return request({
        url: '/iorc/event/selectGreaterThanTheCurrentDateEventList',
        method: 'get'
    })
}
