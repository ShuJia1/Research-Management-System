
<script setup>
import { ref, computed, onMounted } from 'vue'
import { getMetrics, addMetric, deleteMetric } from '@/api/metric'
import { getExperiments } from '@/api/experiment'
import { ElMessage, ElMessageBox } from 'element-plus'

const metrics = ref([])
const experiments = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const saving = ref(false)

const defaultForm = () => ({
  experimentId: null,
  metricName: 'FID',
  metricValue: null
})

const form = ref(defaultForm())

// 统计数据
const totalRecords = computed(() => metrics.value.length)

const metricTypes = computed(() =>
  new Set(metrics.value.map(item => item.metricName)).size
)

// 指标名称列表
const metricNames = computed(() =>
  [...new Set(metrics.value.map(item => item.metricName))]
)

// 最近的指标记录
const recentMetrics = computed(() => metrics.value.slice(0, 5))

// 加载指标和实验数据
const loadData = async () => {
  loading.value = true

  try {
    const [metricData, experimentData] = await Promise.all([
      getMetrics(),
      getExperiments()
    ])

    metrics.value = metricData || []
    experiments.value = experimentData || []
  } catch (error) {
    console.error(error)
    ElMessage.error('Failed to load metric data')
  } finally {
    loading.value = false
  }
}

// 根据实验 ID 获取实验名称
const getExperimentName = (id) => {
  const experiment = experiments.value.find(item => item.id === id)
  return experiment?.experimentName || `Experiment #${id}`
}

// 打开新增弹窗
const openAddDialog = () => {
  form.value = defaultForm()
  dialogVisible.value = true
}

// 新增指标
const handleAdd = async () => {
  if (!form.value.experimentId) {
    ElMessage.warning('Please select an experiment')
    return
  }

  if (!form.value.metricName.trim()) {
    ElMessage.warning('Please enter a metric name')
    return
  }

  if (form.value.metricValue === null || form.value.metricValue === '') {
    ElMessage.warning('Please enter a metric value')
    return
  }

  if (!Number.isFinite(Number(form.value.metricValue))) {
    ElMessage.warning('Metric value must be a valid number')
    return
  }

  saving.value = true

  try {
    await addMetric({
      experimentId: form.value.experimentId,
      metricName: form.value.metricName.trim(),
      metricValue: Number(form.value.metricValue)
    })

    ElMessage.success('Metric added successfully')
    dialogVisible.value = false
    await loadData()
  } catch (error) {
    console.error(error)
    ElMessage.error('Failed to add metric')
  } finally {
    saving.value = false
  }
}

// 删除指标
const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm(
      'Are you sure you want to delete this metric record?',
      'Confirm',
      { type: 'warning' }
    )

    await deleteMetric(id)
    ElMessage.success('Metric deleted successfully')
    await loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error(error)
      ElMessage.error('Failed to delete metric')
    }
  }
}

// 获取指标对应的实验结果
const getMetricChartData = (name) => {
  return metrics.value
    .filter(item => item.metricName === name)
    .map(item => ({
      experiment: getExperimentName(item.experimentId),
      value: Number(item.metricValue)
    }))
}

onMounted(loadData)
</script>

<template>
  <div class="metric-page">
    <div class="page-header">
      <div>
        <h2>Metric Analysis</h2>
        <p>Analyze and compare experiment evaluation metrics.</p>
      </div>

      <div class="header-actions">
        <el-button @click="loadData">Refresh</el-button>
        <el-button type="primary" @click="openAddDialog">
          Add Metric
        </el-button>
      </div>
    </div>

    <!-- Statistics -->
    <el-row :gutter="20" class="statistics">
      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Total Records</div>
          <div class="stat-value">{{ totalRecords }}</div>
        </el-card>
      </el-col>

      <el-col :xs="12" :sm="12" :md="6">
        <el-card shadow="hover">
          <div class="stat-title">Metric Types</div>
          <div class="stat-value">{{ metricTypes }}</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- Metric Records -->
    <el-card shadow="hover" class="metric-card">
      <template #header>
        <div class="card-header">
          <span>Metric Records</span>
          <el-tag type="info">{{ totalRecords }} records</el-tag>
        </div>
      </template>

      <el-table
        :data="metrics"
        v-loading="loading"
        stripe
        style="width: 100%"
        empty-text="No metric records available"
      >
        <el-table-column prop="id" label="ID" width="70" />

        <el-table-column label="Experiment" min-width="180">
          <template #default="scope">
            {{ getExperimentName(scope.row.experimentId) }}
          </template>
        </el-table-column>

        <el-table-column prop="metricName" label="Metric" width="120" />

        <el-table-column prop="metricValue" label="Value" width="130" />

        <el-table-column prop="createdAt" label="Created At" min-width="180" />

        <el-table-column label="Actions" width="100" fixed="right">
          <template #default="scope">
            <el-button
              type="danger"
              link
              @click="handleDelete(scope.row.id)"
            >
              Delete
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>


    <!-- Metric Overview -->
    <el-card shadow="hover" class="metric-card">
      <template #header>
        <span>Metric Overview</span>
      </template>

      <el-row :gutter="20">
        <el-col
          v-for="name in metricNames"
          :key="name"
          :xs="24"
          :sm="12"
          class="overview-col"
        >
          <div class="metric-overview">
            <div class="overview-header">
              <h3>{{ name }}</h3>
              <el-tag type="info">
                {{ metrics.filter(item => item.metricName === name).length }} records
              </el-tag>
            </div>

            <div class="overview-hint">
              {{ name.toUpperCase() === 'FID'
              ? 'Lower is better'
              : name.toUpperCase() === 'SSIM'
                ? 'Higher is better'
                : 'Metric values' }}
            </div>

            <div
              v-for="item in metrics.filter(
            record => record.metricName === name
          )"
              :key="item.id"
              class="overview-record"
            >
          <span class="experiment-name">
            {{ getExperimentName(item.experimentId) }}
          </span>

              <span class="metric-number">
            {{ item.metricValue }}
          </span>
            </div>
          </div>
        </el-col>
      </el-row>

      <el-empty
        v-if="metricNames.length === 0"
        description="No metric data available"
      />
    </el-card>


    <!-- Add Metric Dialog -->
    <el-dialog
      v-model="dialogVisible"
      title="Add Metric Record"
      width="500px"
    >
      <el-form label-position="top">
        <el-form-item label="Experiment" required>
          <el-select
            v-model="form.experimentId"
            placeholder="Select an experiment"
            style="width: 100%"
          >
            <el-option
              v-for="item in experiments"
              :key="item.id"
              :label="item.experimentName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="Metric Name" required>
          <el-select
            v-model="form.metricName"
            allow-create
            filterable
            default-first-option
            placeholder="Select or enter a metric"
            style="width: 100%"
          >
            <el-option label="FID" value="FID" />
            <el-option label="SSIM" value="SSIM" />
            <el-option label="PSNR" value="PSNR" />
            <el-option label="LPIPS" value="LPIPS" />
          </el-select>
        </el-form-item>

        <el-form-item label="Metric Value" required>
          <el-input-number
            v-model="form.metricValue"
            :precision="6"
            :step="0.01"
            style="width: 100%"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button
          type="primary"
          :loading="saving"
          @click="handleAdd"
        >
          Save
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.metric-page {
  width: 100%;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  gap: 16px;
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

.header-actions {
  display: flex;
  gap: 10px;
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

.metric-card {
  margin-bottom: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}



.metric-section h4 {
  margin: 0 0 16px;
  font-size: 16px;
}


.overview-col {
  margin-bottom: 16px;
}

.metric-overview {
  height: 100%;
  padding: 20px;
  background: #f8f9fb;
  border-radius: 8px;
}

.overview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.overview-header h3 {
  margin: 0;
  font-size: 20px;
  color: #303133;
}

.overview-hint {
  margin: 12px 0 20px;
  color: #909399;
  font-size: 13px;
}

.overview-record {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-top: 1px solid #ebeef5;
  gap: 12px;
}

.experiment-name {
  color: #606266;
  font-size: 13px;
}

.metric-number {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}


.experiment-name {
  color: #606266;
  font-size: 13px;
}

.metric-number {
  text-align: right;
  font-weight: 600;
  font-size: 13px;
}

@media (max-width: 768px) {
  .page-header {
    align-items: flex-start;
  }


}
</style>
