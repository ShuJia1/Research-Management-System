
<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getExperiments,
  addExperiment,
  updateExperimentStatus,
  deleteExperiment
} from '@/api/experiment'

// 实验列表
const experiments = ref([])
const loading = ref(false)

// 新增实验弹窗
const dialogVisible = ref(false)
const saving = ref(false)

// 表单数据
const defaultForm = () => ({
  experimentName: '',
  datasetId: null,
  method: '',
  status: 'pending',
  config: '{}'
})

const form = ref(defaultForm())

// 获取实验列表
const loadExperiments = async () => {
  loading.value = true

  try {
    experiments.value = await getExperiments()
  } catch (error) {
    ElMessage.error(error.message || '获取实验列表失败')
  } finally {
    loading.value = false
  }
}

// 打开新增弹窗
const openAddDialog = () => {
  form.value = defaultForm()
  dialogVisible.value = true
}

// 新增实验
const handleAdd = async () => {
  if (!form.value.experimentName.trim()) {
    ElMessage.warning('请输入实验名称')
    return
  }

  if (!form.value.method.trim()) {
    ElMessage.warning('请输入实验方法')
    return
  }

  if (!form.value.datasetId) {
    ElMessage.warning('请输入数据集 ID')
    return
  }
  // 检查 Configuration 是否为合法 JSON
  try {
    JSON.parse(form.value.config)
  } catch (error) {
    ElMessage.warning('Configuration 必须是合法的 JSON 格式')
    return
  }

  saving.value = true

  try {
    await addExperiment({
      ...form.value,
      datasetId: Number(form.value.datasetId)
    })

    ElMessage.success('实验新增成功')
    dialogVisible.value = false
    await loadExperiments()
  } catch (error) {
    ElMessage.error(error.message || '新增失败')
  } finally {
    saving.value = false
  }
}

// 修改实验状态
const handleStatusChange = async (row, status) => {
  const oldStatus = row.status

  try {
    await updateExperimentStatus(row.id, status)
    row.status = status
    ElMessage.success('状态修改成功')
  } catch (error) {
    row.status = oldStatus
    ElMessage.error(error.message || '状态修改失败')
    await loadExperiments()
  }
}

// 删除实验
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(
      `确定删除实验「${row.experimentName}」吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )

    await deleteExperiment(row.id)

    ElMessage.success('删除成功')
    await loadExperiments()
  } catch (error) {
    if (error !== 'cancel' && error !== 'close') {
      ElMessage.error(error.message || '删除失败')
    }
  }
}

// 状态显示
const getStatusType = (status) => {
  const types = {
    pending: 'info',
    running: 'warning',
    completed: 'success',
    failed: 'danger'
  }

  return types[status] || 'info'
}

// 页面统计
const totalExperiments = () => experiments.value.length

const completedExperiments = () =>
  experiments.value.filter(item => item.status === 'completed').length

const runningExperiments = () =>
  experiments.value.filter(item => item.status === 'running').length

// 页面加载时获取数据
onMounted(() => {
  loadExperiments()
})
</script>

<template>
  <div class="experiment-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div>
        <h2>Experiment Management</h2>
        <p>Manage and track your research experiments.</p>
      </div>

      <el-button type="primary" @click="openAddDialog">
        + New Experiment
      </el-button>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-container">
      <div class="stat-card">
        <span>Total Experiments</span>
        <h2>{{ totalExperiments() }}</h2>
      </div>

      <div class="stat-card">
        <span>Running</span>
        <h2>{{ runningExperiments() }}</h2>
      </div>

      <div class="stat-card">
        <span>Completed</span>
        <h2>{{ completedExperiments() }}</h2>
      </div>
    </div>

    <!-- 实验列表 -->
    <div class="table-container">
      <div class="table-header">
        <h3>Experiment List</h3>

        <el-button
          plain
          :loading="loading"
          @click="loadExperiments"
        >
          Refresh
        </el-button>
      </div>

      <el-table
        :data="experiments"
        v-loading="loading"
        stripe
        style="width: 100%"
        empty-text="No experiments found"
      >
        <el-table-column prop="id" label="ID" width="70" />

        <el-table-column
          prop="experimentName"
          label="Experiment Name"
          min-width="180"
        />

        <el-table-column
          prop="datasetId"
          label="Dataset ID"
          width="110"
        />

        <el-table-column
          prop="method"
          label="Method"
          min-width="130"
        />

        <el-table-column label="Status" width="150">
          <template #default="{ row }">
            <el-select
              :model-value="row.status"
              size="small"
              style="width: 120px"
              @change="value => handleStatusChange(row, value)"
            >
              <el-option label="Pending" value="pending" />
              <el-option label="Running" value="running" />
              <el-option label="Completed" value="completed" />
              <el-option label="Failed" value="failed" />
            </el-select>
          </template>
        </el-table-column>

        <el-table-column
          prop="createdAt"
          label="Created At"
          min-width="180"
        />

        <el-table-column label="Actions" width="100" fixed="right">
          <template #default="{ row }">
            <el-button
              type="danger"
              link
              @click="handleDelete(row)"
            >
              Delete
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 新增实验弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      title="Create New Experiment"
      width="520px"
    >
      <el-form
        :model="form"
        label-position="top"
      >
        <el-form-item label="Experiment Name" required>
          <el-input
            v-model="form.experimentName"
            placeholder="Enter experiment name"
          />
        </el-form-item>

        <el-form-item label="Dataset ID" required>
          <el-input-number
            v-model="form.datasetId"
            :min="1"
            style="width: 100%"
            placeholder="Enter dataset ID"
          />
        </el-form-item>

        <el-form-item label="Method" required>
          <el-input
            v-model="form.method"
            placeholder="e.g. UNSB, FRESCO, CUT"
          />
        </el-form-item>

        <el-form-item label="Configuration">
          <el-input
            v-model="form.config"
            type="textarea"
            :rows="5"
            placeholder='请输入 JSON，例如 {"batchSize": 1, "epochs": 200}'
          />
          <div class="config-tip">
            Please enter a valid JSON object.
          </div>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">
          Cancel
        </el-button>

        <el-button
          type="primary"
          :loading="saving"
          @click="handleAdd"
        >
          Create
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.config-tip {
  color: #909399;
  font-size: 12px;
  margin-top: 5px;
}
.experiment-page {
  padding: 10px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
}

.page-header h2 {
  font-size: 24px;
  color: #303133;
  margin: 0 0 8px;
}

.page-header p {
  color: #909399;
  font-size: 14px;
  margin: 0;
}

.stats-container {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 25px;
}

.stat-card {
  background: white;
  border: 1px solid #ebeef5;
  border-radius: 10px;
  padding: 22px;
}

.stat-card span {
  color: #909399;
  font-size: 14px;
}

.stat-card h2 {
  font-size: 28px;
  margin: 12px 0 0;
  color: #303133;
}

.table-container {
  background: white;
  border: 1px solid #ebeef5;
  border-radius: 10px;
  padding: 22px;
}

.table-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}

.table-header h3 {
  font-size: 17px;
  margin: 0;
  color: #303133;
}

@media (max-width: 768px) {
  .stats-container {
    grid-template-columns: 1fr;
  }

  .page-header {
    align-items: flex-start;
    gap: 15px;
  }
}
</style>
