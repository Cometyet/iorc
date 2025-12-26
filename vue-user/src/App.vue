<template>
  <router-view />
  <CustomerServiceChat />

</template>

<script setup>
import CustomerServiceChat from "@/components/CustomerService/Chat.vue";
import useSettingsStore from '@/store/modules/settings'
import { handleThemeStyle } from '@/utils/theme'

onMounted(() => {
  nextTick(() => {
    // 初始化主题样式
    handleThemeStyle(useSettingsStore().theme)
  })
})
</script>
