<template>
  <div class="home-container">
    <el-container>
      <el-aside width="200px" class="sidebar">
        <div class="logo">停车场管理系统</div>
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          router
        >
          <el-menu-item index="/home">
            <el-icon><HomeFilled /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          <el-menu-item index="/home/parking-map">
            <el-icon><Location /></el-icon>
            <span>停车场地图</span>
          </el-menu-item>
          <el-menu-item index="/home/reports">
            <el-icon><Document /></el-icon>
            <span>报表统计</span>
          </el-menu-item>
          <el-menu-item index="/home/cashier">
            <el-icon><Wallet /></el-icon>
            <span>收费管理</span>
          </el-menu-item>
          <el-menu-item index="/home/parking-records">
            <el-icon><List /></el-icon>
            <span>停车记录</span>
          </el-menu-item>
          <el-menu-item index="/home/members">
            <el-icon><User /></el-icon>
            <span>会员管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="header">
          <div class="header-content">
            <span class="username">{{ userStore.username }}</span>
            <el-button type="text" @click="handleLogout">退出登录</el-button>
          </div>
        </el-header>
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { HomeFilled, Location, Document, Wallet, List, User } from '@element-plus/icons-vue'
import { useUserStore } from '../../core/store/modules/userStore'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped lang="scss">
.home-container {
  width: 100%;
  height: 100vh;

  .el-container {
    height: 100%;
  }

  .sidebar {
    background-color: #304156;
    color: #fff;

    .logo {
      height: 60px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 18px;
      font-weight: bold;
      border-bottom: 1px solid #1f2d3d;
    }

    .sidebar-menu {
      border-right: none;
      background-color: #304156;

      :deep(.el-menu-item) {
        color: #bfcbd9;

        &:hover {
          background-color: #263445;
        }

        &.is-active {
          background-color: #409eff;
          color: #fff;
        }
      }
    }
  }

  .header {
    background-color: #fff;
    border-bottom: 1px solid #e6e6e6;
    display: flex;
    align-items: center;
    justify-content: flex-end;
    padding: 0 20px;

    .header-content {
      display: flex;
      align-items: center;
      gap: 20px;
    }

    .username {
      font-size: 14px;
      color: #333;
    }
  }

  .main-content {
    background-color: #f0f2f5;
    padding: 20px;
  }
}
</style>
