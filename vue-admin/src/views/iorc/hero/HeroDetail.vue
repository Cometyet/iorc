<template>
  <vxe-modal title="英雄详情" v-model="open" width="50%" show-maximize showFooter resize>
    <el-descriptions
        :column="2"
        border
    >
      <el-descriptions-item>
        <template #label>
          姓名
        </template>
        {{ hero.name }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          人物简介
        </template>
        {{ hero.intro }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          位置
        </template>
        {{ hero.location }}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          照片
        </template>
        <image-preview :src="hero.image" :width="50" :height="50"/>
      </el-descriptions-item>
    </el-descriptions>
    <br>
    <el-table height="40vh" :data="hero.heroContributionList">
      <el-table-column label="序号" align="center" type="index" width="50"/>
      <el-table-column label="贡献内容" prop="content"/>
    </el-table>
  </vxe-modal>
</template>

<script setup>
import {ref, defineExpose} from 'vue'
import {getHero} from "@/api/iorc/hero.js";

const open = ref(false)

//英雄数据
const hero = ref({})

//父组件调用方法
const handleOpen = (heroId) => {
  getHero(heroId).then(res => {
    hero.value = res.data
    open.value = true
  })
}

//暴露方法
defineExpose({
  handleOpen
})
</script>

<style scoped>

</style>
