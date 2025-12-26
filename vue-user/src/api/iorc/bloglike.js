import request from '@/utils/request'

// 查询博客点赞列表
export function listBloglike(query) {
  return request({
    url: '/iorc/bloglike/list',
    method: 'get',
    params: query
  })
}

// 查询博客点赞详细
export function getBloglike(bloglikeId) {
  return request({
    url: '/iorc/bloglike/' + bloglikeId,
    method: 'get'
  })
}

// 新增博客点赞
export function addBloglike(data) {
  return request({
    url: '/iorc/bloglike',
    method: 'post',
    data: data
  })
}

// 修改博客点赞
export function updateBloglike(data) {
  return request({
    url: '/iorc/bloglike',
    method: 'put',
    data: data
  })
}

// 删除博客点赞
export function delBloglike(bloglikeId) {
  return request({
    url: '/iorc/bloglike/' + bloglikeId,
    method: 'delete'
  })
}
