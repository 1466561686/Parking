<template>
  <div>
    <h2>会员管理</h2>
    <el-card>
      <div class="toolbar">
        <el-input v-model="searchForm.plateNumber" placeholder="请输入车牌号" style="width: 200px;" />
        <el-select v-model="searchForm.status" placeholder="请选择状态" style="width: 150px;">
          <el-option label="全部" value="" />
          <el-option label="正常" value="active" />
          <el-option label="过期" value="expired" />
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
        <el-button @click="handleReset">重置</el-button>
        <el-button type="primary" @click="handleAddMember">新增会员</el-button>
      </div>
      <el-table :data="membersList" border style="width: 100%; margin-top: 20px;">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="plateNumber" label="车牌号" width="120" />
        <el-table-column prop="memberName" label="会员姓名" width="120" />
        <el-table-column prop="phone" label="联系电话" width="130" />
        <el-table-column prop="memberType" label="会员类型" width="100">
          <template #default="scope">
            <el-tag :type="getMemberTypeColor(scope.row.memberType)">
              {{ getMemberTypeText(scope.row.memberType) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="startDate" label="开始日期" width="120" :formatter="formatDate" />
        <el-table-column prop="endDate" label="结束日期" width="120" :formatter="formatDate" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
              {{ scope.row.status === 'active' ? '正常' : '过期' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="balance" label="余额" width="100" :formatter="formatAmount" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="text" @click="handleRenew(scope.row)">续费</el-button>
            <el-button type="text" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" style="color: #f56c6c;" @click="handleDelete(scope.row.id)">删除</el-button>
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

    <el-dialog v-model="renewDialogVisible" title="会员续费" width="500px">
      <el-form :model="renewForm" label-width="100px">
        <el-form-item label="车牌号">
          <el-input v-model="renewForm.plateNumber" disabled />
        </el-form-item>
        <el-form-item label="会员姓名">
          <el-input v-model="renewForm.memberName" disabled />
        </el-form-item>
        <el-form-item label="续费时长">
          <el-select v-model="renewForm.duration" placeholder="请选择续费时长">
            <el-option label="1个月" :value="1" />
            <el-option label="3个月" :value="3" />
            <el-option label="6个月" :value="6" />
            <el-option label="12个月" :value="12" />
          </el-select>
        </el-form-item>
        <el-form-item label="续费金额">
          <el-input v-model="renewForm.amount" placeholder="请输入续费金额" />
        </el-form-item>
        <el-form-item label="支付方式">
          <el-select v-model="renewForm.paymentMethod" placeholder="请选择支付方式">
            <el-option label="现金" value="cash" />
            <el-option label="微信支付" value="wechat" />
            <el-option label="支付宝" value="alipay" />
            <el-option label="银行卡" value="card" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="renewDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleConfirmRenew">确认续费</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getMembers, renewMember } from '../../api/index'
import { ElMessage, ElMessageBox } from 'element-plus'

const searchForm = ref({
  plateNumber: '',
  status: ''
})

const membersList = ref([])
const pagination = ref({
  currentPage: 1,
  pageSize: 10,
  total: 0
})

const renewDialogVisible = ref(false)
const renewForm = ref({
  id: '',
  plateNumber: '',
  memberName: '',
  duration: 1,
  amount: '',
  paymentMethod: ''
})

const fetchMembers = async () => {
  try {
    const params = {
      page: pagination.value.currentPage,
      size: pagination.value.pageSize,
      plateNumber: searchForm.value.plateNumber,
      status: searchForm.value.status
    }
    const res = await getMembers(params)
    membersList.value = res.data.list
    pagination.value.total = res.data.total
  } catch (error) {
    ElMessage.error('获取会员列表失败')
  }
}

const handleSearch = () => {
  pagination.value.currentPage = 1
  fetchMembers()
}

const handleReset = () => {
  searchForm.value = {
    plateNumber: '',
    status: ''
  }
  pagination.value.currentPage = 1
  fetchMembers()
}

const handleAddMember = () => {
  ElMessage.info('新增会员功能开发中')
}

const handleRenew = (row) => {
  renewForm.value = {
    id: row.id,
    plateNumber: row.plateNumber,
    memberName: row.memberName,
    duration: 1,
    amount: '',
    paymentMethod: ''
  }
  renewDialogVisible.value = true
}

const handleConfirmRenew = async () => {
  if (!renewForm.value.duration) {
    ElMessage.warning('请选择续费时长')
    return
  }
  if (!renewForm.value.amount) {
    ElMessage.warning('请输入续费金额')
    return
  }
  if (!renewForm.value.paymentMethod) {
    ElMessage.warning('请选择支付方式')
    return
  }
  try {
    await renewMember(renewForm.value)
    ElMessage.success('续费成功')
    renewDialogVisible.value = false
    fetchMembers()
  } catch (error) {
    ElMessage.error('续费失败')
  }
}

const handleEdit = (row) => {
  ElMessage.info(`编辑会员功能开发中，会员ID：${row.id}`)
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确认删除该会员吗？', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    ElMessage.info(`删除会员功能开发中，会员ID：${id}`)
  }).catch(() => {})
}

const handleSizeChange = (size) => {
  pagination.value.pageSize = size
  fetchMembers()
}

const handleCurrentChange = (page) => {
  pagination.value.currentPage = page
  fetchMembers()
}

const formatDate = (row, column, cellValue) => {
  if (!cellValue) return '-'
  return new Date(cellValue).toLocaleDateString()
}

const formatAmount = (row, column, cellValue) => {
  return `${cellValue} 元`
}

const getMemberTypeColor = (type) => {
  switch (type) {
    case 'month': return 'primary'
    case 'quarter': return 'success'
    case 'year': return 'warning'
    default: return 'info'
  }
}

const getMemberTypeText = (type) => {
  switch (type) {
    case 'month': return '月卡'
    case 'quarter': return '季卡'
    case 'year': return '年卡'
    default: return type
  }
}

onMounted(() => {
  fetchMembers()
})
</script>

<style scoped lang="scss">
.toolbar {
  display: flex;
  gap: 10px;
  align-items: center;
}
</style>
