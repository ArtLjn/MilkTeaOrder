<template>
  <div class="dashboard-container">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover" class="dashboard-card">
          <div class="card-header">
            <i class="el-icon-s-order"></i>
            <span>今日订单</span>
          </div>
          <div class="card-body">
            <span class="number">{{ todayOrders }}</span>
            <span class="unit">单</span>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="dashboard-card">
          <div class="card-header">
            <i class="el-icon-money"></i>
            <span>今日营业额</span>
          </div>
          <div class="card-body">
            <span class="number">¥{{ todayRevenue }}</span>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="dashboard-card">
          <div class="card-header">
            <i class="el-icon-goods"></i>
            <span>商品总数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ totalProducts }}</span>
            <span class="unit">个</span>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="hover" class="dashboard-card">
          <div class="card-header">
            <i class="el-icon-user"></i>
            <span>会员总数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ totalMembers }}</span>
            <span class="unit">人</span>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="hover">
          <div slot="header">
            <span>最近订单</span>
          </div>
          <el-table :data="recentOrders" style="width: 100%">
            <el-table-column prop="orderNo" label="订单号" width="180"></el-table-column>
            <el-table-column prop="amount" label="金额" width="100"></el-table-column>
            <el-table-column prop="status" label="状态"></el-table-column>
          </el-table>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card shadow="hover">
          <div slot="header">
            <span>热销商品</span>
          </div>
          <el-table :data="hotProducts" style="width: 100%">
            <el-table-column prop="name" label="商品名称"></el-table-column>
            <el-table-column prop="sales" label="销量" width="100"></el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'MainDashboard',
  data() {
    return {
      todayOrders: 25,
      todayRevenue: 1250.00,
      totalProducts: 36,
      totalMembers: 128,
      recentOrders: [
        { orderNo: 'MT20240410001', amount: '¥38.00', status: '已完成' },
        { orderNo: 'MT20240410002', amount: '¥42.00', status: '制作中' },
        { orderNo: 'MT20240410003', amount: '¥56.00', status: '待支付' }
      ],
      hotProducts: [
        { name: '珍珠奶茶', sales: 156 },
        { name: '水果茶', sales: 98 },
        { name: '抹茶拿铁', sales: 87 }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 20px;
}

.dashboard-card {
  .card-header {
    display: flex;
    align-items: center;
    margin-bottom: 20px;
    
    i {
      font-size: 24px;
      margin-right: 10px;
      color: #409EFF;
    }
    
    span {
      font-size: 16px;
      color: #606266;
    }
  }
  
  .card-body {
    .number {
      font-size: 28px;
      font-weight: bold;
      color: #303133;
    }
    
    .unit {
      font-size: 14px;
      color: #909399;
      margin-left: 5px;
    }
  }
}
</style> 