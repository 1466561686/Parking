<template>
  <div>
    <h2>停车记录</h2>
    <el-card>
      <div class="search-bar">
        <el-input v-model="searchForm.plateNumber" placeholder="请输入车牌号" style="width: 200px;" />
        <el-date-picker
          v-model="searchForm.dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          style="width: 300px;"
        />
        <el-select v-model="searchForm.status" placeholder="请选择状态" style="width: 150px;">
          <el-option label="全部" value="" />
          <el-option label="在场" value="active" />
          <el-option label="已离场" value="completed" />
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
        <el-button @click="handleReset">重置</el-button>
      </div>
      <el-table :data="recordsList" border style="width: 100%; margin-top: 20px;">
        <el-table-column prop="id" label="序号" width="80" />
        <el-table-column prop="plateNumber" label="车牌号" width="120" />
        <el-table-column prop="area" label="区域" width="100" />
        <el-table-column prop="slotNumber" label="车位号" width="100" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.type === 'temp' ? 'primary' : 'success'">
              {{ scope.row.type === 'temp' ? '临停' : '月卡' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="entryTime" label="入场时间" width="180" :formatter="formatDate" />
        <el-table-column prop="exitTime" label="出场时间" width="180" :formatter="formatDate" />
        <el-table-column prop="duration" label="停车时长" width="120" />
        <el-table-column prop="amount" label="金额" width="100" :formatter="formatAmount" />
        <el-table-column prop="paymentStatus" label="支付状态" width="100">
          <template #default="scope">
            <el-tag :type="getPaymentStatusType(scope.row.paymentStatus)">
              {{ getPaymentStatusText(scope.row.paymentStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="scope">
            <el-button type="text" @click="handleViewDetail(scope.row)">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-model:current-page="pagination.currentPage"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 20px; text-align: right;"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getParkingRecords } from '../../api/index'
import { ElMessage } from 'element-plus'

const searchForm = ref({
  plateNumber: '',
  dateRange: [],
  status: ''
})

const recordsList = ref([])
const pagination = ref({
  currentPage: 1,
  pageSize: 10,
  total: 0
})

const fetchRecords = async () => {
  try {
    const params = {
      page: pagination.value.currentPage,
      size: pagination.value.pageSize,
      plateNumber: searchForm.value.plateNumber,
      status: searchForm.value.status
    }
    if (searchForm.value.dateRange && searchForm.value.dateRange.length === 2) {
      params.startDate = searchForm.value.dateRange[0]
      params.endDate = searchForm.value.dateRange[1]
    }
    const res = await getParkingRecords(params)
    recordsList.value = res.data.list
    pagination.value.total = res.data.total
  } catch (error) {
    ElMessage.error('获取停车记录失败')
  }
}

const handleSearch = () => {
  pagination.value.currentPage = 1
  fetchRecords()
}

const handleReset = () => {
  searchForm.value = {
    plateNumber: '',
    dateRange: [],
    status: ''
  }
  pagination.value.currentPage = 1
  fetchRecords()
}

const handleSizeChange = (size) => {
  pagination.value.pageSize = size
  fetchRecords()
}

const handleCurrentChange = (page) => {
  pagination.value.currentPage = page
  fetchRecords()
}

const handleViewDetail = (row) => {
  ElMessage.info(`查看详情功能开发中，记录ID：${row.id}`)
}

const formatDate = (row, column, cellValue) => {
  if (!cellValue) return '-'
  return new Date(cellValue).toLocaleString()
}

const formatAmount = (row, column, cellValue) => {
  return `${cellValue} 元`
}

const getPaymentStatusType = (status) => {
  switch (status) {
    case 'pending': return 'warning'
    case 'paid': return 'success'
    case 'free': return 'info'
    default: return 'info'
  }
}

const getPaymentStatusText = (status) => {
  switch (status) {
    case 'pending': return '待支付'
    case 'paid': return '已支付'
    case 'free': return '免费'
    default: return status
  }
}

onMounted(() => {
  fetchRecords()
})
</script>

<style scoped lang="scss">
.search-bar {
  display: flex;
  gap: 10px;
  align-items: center;
}
</style>
