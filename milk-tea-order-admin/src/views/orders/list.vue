<template>
  <div class="orders-container">
    <el-card>
      <div slot="header">
        <span>订单列表</span>
      </div>
      
      <el-table :data="orders" style="width: 100%">
        <el-table-column prop="orderNo" label="订单号" width="180"></el-table-column>
        <el-table-column prop="createTime" label="下单时间" width="180"></el-table-column>
        <el-table-column prop="customerName" label="客户名称"></el-table-column>
        <el-table-column prop="amount" label="金额" width="100"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <div class="pagination-container">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 30, 50]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
        </el-pagination>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'OrderList',
  data() {
    return {
      orders: [
        {
          orderNo: 'MT20240410001',
          createTime: '2024-04-10 10:00:00',
          customerName: '张三',
          amount: '¥38.00',
          status: '已完成'
        },
        {
          orderNo: 'MT20240410002',
          createTime: '2024-04-10 10:30:00',
          customerName: '李四',
          amount: '¥42.00',
          status: '制作中'
        },
        {
          orderNo: 'MT20240410003',
          createTime: '2024-04-10 11:00:00',
          customerName: '王五',
          amount: '¥56.00',
          status: '待支付'
        }
      ],
      currentPage: 1,
      pageSize: 10,
      total: 100
    }
  },
  methods: {
    getStatusType(status) {
      const statusMap = {
        '已完成': 'success',
        '制作中': 'warning',
        '待支付': 'info'
      }
      return statusMap[status] || 'info'
    },
    handleEdit(row) {
      console.log('编辑订单', row)
    },
    handleDelete(row) {
      this.$confirm('确认删除该订单?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        console.log('删除订单', row)
        this.$message({
          type: 'success',
          message: '删除成功!'
        })
      }).catch(() => {})
    },
    handleSizeChange(val) {
      this.pageSize = val
      // 重新加载数据
    },
    handleCurrentChange(val) {
      this.currentPage = val
      // 重新加载数据
    }
  }
}
</script>

<style lang="scss" scoped>
.orders-container {
  padding: 20px;
}

.pagination-container {
  margin-top: 20px;
  text-align: right;
}
</style> 