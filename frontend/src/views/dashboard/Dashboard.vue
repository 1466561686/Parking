<template>
  <div>
    <h2>仪表盘</h2>
    <el-row :gutter="16">
      <el-col :span="6">
        <el-card>
          <el-statistic title="当前在场车辆" :value="dashboardData.summary.activeCars" suffix="辆" />
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <el-statistic title="可用车位" :value="dashboardData.summary.availableSlots" suffix="个" />
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <el-statistic title="今日收入" :value="dashboardData.summary.todayIncome" suffix="元" />
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <el-statistic title="今日流量" :value="dashboardData.summary.todayTraffic" suffix="辆" />
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="16" style="margin-top: 16px;">
      <el-col :span="12">
        <el-card title="近7天收入趋势">
          <div id="trends-chart" style="width: 100%; height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card title="区域占用率">
          <div style="margin-top: 16px;">
            <div v-for="area in dashboardData.areaOccupancy" :key="area.name" style="margin-bottom: 16px;">
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span>{{ area.name }}</span>
                <span>{{ area.occupancyRate }}%</span>
              </div>
              <el-progress :percentage="area.occupancyRate" />
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-row style="margin-top: 16px;">
      <el-col :span="24">
        <el-card title="最近停车记录">
          <el-table :data="dashboardData.latestRecords" border style="width: 100%;">
            <el-table-column prop="id" label="序号" />
            <el-table-column prop="plateNumber" label="车牌号" />
            <el-table-column prop="area" label="区域" />
            <el-table-column prop="type" label="类型">
              <template #default="scope">
                <el-tag :type="scope.row.type === 'temp' ? 'primary' : 'success'">
                  {{ scope.row.type === 'temp' ? '临停' : '月卡' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="entryTime" label="入场时间" :formatter="formatDate" />
            <el-table-column prop="exitTime" label="出场时间" :formatter="formatDate" />
            <el-table-column prop="paymentStatus" label="支付状态">
              <template #default="scope">
                <el-tag :type="getPaymentStatusType(scope.row.paymentStatus)">
                  {{ getPaymentStatusText(scope.row.paymentStatus) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="amountDue" label="金额" :formatter="formatAmount" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { getDashboard } from '../../api/index'
import * as echarts from 'echarts'

const dashboardData = ref({
  summary: {
    activeCars: 0,
    availableSlots: 0,
    todayIncome: 0,
    todayTraffic: 0
  },
  areaOccupancy: [],
  latestRecords: []
})

const fetchDashboardData = async () => {
  try {
    const res = await getDashboard()
    dashboardData.value = res.data
    nextTick(() => {
      renderTrendsChart()
    })
  } catch (error) {
    console.error('获取仪表盘数据失败:', error)
  }
}

const renderTrendsChart = () => {
  const chartDom = document.getElementById('trends-chart')
  if (chartDom) {
    const myChart = echarts.init(chartDom)
    const option = {
      title: {
        text: '近7天收入趋势',
        left: 'center'
      },
      tooltip: {
        trigger: 'axis'
      },
      xAxis: {
        type: 'category',
        data: dashboardData.value.trends.map(item => item.day)
      },
      yAxis: {
        type: 'value'
      },
      series: [{
        data: dashboardData.value.trends.map(item => item.income),
        type: 'line',
        smooth: true,
        lineStyle: {
          color: '#1890ff'
        },
        areaStyle: {
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [{
              offset: 0, color: 'rgba(24, 144, 255, 0.3)'
            }, {
              offset: 1, color: 'rgba(24, 144, 255, 0.1)'
            }]
          }
        }
      }]
    }
    myChart.setOption(option)
  }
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
  fetchDashboardData()
})
</script>
