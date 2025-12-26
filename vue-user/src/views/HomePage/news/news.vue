<template>
  <div class="news-page">
    <!-- 页面容器 -->
    <div class="section-container">
      <!-- 新闻布局容器 -->
      <div class="news-layout">
        <!-- 左侧内容区域 -->
        <div class="main-content">
          <!-- 焦点新闻 -->
          <div class="focus-news">
            <h1 class="section-title">焦点新闻</h1>
            <!-- 新闻卡片 -->
            <div class="focus-card" @click="goToNewsDetail(focusNews.newsId)">
              <div class="focus-image">
                <!-- 新闻封面 -->
                <img :src="baseUrl + focusNews.image" alt="">
                <div class="focus-tag">焦点</div>
              </div>
              <div class="focus-content">
                <h3 class="focus-title">{{ focusNews.title }}</h3>
                <p class="focus-summary">{{ focusNews.summary }}</p>
                <div class="focus-meta">
                  <span>{{ focusNews.createTime }}</span>
                  <span>{{ focusNews.author }}</span>
                  <span class="news-category">{{ focusNews.category }}</span>
                </div>
              </div>
            </div>
          </div>

          <!-- 新闻列表区域 -->
          <div class="news-list">
            <h2 class="section-title">最新新闻</h2>
            <div v-for="news in allNewsList"
                 :key="news.newsId"
                 class="news-item"
                 @click="goToNewsDetail(news.newsId)"
            >
              <div class="news-image">
                <img :src="baseUrl + news.image" alt="">
              </div>
              <div class="news-content">
                <h3 class="news-title">{{ news.title }}</h3>
                <p class="news-summary">{{ news.summary }}</p>
                <div class="news-meta">
                  <span>{{ news.createTime }}</span>
                  <span>{{ news.author }}</span>
                  <span class="news-category">{{ news.category }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 右侧区域 -->
        <div class="sidebar">
          <!-- 活动预告区域 -->
          <div class="sidebar-section">
            <h3 class="sidebar-title">活动预告</h3>
            <div v-for="event in eventList"
                 :key="event.eventId"
                 class="event-item"
                 @click="goToEventDetail(event.eventId)"
            >
              <div class="event-date">
                <div class="event-month">{{ event.month }}月</div>
                <div class="event-day">{{ event.day }}日</div>
              </div>
              <div class="event-content">
                <h4 class="event-title">{{ event.title }}</h4>
                <p class="event-location">{{ event.location }}</p>
              </div>
            </div>
          </div>

          <!-- 文化小知识 -->
          <div class="sidebar-section">
            <h3 class="sidebar-title">什么是红色文化?</h3>
            <div class="knowledge-item">
              <p class="knowledge-answer">
                红色文化源于中国革命、建设与改革的历史实践，承载着中国共产党领导人民进行奋斗形成的精神财富与文化记忆，包括革命文物、纪念地、英雄事迹、红色精神与相关文化作品等。
              </p>
            </div>
          </div>

        </div>

      </div>
    </div>
  </div>
</template>

<script setup>
import {onMounted, ref} from 'vue'
import {selectFocusNews, selectNonFocusNewsList} from "@/api/iorc/news.js";
import {useRouter} from "vue-router";
import {selectGreaterThanTheCurrentDateEventList} from "@/api/iorc/event.js";

//基础URL地址
const baseUrl = import.meta.env.VITE_APP_BASE_API

//焦点新闻数据
const focusNews = ref({})

//新闻列表数据
const allNewsList = ref([])

//活动预告列表
const eventList = ref([])

//路由实例
const router = useRouter()

//跳转到新闻详情页面
const goToNewsDetail = (newsId) => {
  router.push('/index/newsDetail/' + newsId)
}

//跳转到活动预告详情页面
const goToEventDetail = (eventId) => {
  router.push('/index/eventDetail/' + eventId)
}
//组件挂载后执行
onMounted(() => {
  selectFocusNews().then(res => {
    focusNews.value = res.data
  })

  selectNonFocusNewsList().then(res => {
    allNewsList.value = res.data
  })

  selectGreaterThanTheCurrentDateEventList().then(res => {
    eventList.value = Array.isArray(res.data) ? res.data.slice(0, 5) : []
  })
})

</script>

<style scoped>
/* 新闻页面整体样式 */
.news-page {
  width: 100%; /* 宽度占满父容器 */
}

/* 内容区域容器 */
.section-container {
  max-width: 1400px; /* 最大宽度限制 */
  margin: 0 auto; /* 水平居中 */
  padding: 20px; /* 内边距 */
}

/* 新闻布局 - 使用 Flex 布局实现左右分栏 */
.news-layout {
  display: flex; /* 启用 Flex 布局 */
  gap: 30px; /* 子元素之间的间距 */
}

/* 主内容区域样式 */
.main-content {
  flex: 1; /* 占据剩余空间 */
}

/* 侧边栏样式 */
.sidebar {
  width: 350px; /* 固定宽度 */
}

/* 区块标题通用样式 */
.section-title {
  font-size: 24px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
  margin-bottom: 20px; /* 底部外边距 */
  color: #333; /* 字体颜色 */
  position: relative; /* 相对定位，用于伪元素定位 */
  padding-bottom: 10px; /* 底部内边距，为下划线留空间 */
}

/* 区块标题下划线样式 */
.section-title::after {
  content: ''; /* 伪元素内容为空 */
  position: absolute; /* 绝对定位 */
  bottom: 0; /* 定位到底部 */
  left: 0; /* 定位到左侧 */
  width: 50px; /* 宽度 */
  height: 3px; /* 高度 */
  background: linear-gradient(90deg, #8B0000, #FF0000); /* 渐变背景 */
  border-radius: 3px; /* 圆角 */
}

/* 焦点新闻区域样式 */
.focus-news {
  margin-bottom: 40px; /* 底部外边距 */
}

/* 焦点新闻卡片样式 */
.focus-card {
  background: white; /* 背景色 */
  border-radius: 10px; /* 圆角 */
  overflow: hidden; /* 隐藏溢出内容 */
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); /* 阴影效果 */
  cursor: pointer; /* 鼠标指针样式 */
  transition: all 0.3s ease; /* 过渡动画 */
}

/* 焦点新闻卡片悬停效果 */
.focus-card:hover {
  transform: translateY(-5px); /* 向上移动 */
  box-shadow: 0 12px 20px rgba(0, 0, 0, 0.15); /* 增强阴影 */
}

/* 焦点新闻图片容器 */
.focus-image {
  position: relative; /* 相对定位，用于内部元素定位 */
  height: 300px; /* 固定高度 */
  overflow: hidden; /* 隐藏溢出内容 */
}

/* 焦点新闻图片样式 */
.focus-image img {
  width: 100%; /* 宽度占满容器 */
  height: 100%; /* 高度占满容器 */
  object-fit: cover; /* 图片填充方式 */
  transition: transform 0.3s ease; /* 变换过渡动画 */
}

/* 焦点新闻置顶标签样式 */
.focus-tag {
  position: absolute; /* 绝对定位 */
  top: 20px; /* 距离顶部 */
  left: 20px; /* 距离左侧 */
  background: #ff4757; /* 背景色 */
  color: white; /* 字体颜色 */
  padding: 5px 15px; /* 内边距 */
  border-radius: 20px; /* 圆角 */
  font-size: 14px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
}

/* 焦点新闻卡片悬停时图片放大效果 */
.focus-card:hover .focus-image img {
  transform: scale(1.05); /* 缩放 */
}

/* 焦点新闻内容区域样式 */
.focus-content {
  padding: 25px; /* 内边距 */
}

/* 焦点新闻标题样式 */
.focus-title {
  font-size: 24px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
  margin: 0 0 15px 0; /* 外边距 */
  color: #333; /* 字体颜色 */
  line-height: 1.4; /* 行高 */
}

/* 焦点新闻摘要样式 */
.focus-summary {
  color: #666; /* 字体颜色 */
  font-size: 16px; /* 字体大小 */
  line-height: 1.6; /* 行高 */
  margin-bottom: 20px; /* 底部外边距 */
}

/* 焦点新闻元信息容器 */
.focus-meta {
  display: flex; /* Flex 布局 */
  gap: 20px; /* 子元素间距 */
}

/* 焦点新闻元信息项样式 */
.focus-meta span {
  font-size: 14px; /* 字体大小 */
  color: #999; /* 字体颜色 */
}

/* 新闻分类标签样式 */
.news-category {
  background: #e6f7ff; /* 背景色 */
  color: #3a7bd5; /* 字体颜色 */
  padding: 2px 10px; /* 内边距 */
  border-radius: 4px; /* 圆角 */
}

/* 新闻列表区域样式 */
.news-list {
  margin-bottom: 40px; /* 底部外边距 */
}

/* 新闻项样式 */
.news-item {
  display: flex; /* Flex 布局 */
  padding: 20px; /* 内边距 */
  background: white; /* 背景色 */
  border-radius: 10px; /* 圆角 */
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1); /* 阴影 */
  cursor: pointer; /* 鼠标指针样式 */
  transition: all 0.3s ease; /* 过渡动画 */
  margin-bottom: 20px; /* 底部外边距 */
}

/* 新闻项悬停效果 */
.news-item:hover {
  transform: translateX(5px); /* 向右移动 */
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15); /* 增强阴影 */
}

/* 新闻图片容器 */
.news-image {
  width: 200px; /* 固定宽度 */
  height: 130px; /* 固定高度 */
  border-radius: 8px; /* 圆角 */
  overflow: hidden; /* 隐藏溢出内容 */
  margin-right: 20px; /* 右侧外边距 */
  flex-shrink: 0; /* 禁止收缩 */
}

/* 新闻图片样式 */
.news-image img {
  width: 100%; /* 宽度占满容器 */
  height: 100%; /* 高度占满容器 */
  object-fit: cover; /* 图片填充方式 */
  transition: transform 0.3s ease; /* 变换过渡动画 */
}

/* 新闻项悬停时图片放大效果 */
.news-item:hover .news-image img {
  transform: scale(1.05); /* 缩放 */
}

/* 新闻内容区域样式 */
.news-content {
  flex: 1; /* 占据剩余空间 */
}

/* 新闻标题样式 */
.news-title {
  font-size: 18px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
  margin: 0 0 10px 0; /* 外边距 */
  color: #333; /* 字体颜色 */
  line-height: 1.4; /* 行高 */
}

/* 新闻摘要样式 */
.news-summary {
  color: #666; /* 字体颜色 */
  line-height: 1.6; /* 行高 */
  margin-bottom: 15px; /* 底部外边距 */
  display: -webkit-box; /* 使用 WebKit 盒子模型 */
  -webkit-line-clamp: 2; /* 限制显示行数 */
  -webkit-box-orient: vertical; /* 盒子方向 */
  overflow: hidden; /* 隐藏溢出内容 */
}

/* 新闻元信息容器 */
.news-meta {
  display: flex; /* Flex 布局 */
  gap: 20px; /* 子元素间距 */
}

/* 新闻元信息项样式 */
.news-meta span {
  font-size: 13px; /* 字体大小 */
  color: #999; /* 字体颜色 */
}

/* 侧边栏区块样式 */
.sidebar-section {
  background: white; /* 背景色 */
  border-radius: 10px; /* 圆角 */
  padding: 20px; /* 内边距 */
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1); /* 阴影 */
  margin-bottom: 30px; /* 底部外边距 */
}

/* 侧边栏标题样式 */
.sidebar-title {
  font-size: 18px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
  margin: 0 0 20px 0; /* 外边距 */
  color: #333; /* 字体颜色 */
  position: relative; /* 相对定位，用于伪元素定位 */
  padding-bottom: 10px; /* 底部内边距，为下划线留空间 */
}

/* 侧边栏标题下划线样式 */
.sidebar-title::after {
  content: ''; /* 伪元素内容为空 */
  position: absolute; /* 绝对定位 */
  bottom: 0; /* 定位到底部 */
  left: 0; /* 定位到左侧 */
  width: 30px; /* 宽度 */
  height: 3px; /* 高度 */
  background: linear-gradient(90deg, #8B0000, #FF0000); /* 渐变背景 */
  border-radius: 3px; /* 圆角 */
}

/* 活动项样式 */
.event-item {
  display: flex; /* Flex 布局 */
  padding: 15px 0; /* 内边距 */
  border-bottom: 1px solid #eee; /* 底部边框 */
  cursor: pointer; /* 鼠标指针样式 */
}

/* 最后一个活动项去除底部边框 */
.event-item:last-child {
  border-bottom: none; /* 无边框 */
}

/* 活动项悬停时标题颜色变化 */
.event-item:hover .event-title {
  color: #3a7bd5; /* 字体颜色 */
}

/* 活动日期样式 */
.event-date {
  width: 50px; /* 固定宽度 */
  height: 50px; /* 固定高度 */
  background: linear-gradient(135deg, #8B0000, #FF0000);/* 渐变背景 */
  border-radius: 8px; /* 圆角 */
  display: flex; /* Flex 布局 */
  flex-direction: column; /* 垂直方向排列 */
  justify-content: center; /* 垂直居中 */
  align-items: center; /* 水平居中 */
  color: white; /* 字体颜色 */
  margin-right: 15px; /* 右侧外边距 */
  flex-shrink: 0; /* 禁止收缩 */
}

/* 活动日期中的日样式 */
.event-day {
  font-size: 18px; /* 字体大小 */
  font-weight: bold; /* 字体粗细 */
  line-height: 1; /* 行高 */
}

/* 活动日期中的月样式 */
.event-month {
  font-size: 16px; /* 字体大小 */
  line-height: 1; /* 行高 */
}

/* 活动内容区域样式 */
.event-content {
  flex: 1; /* 占据剩余空间 */
}

/* 活动标题样式 */
.event-title {
  font-size: 15px; /* 字体大小 */
  font-weight: 500; /* 字体粗细 */
  margin: 0 0 8px 0; /* 外边距 */
  color: #333; /* 字体颜色 */
  transition: color 0.3s; /* 颜色过渡动画 */
}

/* 活动地点样式 */
.event-location {
  font-size: 13px; /* 字体大小 */
  color: #999; /* 字体颜色 */
  margin: 0; /* 外边距 */
}

/* 文化小知识项样式 */
.knowledge-item {
  padding: 15px 0; /* 内边距 */
}

/* 文化小知识答案样式 */
.knowledge-answer {
  font-size: 13px; /* 字体大小 */
  color: #666; /* 字体颜色 */
  line-height: 1.6; /* 行高 */
  margin: 0; /* 外边距 */
}
</style>
