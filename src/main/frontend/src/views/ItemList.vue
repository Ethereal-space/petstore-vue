<template>
  <div class="page-container">
    <div class="toolbar">
      <h2>小类管理 (Item)</h2>
      <el-button type="primary" @click="handleAdd">新增小类</el-button>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading">
      <el-table-column prop="itemId" label="ID" width="120" />
      <el-table-column prop="productId" label="所属大类" width="140" />
      <el-table-column prop="listPrice" label="定价" width="100" />
      <el-table-column prop="unitCost" label="成本" width="100" />
      <el-table-column prop="supplierId" label="供应商" width="100" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === '1' ? 'success' : 'info'">
            {{ row.status === '1' ? '已上架' : '已下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="quantity" label="库存" width="80" />
      <el-table-column label="属性" min-width="200">
        <template #default="{ row }">
          {{ [row.attribute1, row.attribute2, row.attribute3, row.attribute4, row.attribute5].filter(Boolean).join(' / ') }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          <el-button :type="row.status === '1' ? 'warning' : 'success'" size="small" @click="handleToggleStatus(row)">
            {{ row.status === '1' ? '下架' : '上架' }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑小类' : '新增小类'" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="ID" prop="itemId">
              <el-input v-model="form.itemId" :disabled="isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属大类" prop="productId">
              <el-select v-model="form.productId" style="width: 100%;" placeholder="选择大类">
                <el-option v-for="p in products" :key="p.productId" :label="p.name" :value="p.productId" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="定价" prop="listPrice">
              <el-input-number v-model="form.listPrice" :min="0" :precision="2" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="成本" prop="unitCost">
              <el-input-number v-model="form.unitCost" :min="0" :precision="2" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="库存数量" prop="quantity">
              <el-input-number v-model="form.quantity" :min="0" style="width: 100%;" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="供应商" prop="supplierId">
              <el-input-number v-model="form.supplierId" :min="0" style="width: 100%;" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" style="width: 100%;">
                <el-option label="上架" value="1" />
                <el-option label="下架" value="0" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="属性1" prop="attribute1">
          <el-input v-model="form.attribute1" />
        </el-form-item>
        <el-form-item label="属性2">
          <el-input v-model="form.attribute2" />
        </el-form-item>
        <el-form-item label="属性3">
          <el-input v-model="form.attribute3" />
        </el-form-item>
        <el-form-item label="属性4">
          <el-input v-model="form.attribute4" />
        </el-form-item>
        <el-form-item label="属性5">
          <el-input v-model="form.attribute5" />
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
import { getItems, createItem, updateItem, deleteItem, toggleItemStatus } from '../api/item'
import { getProducts } from '../api/product'

const tableData = ref([])
const products = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const form = reactive({
  itemId: '', productId: '', listPrice: 0, unitCost: 0,
  supplierId: 1, status: '1', quantity: 0,
  attribute1: '', attribute2: '', attribute3: '', attribute4: '', attribute5: ''
})

const rules = {
  itemId: [{ required: true, message: '请输入ID', trigger: 'blur' }],
  productId: [{ required: true, message: '请选择大类', trigger: 'change' }],
  listPrice: [{ required: true, message: '请输入定价', trigger: 'blur' }],
  unitCost: [{ required: true, message: '请输入成本', trigger: 'blur' }]
}

async function loadData() {
  loading.value = true
  try {
    products.value = (await getProducts()).data || []
    tableData.value = (await getItems()).data || []
  } finally {
    loading.value = false
  }
}

function handleAdd() {
  isEdit.value = false
  Object.assign(form, {
    itemId: '', productId: '', listPrice: 0, unitCost: 0,
    supplierId: 1, status: '1', quantity: 0,
    attribute1: '', attribute2: '', attribute3: '', attribute4: '', attribute5: ''
  })
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm('确定删除该小类吗？', '警告', { type: 'warning' })
    await deleteItem(row.itemId)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {}
}

async function handleToggleStatus(row) {
  try {
    await toggleItemStatus(row.itemId)
    ElMessage.success('状态切换成功')
    loadData()
  } catch (e) {}
}

async function handleSubmit() {
  await formRef.value.validate()
  const data = { ...form }
  if (isEdit.value) {
    await updateItem(form.itemId, data)
    ElMessage.success('修改成功')
  } else {
    await createItem(data)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadData()
}

onMounted(loadData)
</script>
