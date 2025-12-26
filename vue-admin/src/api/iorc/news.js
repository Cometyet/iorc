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

// 设置为焦点新闻
export function setAsFocusNews(newsId) {
    return request({
        url: '/iorc/news/setAsFocusNews/' + newsId,
        method: 'put'
    })
}
