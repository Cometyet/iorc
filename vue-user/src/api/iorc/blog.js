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

// 删除博客
export function delBlog(blogId) {
  return request({
    url: '/iorc/blog/' + blogId,
    method: 'delete'
  })
}

// 根据userId和blogId删除博客点赞
export function deleteBlogLikeByBlogIdAndUserId(blogId) {
    return request({
        url: '/iorc/blog/deleteBlogLikeByBlogIdAndUserId/' + blogId,
        method: 'delete'
    })
}

// 根据userId和blogId删除博客收藏
export function deleteCollectByUserIdAndBlogId(blogId) {
    return request({
        url: '/iorc/blog/deleteCollectByUserIdAndBlogId/' + blogId,
        method: 'delete'
    })
}

// 判断当前用户有没有对某个博客点过赞
export function selectBlogLikeByUserIdAndBlogId(blogId) {
    return request({
        url: '/iorc/blog/selectBlogLikeByUserIdAndBlogId/' + blogId,
        method: 'get'
    })
}

// 判断当前用户是否收藏过某个博客
export function selectCollectByUserIdAndBlogId(blogId) {
    return request({
        url: '/iorc/blog/selectCollectByUserIdAndBlogId/' + blogId,
        method: 'get'
    })
}

//根据用户ID查询博客列表
export function selectBlogListByUserId(query) {
    return request({
        url: '/iorc/blog/selectBlogListByUserId',
        method: 'get',
        params: query
    })
}

// 查询当前登录用户自己发布的博客列表
export function selectMyBlogList(query) {
    return request({
        url: '/iorc/blog/selectMyBlogList',
        method: 'get',
        params: query
    })
}

// 查询当前登录用户的博客数据
export function selectBlogDataByUserId() {
    return request({
        url: '/iorc/blog/selectBlogDataByUserId',
        method: 'get'
    })
}
