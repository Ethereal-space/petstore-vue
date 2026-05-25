<template>
  <el-container style="height: 100vh;">
    <AppSidebar />
    <el-container>
      <el-header style="display: flex; align-items: center; justify-content: space-between; border-bottom: 1px solid #e6e6e6; background: #fff;">
        <span style="font-size: 18px; font-weight: 600;">JPetStore 管理后台</span>
        <div style="display: flex; align-items: center; gap: 16px;">
          <span style="color: #666;">{{ username }}</span>
          <el-button type="danger" size="small" @click="handleLogout">退出</el-button>
        </div>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import AppSidebar from './AppSidebar.vue'

const router = useRouter()
const username = ref(sessionStorage.getItem('username') || '')

function handleLogout() {
  sessionStorage.removeItem('username')
  router.push('/login')
}
</script>
