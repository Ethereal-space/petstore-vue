<template>
  <div class="page-container">
    <h2 style="margin-bottom: 24px;">管理后台首页</h2>
    <div class="dashboard-cards">
      <el-card class="dashboard-card" shadow="hover" @click="$router.push('/categories')">
        <div style="text-align: center; padding: 20px;">
          <el-icon style="font-size: 48px; color: #409EFF;"><Goods /></el-icon>
          <h3 style="margin-top: 12px;">总类管理</h3>
          <p style="color: #999; margin-top: 8px;">管理商品总类（Category）</p>
        </div>
      </el-card>
      <el-card class="dashboard-card" shadow="hover" @click="$router.push('/products')">
        <div style="text-align: center; padding: 20px;">
          <el-icon style="font-size: 48px; color: #67C23A;"><Collection /></el-icon>
          <h3 style="margin-top: 12px;">大类管理</h3>
          <p style="color: #999; margin-top: 8px;">管理商品大类（Product）</p>
        </div>
      </el-card>
      <el-card class="dashboard-card" shadow="hover" @click="$router.push('/items')">
        <div style="text-align: center; padding: 20px;">
          <el-icon style="font-size: 48px; color: #E6A23C;"><Box /></el-icon>
          <h3 style="margin-top: 12px;">小类管理</h3>
          <p style="color: #999; margin-top: 8px;">管理商品小类（Item）及上下架</p>
        </div>
      </el-card>
      <el-card class="dashboard-card" shadow="hover" @click="$router.push('/accounts')">
        <div style="text-align: center; padding: 20px;">
          <el-icon style="font-size: 48px; color: #F56C6C;"><UserFilled /></el-icon>
          <h3 style="margin-top: 12px;">用户管理</h3>
          <p style="color: #999; margin-top: 8px;">管理用户账户及密码重置</p>
        </div>
      </el-card>
      <el-card class="dashboard-card" shadow="hover" @click="$router.push('/orders')">
        <div style="text-align: center; padding: 20px;">
          <el-icon style="font-size: 48px; color: #909399;"><Document /></el-icon>
          <h3 style="margin-top: 12px;">订单管理</h3>
          <p style="color: #999; margin-top: 8px;">管理订单及发货</p>
        </div>
      </el-card>
    </div>
  </div>
</template>
