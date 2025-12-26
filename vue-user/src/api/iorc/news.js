import request from '@/utils/request'

// 查询红色动态列表
export function listNews(query) {
  return request({
    url: '/iorc/news/list',
    method: 'get',
    params: query
  })
}

// 查询红色动态详细
export function getNews(newsId) {
  return request({
    url: '/iorc/news/' + newsId,
    method: 'get'
  })
}

// 新增红色动态
export function addNews(data) {
  return request({
    url: '/iorc/news',
    method: 'post',
    data: data
  })
}

// 修改红色动态
export function updateNews(data) {
  return request({
    url: '/iorc/news',
    method: 'put',
    data: data
  })
}

// 删除红色动态
export function delNews(newsId) {
  return request({
    url: '/iorc/news/' + newsId,
    method: 'delete'
  })
}

// 查询焦点新闻信息
export function selectFocusNews() {
    return request({
        url: '/iorc/news/selectFocusNews',
        method: 'get'
    })
}

// 查询非焦点新闻列表, 并根据发布时间倒序排序
export function selectNonFocusNewsList() {
    return request({
        url: '/iorc/news/selectNonFocusNewsList',
        method: 'get'
    })
}
