<template>
  <div>
    <h2>报表统计</h2>
    <el-card>
      <div class="report-filters">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          @change="handleDateChange"
        />
        <el-button type="primary" @click="fetchReports">查询</el-button>
      </div>
      <el-row :gutter="16" style="margin-top: 20px;">
        <el-col :span="12">
          <div id="income-chart" style="width: 100%; height: 400px;"></div>
        </el-col>
        <el-col :span="12">
          <div id="traffic-chart" style="width: 100%; height: 400px;"></div>
        </el-col>
      </el-row>
      <el-row :gutter="16" style="margin-top: 20px;">
        <el-col :span="12">
          <div id="type-chart" style="width: 100%; height: 400px;"></div>
        </el-col>
        <el-col :span="12">
          <div id="payment-chart" style="width: 100%; height: 400px;"></div>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { getReports } from '../../api/index'
import * as echarts from 'echarts'

const dateRange = ref([])
const reportData = ref({
  incomeData: [],
  trafficData: [],
  typeData: [],
  paymentData: []
})

const fetchReports = async () => {
  try {
    const res = await getReports()
    reportData.value = res.data
    nextTick(() => {
      renderCharts()
    })
  } catch (error) {
    console.error('获取报表数据失败:', error)
  }
}

const renderCharts = () => {
  renderIncomeChart()
  renderTrafficChart()
  renderTypeChart()
  renderPaymentChart()
}

const renderIncomeChart = () => {
  const chartDom = document.getElementById('income-chart')
  if (chartDom) {
    const myChart = echarts.init(chartDom)
    const option = {
      title: {
        text: '收入统计',
        left: 'center'
      },
      tooltip: {
        trigger: 'axis'
      },
      xAxis: {
        type: 'category',
        data: reportData.value.incomeData.map(item => item.date)
      },
      yAxis: {
        type: 'value',
        name: '金额(元)'
      },
      series: [{
        data: reportData.value.incomeData.map(item => item.amount),
        type: 'bar',
        itemStyle: {
          color: '#409eff'
        }
      }]
    }
    myChart.setOption(option)
  }
}

const renderTrafficChart = () => {
  const chartDom = document.getElementById('traffic-chart')
  if (chartDom) {
    const myChart = echarts.init(chartDom)
    const option = {
      title: {
        text: '流量统计',
        left: 'center'
      },
      tooltip: {
        trigger: 'axis'
      },
      xAxis: {
        type: 'category',
        data: reportData.value.trafficData.map(item => item.date)
      },
      yAxis: {
        type: 'value',
        name: '车辆数'
      },
      series: [{
        data: reportData.value.trafficData.map(item => item.count),
        type: 'line',
        smooth: true,
        lineStyle: {
          color: '#67c23a'
        }
      }]
    }
    myChart.setOption(option)
  }
}

const renderTypeChart = () => {
  const chartDom = document.getElementById('type-chart')
  if (chartDom) {
    const myChart = echarts.init(chartDom)
    const option = {
      title: {
        text: '停车类型分布',
        left: 'center'
      },
      tooltip: {
        trigger: 'item'
      },
      legend: {
        orient: 'vertical',
        left: 'left'
      },
      series: [{
        name: '停车类型',
        type: 'pie',
        radius: '50%',
        data: reportData.value.typeData,
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }]
    }
    myChart.setOption(option)
  }
}

const renderPaymentChart = () => {
  const chartDom = document.getElementById('payment-chart')
  if (chartDom) {
    const myChart = echarts.init(chartDom)
    const option = {
      title: {
        text: '支付方式统计',
        left: 'center'
      },
      tooltip: {
        trigger: 'axis'
      },
      xAxis: {
        type: 'category',
        data: reportData.value.paymentData.map(item => item.method)
      },
      yAxis: {
        type: 'value',
        name: '金额(元)'
      },
      series: [{
        data: reportData.value.paymentData.map(item => item.amount),
        type: 'bar',
        itemStyle: {
          color: '#e6a23c'
        }
      }]
    }
    myChart.setOption(option)
  }
}

const handleDateChange = () => {
  fetchReports()
}

onMounted(() => {
  fetchReports()
})
</script>

<style scoped lang="scss">
.report-filters {
  display: flex;
  gap: 10px;
  align-items: center;
}
</style>
