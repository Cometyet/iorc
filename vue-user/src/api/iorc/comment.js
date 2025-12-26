import request from '@/utils/request'

// 查询评论列表
export function listComment(query) {
  return request({
    url: '/iorc/comment/list',
    method: 'get',
    params: query
  })
}

// 查询评论详细
export function getComment(commentId) {
  return request({
    url: '/iorc/comment/' + commentId,
    method: 'get'
  })
}

// 新增评论
export function addComment(data) {
  return request({
    url: '/iorc/comment',
    method: 'post',
    data: data
  })
}

// 修改评论
export function updateComment(data) {
  return request({
    url: '/iorc/comment',
    method: 'put',
    data: data
  })
}

// 删除评论
export function delComment(commentId) {
  return request({
    url: '/iorc/comment/' + commentId,
    method: 'delete'
  })
}

// 根据博客ID获取评论列表
export function selectCommentByBlogId(blogId) {
    return request({
        url: '/iorc/comment/selectCommentByBlogId/' + blogId,
        method: 'get'
    })
}
