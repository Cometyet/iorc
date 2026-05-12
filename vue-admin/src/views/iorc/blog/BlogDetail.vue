<template>
  <vxe-modal
    :title="blogData.title"
    v-model="dialogVisible"
    v-if="dialogVisible"
    :loading="loading"
    width="70%"
    showFooter
    esc-closable
    show-zoom
    resize
    transfer
    :mask="false">
    
    <div style="height: 65vh; overflow-y: auto; padding: 10px;">
      <el-card class="box-card" shadow="hover" :body-style="{ padding: '20px' }">
        <div class="ql-container ql-snow" style="border: 1px solid #fff">
          <div class="ql-editor" style="font-size: 16px; line-height: 1.8;">
            <div v-html="blogData.content"></div>
          </div>
        </div>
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

/* 强制滚动条样式 */
::v-deep .vxe-modal--wrapper .vxe-modal--body {
  overflow-y: auto !important;
  padding: 0 !important;
  height: 100% !important;
}

.ql-editor {
  min-height: 100%;
  padding-bottom: 20px;
}
</style>