<script setup>

</script>


<template>
  <el-container class="layout-container">

    <!-- 左侧导航 -->
    <el-aside width="220px" class="sidebar">
      <div class="logo">
        <h2>Research Management</h2>
        <span>EXPERIMENT PLATFORM</span>
      </div>

      <div class="menu-title">MENU</div>

      <el-menu
        router
        default-active="/dashboard"
        background-color="#182538"
        text-color="#B6C2D1"
        active-text-color="#FFFFFF"
      >
        <el-menu-item index="/dashboard">
          <el-icon><DataBoard /></el-icon>
          <span>Dashboard</span>
        </el-menu-item>

        <el-menu-item index="/datasets">
          <el-icon><Coin /></el-icon>
          <span>Dataset</span>
        </el-menu-item>

        <el-menu-item index="/experiments">
          <el-icon><Files /></el-icon>
          <span>Experiment</span>
        </el-menu-item>

        <el-menu-item index="/metrics">
          <el-icon><TrendCharts /></el-icon>
          <span>Metric</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 右侧区域 -->
    <el-container>
      <el-header class="top-header">
        <span>Research Management System</span>
      </el-header>

      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>

  </el-container>
</template>

<style scoped>
.layout-container {
  height: 100vh;
  overflow: hidden;
}

/* 左侧菜单 */
.sidebar {
  background-color: #182538;
  color: white;
}

.logo {
  padding: 25px 18px;
}

.logo h2 {
  margin: 0;
  font-size: 19px;
  font-weight: 600;
  color: #FFFFFF;
  letter-spacing: 0.3px;
}

.logo span {
  display: block;
  margin-top: 9px;
  color: #91A1B5;
  font-size: 11px;
  letter-spacing: 1.5px;
}

.menu-title {
  padding: 10px 22px;
  color: #718198;
  font-size: 11px;
  letter-spacing: 2px;
}

.sidebar :deep(.el-menu) {
  border-right: none;
  padding: 0 10px;
}

.sidebar :deep(.el-menu-item) {
  margin: 5px 0;
  border-radius: 6px;
}

.sidebar :deep(.el-menu-item.is-active) {
  background-color: #315B91;
}

.sidebar :deep(.el-menu-item:hover) {
  background-color: #293C54;
}

/* 顶部标题栏 */
.top-header {
  height: 64px;
  display: flex;
  align-items: center;

  background-color: #182538;
  border-bottom: 1px solid #304158;

  font-size: 17px;
  font-weight: 600;
  color: #FFFFFF;
}

/* 页面主体 */
.main-content {
  background-color: #F3F6FA;
  padding: 28px;
  overflow-y: auto;
}
</style>
