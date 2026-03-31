<template>
  <div>
    <h2>收费管理</h2>
    <el-row :gutter="16">
      <el-col :span="24">
        <el-card title="收费概览">
          <el-row :gutter="16">
            <el-col :span="6">
              <el-statistic title="今日收入" :value="cashierData.todayIncome" suffix="元" />
            </el-col>
            <el-col :span="6">
              <el-statistic title="待支付订单" :value="cashierData.pendingOrders" suffix="个" />
            </el-col>
            <el-col :span="6">
              <el-statistic title="已支付订单" :value="cashierData.paidOrders" suffix="个" />
            </el-col>
            <el-col :span="6">
              <el-statistic title="平均客单价" :value="cashierData.averageAmount" suffix="元" />
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="16" style="margin-top: 16px;">
      <el-col :span="12">
        <el-card title="手动放行">
          <el-form :model="releaseForm" label-width="100px">
            <el-form-item label="车牌号">
              <el-input v-model="releaseForm.plateNumber" placeholder="请输入车牌号" />
            </el-form-item>
            <el-form-item label="放行原因">
              <el-select v-model="releaseForm.reason" placeholder="请选择放行原因">
                <el-option label="系统故障" value="system_error" />
                <el-option label="特殊车辆" value="special_vehicle" />
                <el-option label="人工干预" value="manual_intervention" />
                <el-option label="其他" value="other" />
              </el-select>
            </el-form-item>
            <el-form-item label="备注">
              <el-input v-model="releaseForm.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleManualRelease">确认放行</el-button>
              <el-button @click="resetReleaseForm">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card title="待支付订单">
          <el-table :data="cashierData.pendingOrderList" border style="width: 100%;">
            <el-table-column prop="plateNumber" label="车牌号" />
            <el-table-column prop="entryTime" label="入场时间" :formatter="formatDate" />
            <el-table-column prop="duration" label="停车时长" />
            <el-table-column prop="amount" label="应付金额" :formatter="formatAmount" />
            <el-table-column label="操作">
              <template #default="scope">
                <el-button type="primary" size="small" @click="handlePay(scope.row)">收款</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getCashierOverview, createManualRelease } from '../../api/index'
import { ElMessage } from 'element-plus'

const cashierData = ref({
  todayIncome: 0,
  pendingOrders: 0,
  paidOrders: 0,
  averageAmount: 0,
  pendingOrderList: []
})

const releaseForm = ref({
  plateNumber: '',
  reason: '',
  remark: ''
})

const fetchCashierOverview = async () => {
  try {
    const res = await getCashierOverview()
    cashierData.value = res.data
  } catch (error) {
    ElMessage.error('获取收费概览失败')
  }
}

const handleManualRelease = async () => {
  if (!releaseForm.value.plateNumber) {
    ElMessage.warning('请输入车牌号')
    return
  }
  if (!releaseForm.value.reason) {
    ElMessage.warning('请选择放行原因')
    return
  }
  try {
    await createManualRelease(releaseForm.value)
    ElMessage.success('放行成功')
    resetReleaseForm()
    fetchCashierOverview()
  } catch (error) {
    ElMessage.error('放行失败')
  }
}

const resetReleaseForm = () => {
  releaseForm.value = {
    plateNumber: '',
    reason: '',
    remark: ''
  }
}

const handlePay = (row) => {
  ElMessage.info(`收款功能开发中，订单号：${row.orderId}`)
}

const formatDate = (row, column, cellValue) => {
  if (!cellValue) return '-'
  return new Date(cellValue).toLocaleString()
}

const formatAmount = (row, column, cellValue) => {
  return `${cellValue} 元`
}

onMounted(() => {
  fetchCashierOverview()
})
</script>
