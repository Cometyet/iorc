<template>
  <div class="app-container">
    <!-- 顶部搜索 -->
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类别" prop="category">
        <el-select style="width: 200px;"  v-model="queryParams.category" placeholder="请选择类别" clearable>
          <el-option
            v-for="dict in blog_cat"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建人用户ID" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入创建人用户ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 顶部按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="CircleCheck"
          :disabled="approveDisabled"
          @click="handleApprove"
        >通过</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="CircleClose"
          :disabled="blockDisabled"
          @click="handleBlock"
        >屏蔽</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 表格 -->
    <el-table @row-click="clickRow" ref="table" highlight-current-row
              border v-loading="loading" :data="blogList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" type="index" :index="indexMethod" />
      <el-table-column show-overflow-tooltip label="标题" align="center" prop="title" >
        <template #default="scope">
          <el-button link @click="handleBlogDetail(scope.row)">
            <el-link type="primary">{{ scope.row.title }}</el-link>
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="封面" align="center" prop="cover" width="100">
        <template #default="scope">
          <image-preview :src="scope.row.cover" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="内容" align="center" prop="content" show-overflow-tooltip>
        <template #default="scope">
          {{ stripHtml(scope.row.content) }}
        </template>
      </el-table-column>

      <el-table-column label="类别" align="center" prop="category">
        <template #default="scope">
          <dict-tag :options="blog_cat" :value="scope.row.category"/>
        </template>
      </el-table-column>
      <el-table-column label="观看量" align="center" prop="views" />
      <el-table-column label="点赞数" align="center" prop="blogLikeCount"/>
      <el-table-column label="收藏数" align="center" prop="collectCount"/>
      <el-table-column label="评论数" align="center" prop="commentCount"/>
      <el-table-column label="创建人" align="center" prop="nickName" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.status === '1'" type="warning">待审核</el-tag>
          <el-tag v-else-if="scope.row.status === '2'" type="danger">已屏蔽</el-tag>
          <el-tag v-else type="success">正常</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页组件 -->
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改博客对话框 -->
    <vxe-modal :title="title" v-model="open" width="60%" show-maximize showFooter resize>
      <el-card>
      <el-form ref="blogRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="类别" prop="category">
              <el-select v-model="form.category" placeholder="请选择类别">
                <el-option
                    v-for="dict in blog_cat"
                    :key="dict.value"
                    :label="dict.label"
                    :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="封面" prop="cover">
          <image-upload v-model="form.cover"/>
        </el-form-item>
        <el-form-item label="内容">
          <editor v-model="form.content" :height="300"/>
        </el-form-item>
      </el-form>
      </el-card>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </vxe-modal>

    <!-- 博客详情弹窗组件 -->
    <BlogDetail ref="blogDetail"/>
  </div>
</template>

<script setup name="Blog">
import { listBlog, getBlog, delBlog, addBlog, updateBlog, changeBlogStatus } from "@/api/iorc/blog"
import {getToken} from "@/utils/auth.js";
import BlogDetail from "./BlogDetail.vue";
const baseURL = import.meta.env.VITE_APP_BASE_API

const { proxy } = getCurrentInstance()
const { blog_cat } = proxy.useDict('blog_cat')

// 去除HTML标签并截取部分内容(最多50个字符)
const stripHtml = (html) => {
  if (!html) return ''
  const temp = document.createElement('div')
  temp.innerHTML = html
  const text = temp.textContent || temp.innerText || ''
  return text.length > 50 ? text.substring(0, 50) + '...' : text
}

const blogList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const selectedRow = ref(null)
const selectedRows = ref([])
const blogDetail = ref(null);
const currentRow = computed(() => selectedRows.value.length === 1 ? selectedRows.value[0] : null)
const approveDisabled = computed(() => {
  const row = currentRow.value
  if (!row) return true
  return row.status === '0' || row.status == null
})
const blockDisabled = computed(() => {
  const row = currentRow.value
  if (!row) return true
  return row.status === '2'
})

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: null,
    category: null,
    userId: null,
  },
  rules: {
    title: [
      { required: true, message: "标题不能为空", trigger: "blur" }
    ],
    cover: [
      { required: true, message: "封面不能为空", trigger: "blur" }
    ],
    content: [
      { required: true, message: "内容不能为空", trigger: "blur" }
    ],
    category: [
      { required: true, message: "类别不能为空", trigger: "change" }
    ],
  },
})

const { queryParams, form, rules } = toRefs(data)



//打开博客详情弹窗
const handleBlogDetail = (row) => {
  blogDetail.value.handleOpen(row);
}

//点击行 获取行
const clickRow = (row) => {
  selectedRow.value = row; // 更新选中的行
  const table = proxy.$refs.table;
  // 清除所有已选中的行
  table.clearSelection();
  // 选中当前点击的行
  table.toggleRowSelection(row, true);
}

/** 自定义序号 */
const indexMethod = (index) => {
  let pageNum = queryParams.value.pageNum - 1;
  if((pageNum!==-1 && pageNum!==0)){
    return (index + 1) + (pageNum  * queryParams.value.pageSize);
  }else{
    return (index + 1)
  }
}

/** 查询博客列表 */
const getList = () => {
  loading.value = true
  listBlog(queryParams.value).then(response => {
    blogList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

const handleApprove = () => {
  const row = currentRow.value
  if (!row) return
  proxy.$modal.confirm('确认将该内容设为通过并展示？').then(() => {
    return changeBlogStatus({ blogId: row.blogId, status: '0' })
  }).then(() => {
    proxy.$modal.msgSuccess('操作成功')
    getList()
  }).catch(() => {})
}

const handleBlock = () => {
  const row = currentRow.value
  if (!row) return
  proxy.$modal.confirm('确认屏蔽该内容？').then(() => {
    return changeBlogStatus({ blogId: row.blogId, status: '2' })
  }).then(() => {
    proxy.$modal.msgSuccess('操作成功')
    getList()
  }).catch(() => {})
}

// 取消按钮
const cancel = () => {
  open.value = false
  reset()
}

// 表单重置
const reset = () => {
  form.value = {
    blogId: null,
    title: null,
    cover: null,
    content: null,
    category: null,
    views: null,
    userId: null,
    createTime: null,
    commentCount: null,
    blogLikeCount: null,
    collectCount: null,
    nickName: null,

  }
  proxy.resetForm("blogRef")
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
const handleSelectionChange = (selection) => {
  ids.value = selection.map(item => item.blogId)
  selectedRows.value = selection
  selectedRow.value = selection.length === 1 ? selection[0] : null
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset()
  open.value = true
  title.value = "添加博客"
}

/** 修改按钮操作 */
const handleUpdate = (row) => {
  reset()
  const _blogId = row.blogId || ids.value
  getBlog(_blogId).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改博客"
  })
}

/** 提交按钮 */
const submitForm = () => {
  proxy.$refs["blogRef"].validate(valid => {
    if (valid) {
      if (form.value.blogId != null) {
        updateBlog(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addBlog(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
const handleDelete = (row) => {
  const _blogIds = row.blogId || ids.value
  proxy.$modal.confirm('是否确认删除该项数据？').then(function() {
    return delBlog(_blogIds)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy.download('fast/blog/export', {
    ...queryParams.value
  }, `blog_${new Date().getTime()}.xlsx`)
}

getList()
</script>
