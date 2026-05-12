<template>
  <vxe-modal
    :title="blog.title || '博客详情'"
    v-model='dialogVisible'
    width="60%" 
    height="85%"
    esc-closable 
    show-zoom 
    resize>
    
    <!-- 文章头部信息 -->
    <div class="blog-header">
      <div class="meta-info">
        <span>
          <el-icon><User /></el-icon>
          {{ blog.nickName }}
        </span>
        <span>
          <el-icon><Clock /></el-icon>
          {{ blog.createTime }}
        </span>
        <span>
          <el-icon><CollectionTag /></el-icon>
          {{ blog.category }}
        </span>
        <span>
          <el-icon><View /></el-icon>
          {{ blog.views }} 阅读
        </span>
      </div>
    </div>

    <!-- 文章内容 -->
    <div class="blog-content">
      <div class="ql-container ql-snow" style="border: 1px solid #fff">
        <div class="ql-editor" style="font-size: 16px">
          <div v-html="blog.content"></div>
        </div>
      </div>
    </div>

    <!-- 文章点赞和收藏 -->
    <div class="blog-footer">
      <div class="actions">
        <!-- 点赞 -->
        <el-button
            type="primary"
            :icon="Pointer"
            size="small"
            @click="handleLike"
            :loading="loading"
            :class=" {'liked': isLiked} "
        >
          {{ isLiked ? '已赞' : '点赞' }}
        </el-button>
        <!-- 收藏 -->
        <el-button
            :type="isCollected ? 'warning' : 'info'"
            :icon="Star"
            size="small"
            @click="handleCollect"
            :loading="loading"
        >
          {{ isCollected ? '已收藏' : '收藏' }}
        </el-button>
      </div>
    </div>

    <!-- 评论区 -->
    <div class="comment-section" v-if="comments.length > 0">
      <h3 class="comment-title">
        <i class="el-icon-chat-dot-square"/> 评论 ({{ comments.length }})
      </h3>
      <div class="comment-list">
        <div class="comment-item" v-for="comment in comments" :key="comment.commentId">
          <div class="comment-avatar">
            <img :src="comment.avatar" :alt="comment.title">
          </div>
          <div class="comment-content">
            <div class="comment-header">
              <span class="comment-nickName">{{ comment.nickName }}</span>
              <span class="comment-time">{{ comment.createTime }}</span>
            </div>
            <div class="comment-text">{{ comment.content }}</div>
            <div class="comment-actions">
          <span @click="handleComment(comment.commentId)">
            <i class="el-icon-chat-dot-round"></i> 回复
          </span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 发表评论 -->
    <div class="comment-form">
      <el-input
          type="textarea"
          :rows="3"
          placeholder="写下你的评论..."
          v-model="content"
      ></el-input>
      <div class="form-actions">
        <el-button
            type="primary"
            size="small"
            @click="subComment"
            :loading="loading"
        >
          发表评论
        </el-button>
      </div>
    </div>

  </vxe-modal>
</template>

<script>
import {
  deleteBlogLikeByBlogIdAndUserId,
  getBlog,
  selectBlogLikeByUserIdAndBlogId,
  selectCollectByUserIdAndBlogId,
  deleteCollectByUserIdAndBlogId
} from "@/api/iorc/blog.js"
import { User, Clock, CollectionTag, View, Pointer,Star } from '@element-plus/icons-vue'
import {addBloglike} from "@/api/iorc/bloglike.js";
import {addCollect} from "@/api/iorc/collect.js";
import {addComment, selectCommentByBlogId} from "@/api/iorc/comment.js";

export default {
  name: "blogDetail",
  computed: {
    Pointer() {
      return Pointer
    },
    Star() {
      return Star
    }
  },
  //博客详情组件
  components: {
    User, Clock, CollectionTag, View, Star
  },
  data() {
    return {
      dialogVisible: false,//判断弹窗是否打开
      blogId: null, //博客ID
      blog: {}, //博客详细信息
      isLiked: false, //点赞状态(true = 点过赞, false = 没有点过赞)
      loading: false, //加载状态
      isCollected: false, //收藏状态(true = 收藏过, false = 没有收藏)
      comments: [],  //该博客的评论列表
      content: '', //评论的内容
    }
  },
  watch: {
    dialogVisible(val) {
      if (!val) {
        this.handleClosed()
      }
    }
  },
  methods: {
    
    scrollToTop() {
      this.$nextTick(() => {
        const modalContent = this.$el.querySelector('.vxe-modal--content')
        if (modalContent) {
          modalContent.scrollTop = 0
        }
      })
    },
    handleOpen(blogId) {
      this.blogId = blogId
      this.dialogVisible = true
      this.fetchBlogDetail()
      this.fetchComments()
    },
    //获取当前博客的信息
    fetchBlogDetail() {
      getBlog(this.blogId).then(res => {
        this.blog = res.data
        // 增加阅读量显示（因为后端已经增加过了）
        this.blog.views = this.blog.views + 1
        //判断当前用户有没有对某个博客点过赞
        selectBlogLikeByUserIdAndBlogId(this.blogId).then(res => {
          this.isLiked = res.data
        })
        //判判断当前用户是否收藏过某个博客
        selectCollectByUserIdAndBlogId(this.blogId).then(res => {
          this.isCollected = res.data
        })
      })
    },

    //获取当前博客的评论列表
    fetchComments(){
      selectCommentByBlogId(this.blogId).then(res => {
        this.comments = res.data
        this.comments.forEach(item => {
          item.avatar=import.meta.env.VITE_APP_BASE_API + item.avatar
        })
      })
    },
    //发表评论
    subComment() {
      if (!this.content.trim()) {
        this.$message.warning('评论内容不能为空')
        return
      }
      this.loading = true
      let form = {
        content: this.content,
        blogId: this.blogId
      }
      addComment(form).then(res => {
        this.loading = false
        if (res.code === 601) {
          const data = res.data || {}
          const words = data.words || []
          const highlight = data.contentHighlight || null
          const msg = words.length > 0 ? `评论疑似包含敏感词：${words.join('、')}，已进入人工审核` : (res.msg || '评论疑似包含敏感词，已进入人工审核')
          this.$alert(`<div style="line-height:1.8"><div>${msg}</div>${highlight ? `<div style="margin-top:8px">${highlight}</div>` : ''}</div>`, '系统提示', {
            dangerouslyUseHTMLString: true,
            type: 'warning'
          })
          return
        }
        this.content = ''
        this.$message.success('评论发表成功')
        this.fetchComments()
      })
    },
    //回复评论
    handleComment(commentId) {
      this.content = `回复 @${this.comments.find(c => c.commentId === commentId).nickName}`
      this.$nextTick(() => {
        document.querySelector('.el-textarea__inner').focus()
      })
    },
    //弹窗关闭后
    handleClosed() {
      this.$emit('update:visible', false)
      // 通知父组件刷新博客列表，以更新阅读量
      this.$emit('refresh-blog-list')
    },
    //点赞逻辑
    handleLike() {
      this.loading = true
      if (this.isLiked) {
        //取消点赞
        deleteBlogLikeByBlogIdAndUserId(this.blogId).then(res => {
          this.isLiked = false
          this.loading = false
          this.$message.success('已取消点赞')
        })
      } else {
        //点赞
        let form = {
          blogId: this.blogId
        }
        addBloglike(form).then(res => {
          this.isLiked = true
          this.loading = false
          this.$message.success('点赞成功')
        })
      }
    },
    //收藏逻辑
    handleCollect() {
      this.loading = true
      if (this.isCollected) {
        //取消收藏
        deleteCollectByUserIdAndBlogId(this.blogId).then(res => {
          this.isCollected = false
          this.loading = false
          this.$message.success('已取消收藏')
        })
      } else {
        //收藏
        let form = {
          blogId: this.blogId
        }
        addCollect(form).then(res => {
          this.isCollected = true
          this.loading = false
          this.$message.success('收藏成功')
        })
      }

    }
  }
}
</script>

<style scoped>
.blog-header {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ebeef5;
}

.meta-info {
  display: flex;
  flex-wrap: wrap;
  margin-bottom: 10px;
  font-size: 14px;
  color: #666;
}

.meta-info span {
  margin-right: 20px;
  display: flex;
  align-items: center;
}

.meta-info :deep(.el-icon) {
  margin-right: 5px;
  font-size: 16px;
}

.blog-content {
  line-height: 1.8;
  font-size: 16px;
  color: #333;
  padding-bottom: 20px;
}

.blog-footer {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.actions {
  display: flex;
  justify-content: center;
}

.comment-section {
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.comment-title {
  margin: 0 0 20px;
  font-size: 18px;
  color: #333;
  display: flex;
  align-items: center;
}

.comment-title :deep(.el-icon) {
  margin-right: 8px;
  color: #409eff;
}

.comment-list {
  margin-bottom: 30px;
}

.comment-item {
  display: flex;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px dashed #ebeef5;
}

.comment-item:last-child {
  margin-bottom: 0;
  padding-bottom: 0;
  border-bottom: none;
}

.comment-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 15px;
  flex-shrink: 0;
}

.comment-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.comment-content {
  flex: 1;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
}

.comment-nickName {
  font-weight: bold;
  color: #333;
}

.comment-time {
  font-size: 12px;
  color: #999;
}

.comment-text {
  line-height: 1.6;
  color: #333;
  margin-bottom: 10px;
}

.comment-actions {
  font-size: 12px;
  color: #999;
}

.comment-actions span {
  margin-right: 15px;
  cursor: pointer;
  transition: color 0.3s;
}

.comment-actions span:hover {
  color: #409eff;
}

.comment-actions :deep(.el-icon) {
  margin-right: 3px;
}

.comment-form {
  margin-top: 30px;
}

.form-actions {
  margin-top: 10px;
  text-align: right;
}

.liked {
  background-color: #67c23a;
  border-color: #67c23a;
}

.liked:hover {
  background-color: #85ce61;
  border-color: #85ce61;
}
</style>
