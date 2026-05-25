<template>
  <div class="page-container">
    <div class="toolbar">
      <h2>用户管理 (Account)</h2>
      <div class="toolbar-right">
        <el-input v-model="search.userid" placeholder="User ID" clearable style="width: 140px;" />
        <el-input v-model="search.email" placeholder="Email" clearable style="width: 180px;" />
        <el-button type="primary" @click="handleSearch">查询</el-button>
        <el-button type="success" @click="handleAdd">新增用户</el-button>
      </div>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading">
      <el-table-column prop="userid" label="用户ID" width="120" />
      <el-table-column prop="email" label="邮箱" width="200" />
      <el-table-column prop="firstname" label="名" width="100" />
      <el-table-column prop="lastname" label="姓" width="100" />
      <el-table-column prop="phone" label="电话" width="140" />
      <el-table-column prop="city" label="城市" width="100" />
      <el-table-column prop="favcategory" label="偏好类别" width="120" />
      <el-table-column label="操作" width="240" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          <el-button type="warning" size="small" @click="handleResetPwd(row)">重置密码</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑用户' : '新增用户'" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户ID" prop="userid">
              <el-input v-model="form.userid" :disabled="isEdit" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="名" prop="firstname">
              <el-input v-model="form.firstname" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓" prop="lastname">
              <el-input v-model="form.lastname" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮编" prop="zip">
              <el-input v-model="form.zip" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="地址1" prop="addr1">
          <el-input v-model="form.addr1" />
        </el-form-item>
        <el-form-item label="地址2">
          <el-input v-model="form.addr2" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="城市" prop="city">
              <el-input v-model="form.city" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="省份" prop="state">
              <el-input v-model="form.state" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="国家" prop="country">
              <el-input v-model="form.country" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-input v-model="form.status" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="偏好" prop="favcategory">
              <el-input v-model="form.favcategory" />
            </el-form-item>
          </el-col>
        </el-row>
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
import { getAccounts, createAccount, updateAccount, deleteAccount, resetPassword } from '../api/account'

const tableData = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const search = reactive({ userid: '', email: '' })

const form = reactive({
  userid: '', email: '', firstname: '', lastname: '', phone: '', zip: '',
  addr1: '', addr2: '', city: '', state: '', country: '', status: '', favcategory: ''
})

const rules = {
  userid: [{ required: true, message: '请输入用户ID', trigger: 'blur' }],
  email: [{ required: true, message: '请输入邮箱', trigger: 'blur' }],
  firstname: [{ required: true, message: '请输入名', trigger: 'blur' }],
  lastname: [{ required: true, message: '请输入姓', trigger: 'blur' }]
}

async function loadData() {
  loading.value = true
  try {
    const res = await getAccounts(search)
    tableData.value = res.data || []
  } finally {
    loading.value = false
  }
}

function handleSearch() { loadData() }

function handleAdd() {
  isEdit.value = false
  Object.assign(form, {
    userid: '', email: '', firstname: '', lastname: '', phone: '', zip: '',
    addr1: '', addr2: '', city: '', state: '', country: '', status: '', favcategory: ''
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
    await ElMessageBox.confirm('确定删除该用户吗？', '警告', { type: 'warning' })
    await deleteAccount(row.userid)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {}
}

async function handleResetPwd(row) {
  try {
    await ElMessageBox.confirm('确定将该用户密码重置为 123456 吗？', '密码重置', { type: 'warning' })
    await resetPassword(row.userid)
    ElMessage.success('密码已重置为 123456')
  } catch (e) {}
}

async function handleSubmit() {
  await formRef.value.validate()
  if (isEdit.value) {
    await updateAccount(form.userid, { ...form })
    ElMessage.success('修改成功')
  } else {
    await createAccount({ ...form })
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadData()
}

onMounted(loadData)
</script>
