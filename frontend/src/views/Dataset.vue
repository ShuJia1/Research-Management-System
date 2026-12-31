
<script setup>
import { ref, computed, onMounted } from 'vue'
import { getDatasets } from '@/api/dataset'
import { ElMessage } from 'element-plus'

const datasets = ref([])
const loading = ref(false)

// 数据集总数
const totalDatasets = computed(() => datasets.value.length)

// 图片总数
const totalImages = computed(() =>
  datasets.value.reduce((sum, item) => sum + (item.imageCount || 0), 0)
)

// 获取数据集
const loadDatasets = async () => {
  loading.value = true

  try {
    const data = await getDatasets()
    datasets.value = data || []
  } catch (error) {
    console.error(error)
    ElMessage.error('Failed to load datasets')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDatasets()
})
</script>

<template>
  <div class="dataset-page">
    <div class="page-header">
      <div>
        <h2>Dataset Management</h2>
        <p>Manage and explore your research datasets.</p>
      </div>

      <el-button type="primary" @click="loadDatasets">
        Refresh
      </el-button>
    </div>

    <!-- Statistics -->
    <el-row :gutter="20" class="statistics">
      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Total Datasets</div>
          <div class="stat-value">{{ totalDatasets }}</div>
        </el-card>
      </el-col>

      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Total Images</div>
          <div class="stat-value">{{ totalImages.toLocaleString() }}</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- Dataset Table -->
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>Dataset List</span>
          <el-tag type="info">{{ totalDatasets }} datasets</el-tag>
        </div>
      </template>

      <el-table
        :data="datasets"
        v-loading="loading"
        stripe
        style="width: 100%"
        empty-text="No datasets available"
      >
        <el-table-column prop="id" label="ID" width="80" />

        <el-table-column
          prop="datasetName"
          label="Dataset Name"
          min-width="150"
        />

        <el-table-column
          prop="taskType"
          label="Task Type"
          min-width="180"
        />

        <el-table-column
          prop="imageCount"
          label="Image Count"
          width="130"
        />

        <el-table-column
          prop="description"
          label="Description"
          min-width="220"
        />
      </el-table>
    </el-card>
  </div>
</template>

<style scoped>
.dataset-page {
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
  margin-top: 16px;
  font-size: 30px;
  font-weight: 600;
  color: #303133;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}
</style>
