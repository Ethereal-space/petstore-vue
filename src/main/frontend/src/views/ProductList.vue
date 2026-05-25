<template>
  <div class="page-container">
    <div class="toolbar">
      <h2>大类管理 (Product)</h2>
      <el-button type="primary" @click="handleAdd">新增大类</el-button>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading">
      <el-table-column prop="productId" label="ID" width="140" />
      <el-table-column prop="name" label="名称" width="200" />
      <el-table-column prop="description" label="描述" min-width="300" show-overflow-tooltip />
      <el-table-column prop="categoryId" label="所属总类" width="120" />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑大类' : '新增大类'" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="ID" prop="productId">
          <el-input v-model="form.productId" :disabled="isEdit" placeholder="如: FI-SW-01" />
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="所属总类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择总类" style="width: 100%;">
            <el-option v-for="cat in categories" :key="cat.categoryId" :label="cat.name" :value="cat.categoryId" />
          </el-select>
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
import { getProducts, createProduct, updateProduct, deleteProduct } from '../api/product'
import { getCategories } from '../api/category'

const tableData = ref([])
const categories = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const form = reactive({
  productId: '',
  name: '',
  description: '',
  categoryId: ''
})

const rules = {
  productId: [{ required: true, message: '请输入ID', trigger: 'blur' }],
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择总类', trigger: 'change' }]
}

async function loadData() {
  loading.value = true
  try {
    categories.value = (await getCategories()).data || []
    tableData.value = (await getProducts()).data || []
  } finally {
    loading.value = false
  }
}

function handleAdd() {
  isEdit.value = false
  form.productId = ''
  form.name = ''
  form.description = ''
  form.categoryId = ''
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  form.productId = row.productId
  form.name = row.name
  form.description = row.description
  form.categoryId = row.categoryId
  dialogVisible.value = true
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm('确定删除该大类吗？', '警告', { type: 'warning' })
    await deleteProduct(row.productId)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {}
}

async function handleSubmit() {
  await formRef.value.validate()
  if (isEdit.value) {
    await updateProduct(form.productId, { ...form })
    ElMessage.success('修改成功')
  } else {
    await createProduct({ ...form })
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadData()
}

onMounted(loadData)
</script>
