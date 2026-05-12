<template>
  <div class="app-container">
    <!-- 顶部搜索 -->
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="项目名称" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入项目名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类别" prop="category">
        <el-input
          v-model="queryParams.category"
          placeholder="请输入类别"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="保护级别" prop="level">
        <el-select style="width: 200px;" v-model="queryParams.level" placeholder="请选择保护级别">
          <el-option
              v-for="item in levelOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
          />
        </el-select>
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
              border v-loading="loading" :data="resourcesList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" type="index" :index="indexMethod" />
      <el-table-column label="项目名称" align="center" prop="title" />
      <el-table-column label="项目简介" align="center" prop="description" />
      <el-table-column label="详细介绍" align="center" prop="detailDescription" show-overflow-tooltip>
        <template #default="scope">
          {{ stripHtml(scope.row.detailDescription) }}
        </template>
      </el-table-column>
      <el-table-column label="图片" align="center" prop="image" width="100">
        <template #default="scope">
          <image-preview :src="scope.row.image" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="所在地" align="center" prop="location" />
      <el-table-column label="类别" align="center" prop="category" />
      <el-table-column label="保护级别" align="center" prop="level">
        <template #default="scope">
          <el-tag v-if="scope.row.level === '市级'" type="success">{{ scope.row.level }}</el-tag>
          <el-tag v-if="scope.row.level === '省级'" type="warning">{{ scope.row.level }}</el-tag>
          <el-tag v-if="scope.row.level === '国家级'" type="danger">{{ scope.row.level }}</el-tag>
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

    <!-- 添加或修改红色资源对话框 -->
    <vxe-modal :title="title" v-model="open" width="50%" show-maximize showFooter resize>
      <el-form ref="resourcesRef" :model="form" :rules="rules" label-width="80px">
        <el-card>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="项目名称" prop="title">
                <el-input v-model="form.title" placeholder="请输入项目名称"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="项目简介" prop="description">
                <el-input v-model="form.description" placeholder="请输入项目简介"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="保护级别" prop="level">
                <el-select v-model="form.level" placeholder="请选择保护级别">
                  <el-option
                      v-for="item in levelOptions"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="类别" prop="category">
                <el-input v-model="form.category" placeholder="请输入类别"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="所在地" prop="location">
                <el-input type="textarea" :rows="6" v-model="form.location" placeholder="请输入所在地"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="图片" prop="image">
                <image-upload v-model="form.image"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item label="详细介绍">
            <editor v-model="form.detailDescription" :min-height="192"/>
          </el-form-item>
        </el-card>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </vxe-modal>
  </div>
</template>

<script setup name="Resources">
import { listResources, getResources, delResources, addResources, updateResources } from "@/api/iorc/resources"
import {getToken} from "@/utils/auth.js";
const baseURL = import.meta.env.VITE_APP_BASE_API

const { proxy } = getCurrentInstance()


const resourcesList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const selectedRow = ref(null)

//保护级别选择项
const levelOptions = [
  {
    value: '市级',
    label: '市级',
  },
  {
    value: '省级',
    label: '省级',
  },
  {
    value: '国家级',
    label: '国家级',
  },
]

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: null,
    category: null,
    status: null,
  },
  rules: {
    title: [
      { required: true, message: "项目名称不能为空", trigger: "blur" }
    ],
    description: [
      { required: true, message: "项目简介不能为空", trigger: "blur" }
    ],
    detailDescription: [
      { required: true, message: "详细介绍不能为空", trigger: "blur" }
    ],
    image: [
      { required: true, message: "图片不能为空", trigger: "blur" }
    ],
    location: [
      { required: true, message: "所在地不能为空", trigger: "blur" }
    ],
    category: [
      { required: true, message: "类别不能为空", trigger: "blur" }
    ],
    level: [
      { required: true, message: "保护级别不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

// 去除HTML标签，只显示纯文本
const stripHtml = (html) => {
  if (!html) return ''
  const temp = document.createElement('div')
  temp.innerHTML = html
  return temp.textContent || temp.innerText || ''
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

/** 查询红色资源列表 */
const getList = () => {
  loading.value = true
  listResources(queryParams.value).then(response => {
    resourcesList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
const cancel = () => {
  open.value = false
  reset()
}

// 表单重置
const reset = () => {
  form.value = {
    resourcesId: null,
    title: null,
    description: null,
    detailDescription: null,
    image: null,
    location: null,
    category: null,
    level: null,
    createTime: null
  }
  proxy.resetForm("resourcesRef")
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
  ids.value = selection.map(item => item.resourcesId)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset()
  open.value = true
  title.value = "添加红色资源"
}

/** 修改按钮操作 */
const handleUpdate = (row) => {
  reset()
  const _resourcesId = row.resourcesId || ids.value
  getResources(_resourcesId).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改红色资源"
  })
}

/** 提交按钮 */
const submitForm = () => {
  proxy.$refs["resourcesRef"].validate(valid => {
    if (valid) {
      if (form.value.resourcesId != null) {
        updateResources(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addResources(form.value).then(response => {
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
  const _resourcesIds = row.resourcesId || ids.value
  proxy.$modal.confirm('是否确认删除该项数据？').then(function() {
    return delResources(_resourcesIds)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy.download('iorc/resources/export', {
    ...queryParams.value
  }, `resources_${new Date().getTime()}.xlsx`)
}

getList()
</script>
