
<script setup>
import { ref, computed, onMounted } from 'vue'
import { getExperiments } from '@/api/experiment'
import { ElMessage } from 'element-plus'

const experiments = ref([])
const loading = ref(false)

// 统计实验数量
const totalExperiments = computed(() => experiments.value.length)

const runningExperiments = computed(() =>
  experiments.value.filter(item => item.status === 'running').length
)

const completedExperiments = computed(() =>
  experiments.value.filter(item => item.status === 'completed').length
)

const pendingExperiments = computed(() =>
  experiments.value.filter(item => item.status === 'pending').length
)

// 最近的实验
const recentExperiments = computed(() => {
  return [...experiments.value]
    .sort((a, b) => {
      return new Date(b.createdAt || 0) - new Date(a.createdAt || 0)
    })
    .slice(0, 5)
})

// 获取实验数据
const loadExperiments = async () => {
  loading.value = true

  try {
    const data = await getExperiments()
    experiments.value = data || []
  } catch (error) {
    console.error(error)
    ElMessage.error('Failed to load experiment data')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadExperiments()
})
</script>

<template>
  <div class="dashboard">
    <div class="page-header">
      <div>
        <h2>Dashboard</h2>
        <p>Welcome to Research Management System</p>
      </div>

      <el-button type="primary" @click="loadExperiments">
        Refresh
      </el-button>
    </div>

    <!-- Statistics -->
    <el-row :gutter="20" class="statistics">
      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Total Experiments</div>
          <div class="stat-value">{{ totalExperiments }}</div>
          <div class="stat-description">All experiments</div>
        </el-card>
      </el-col>

      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Running</div>
          <div class="stat-value running">{{ runningExperiments }}</div>
          <div class="stat-description">Currently running</div>
        </el-card>
      </el-col>

      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Completed</div>
          <div class="stat-value completed">{{ completedExperiments }}</div>
          <div class="stat-description">Successfully completed</div>
        </el-card>
      </el-col>

      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Pending</div>
          <div class="stat-value pending">{{ pendingExperiments }}</div>
          <div class="stat-description">Waiting to start</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- Recent Experiments -->
    <el-card class="recent-card" shadow="hover">
      <template #header>
        <div class="card-header">
          <span>Recent Experiments</span>
          <el-tag type="info">{{ recentExperiments.length }} records</el-tag>
        </div>
      </template>

      <el-table
        :data="recentExperiments"
        v-loading="loading"
        stripe
        style="width: 100%"
        empty-text="No experiments available"
      >
        <el-table-column prop="experimentName" label="Experiment Name" min-width="180" />

        <el-table-column prop="method" label="Method" width="120" />

        <el-table-column prop="status" label="Status" width="130">
          <template #default="scope">
            <el-tag
              :type="{
                pending: 'info',
                running: 'warning',
                completed: 'success',
                failed: 'danger'
              }[scope.row.status] || 'info'"
            >
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="createdAt" label="Created At" min-width="180" />
      </el-table>
    </el-card>
  </div>
</template>

<style scoped>
.dashboard {
  width: 100%;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-header h2 {
  margin: 0 0 8px;
  font-size: 24px;
  color: #303133;
}

.page-header p {
  margin: 0;
  color: #909399;
  font-size: 14px;
}

.statistics {
  margin-bottom: 24px;
}

.stat-title {
  color: #909399;
  font-size: 14px;
}

.stat-value {
  margin: 16px 0 8px;
  font-size: 30px;
  font-weight: 600;
  color: #303133;
}

.stat-value.running {
  color: #e6a23c;
}

.stat-value.completed {
  color: #67c23a;
}

.stat-value.pending {
  color: #909399;
}

.stat-description {
  color: #c0c4cc;
  font-size: 12px;
}

.recent-card {
  margin-bottom: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}
</style>
