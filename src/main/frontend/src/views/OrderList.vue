<template>
  <div class="page-container">
    <div class="toolbar">
      <h2>订单管理 (Order)</h2>
      <div class="toolbar-right">
        <el-input v-model="searchUserId" placeholder="搜索用户ID" clearable style="width: 200px;" />
        <el-button type="primary" @click="handleSearch">查询</el-button>
        <el-button type="success" @click="handleAdd">新增订单</el-button>
      </div>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading">
      <el-table-column prop="orderId" label="订单号" width="80" />
      <el-table-column prop="userId" label="用户名" width="120" />
      <el-table-column label="下单时间" width="180">
        <template #default="{ row }">{{ formatDate(row.orderDate) }}</template>
      </el-table-column>
      <el-table-column prop="totalPrice" label="总价" width="100" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.finished ? 'success' : 'danger'">
            {{ row.finished ? '已完成' : '未完成' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="cardType" label="支付方式" width="100" />
      <el-table-column label="收货地址" min-width="180">
        <template #default="{ row }">
          {{ [row.shipAddr1, row.shipCity, row.shipState, row.shipZip].filter(Boolean).join(' ') }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          <el-button v-if="!row.finished" type="success" size="small" @click="handleShip(row)">发货</el-button>
          <el-tag v-else type="info" size="small">已发货</el-tag>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑订单' : '新增订单'" width="650px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="110px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="订单号" prop="orderId" v-if="isEdit">
              <el-input-number v-model="form.orderId" disabled style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户ID" prop="userId">
              <el-input v-model="form.userId" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="总价" prop="totalPrice">
              <el-input-number v-model="form.totalPrice" :min="0" :precision="2" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="支付方式" prop="cardType">
              <el-select v-model="form.cardType" style="width: 100%;">
                <el-option label="Visa" value="Visa" />
                <el-option label="MasterCard" value="MasterCard" />
                <el-option label="American Express" value="American Express" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="卡号" prop="creditCard">
              <el-input v-model="form.creditCard" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否完成">
              <el-switch v-model="form.finished" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>账单地址</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="名" prop="billFirstName">
              <el-input v-model="form.billFirstName" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓" prop="billLastName">
              <el-input v-model="form.billLastName" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="地址1">
          <el-input v-model="form.billAddr1" />
        </el-form-item>
        <el-form-item label="地址2">
          <el-input v-model="form.billAddr2" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="城市">
              <el-input v-model="form.billCity" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="省份">
              <el-input v-model="form.billState" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="邮编">
              <el-input v-model="form.billZip" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="国家">
          <el-input v-model="form.billCountry" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getOrders, createOrder, updateOrder, deleteOrder, shipOrder } from '../api/order'

const tableData = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const searchUserId = ref('')

const form = reactive({
  orderId: null, userId: '', totalPrice: 0, cardType: 'Visa', creditCard: '',
  finished: false,
  billFirstName: '', billLastName: '', billAddr1: '', billAddr2: '',
  billCity: '', billState: '', billZip: '', billCountry: ''
})

const rules = {
  userId: [{ required: true, message: '请输入用户ID', trigger: 'blur' }],
  totalPrice: [{ required: true, message: '请输入总价', trigger: 'blur' }]
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString('zh-CN')
}

async function loadData() {
  loading.value = true
  try {
    const res = await getOrders(searchUserId.value || undefined)
    tableData.value = res.data || []
  } finally {
    loading.value = false
  }
}

function handleSearch() { loadData() }

function handleAdd() {
  isEdit.value = false
  Object.assign(form, {
    orderId: null, userId: '', totalPrice: 0, cardType: 'Visa', creditCard: '',
    finished: false, billFirstName: '', billLastName: '', billAddr1: '', billAddr2: '',
    billCity: '', billState: '', billZip: '', billCountry: ''
  })
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  Object.assign(form, {
    orderId: row.orderId, userId: row.userId, totalPrice: row.totalPrice,
    cardType: row.cardType, creditCard: row.creditCard, finished: row.finished,
    billFirstName: row.billFirstName, billLastName: row.billLastName,
    billAddr1: row.billAddr1, billAddr2: row.billAddr2,
    billCity: row.billCity, billState: row.billState, billZip: row.billZip, billCountry: row.billCountry
  })
  dialogVisible.value = true
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm('确定删除该订单吗？', '警告', { type: 'warning' })
    await deleteOrder(row.orderId)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {}
}

async function handleShip(row) {
  try {
    await ElMessageBox.confirm('确定要发货该订单吗？', '发货确认', { type: 'info' })
    await shipOrder(row.orderId, row.userId)
    ElMessage.success('发货成功')
    loadData()
  } catch (e) {}
}

async function handleSubmit() {
  await formRef.value.validate()
  const data = { ...form }
  if (isEdit.value) {
    await updateOrder(form.orderId, data)
    ElMessage.success('修改成功')
  } else {
    await createOrder(data)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadData()
}

onMounted(loadData)
</script>
