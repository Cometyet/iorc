import request from '@/utils/request'

// 查询博客列表
export function listBlog(query) {
  return request({
    url: '/iorc/blog/list',
    method: 'get',
    params: query
  })
}

// 查询博客详细
export function getBlog(blogId) {
  return request({
    url: '/iorc/blog/' + blogId,
    method: 'get'
  })
}

// 新增博客
export function addBlog(data) {
  return request({
    url: '/iorc/blog',
    method: 'post',
    data: data
  })
}

// 修改博客
export function updateBlog(data) {
  return request({
    url: '/iorc/blog',
    method: 'put',
    data: data
  })
}

// 修改博客状态(审核通过/屏蔽)
export function changeBlogStatus(data) {
  return request({
    url: '/iorc/blog/changeStatus',
    method: 'put',
    data: data
  })
}

// 删除博客
export function delBlog(blogId) {
  return request({
    url: '/iorc/blog/' + blogId,
    method: 'delete'
  })
}
