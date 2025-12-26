<template>
  <vxe-modal
    :title="blogData.title"
    v-model="dialogVisible"
    v-if="dialogVisible"
    :loading="loading"
    width="60%" 
    showFooter 
    esc-closable 
    show-zoom 
    resize>
    
    <div style="height: 69vh; overflow-y: auto;">
      <el-card class="box-card" shadow="never" :body-style="{ padding: '10px',backgroundColor: '#bfcdda' }">
        <!-- 博客信息 -->
        <el-card class="box-card" shadow="hover">
          <div class="ql-container ql-snow" style="border: 1px solid #fff">
            <div class="ql-editor" style="font-size: 16px">
              <div v-html="blogData.content"></div>
            </div>
          </div>
        </el-card>
      </el-card>
    </div>
    
    <template #footer>
      <div align="center" class="dialog-footer dialog-footer-center">
        <el-button @click="dialogVisible = false">关闭</el-button>
      </div>
    </template>
  </vxe-modal>
</template>

<script setup>
import { ref } from 'vue'
import { getBlog } from "@/api/iorc/blog"

const loading = ref(false)
const blogData = ref({})
const blogId = ref(null)
const dialogVisible = ref(false)

// 打开博客详情
const handleOpen = (row) => {
  loading.value = true
  blogId.value = row.blogId
  dialogVisible.value = true
  getDetail()
  
  setTimeout(() => {
    loading.value = false
  }, 1000)
}

// 获取详情数据
const getDetail = () => {
  const id = blogId.value
  getBlog(id).then(res => {
    blogData.value = res.data
  })
}

// 暴露方法给父组件
defineExpose({
  handleOpen
})
</script>

<style scoped>
.right-align-label {
  text-align: right;
}
</style>