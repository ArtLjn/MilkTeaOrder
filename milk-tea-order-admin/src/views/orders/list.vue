<template>
  <div class="orders-container">
    <el-card>
      <div slot="header">
        <span>订单列表</span>
      </div>
      
      <el-table :data="orders" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="订单ID" width="100"></el-table-column>
        <el-table-column prop="createTime" label="下单时间" width="180">
          <template slot-scope="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="userName" label="客户名称"></el-table-column>
        <el-table-column prop="userPhone" label="联系电话"></el-table-column>
        <el-table-column prop="address" label="收货地址"></el-table-column>
        <el-table-column prop="totalAmount" label="金额" width="100">
          <template slot-scope="scope">
            ¥{{ scope.row.totalAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="250">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleDetail(scope.row)">详情</el-button>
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

    <!-- 订单详情对话框 -->
    <el-dialog title="订单详情" :visible.sync="detailDialogVisible" width="70%">
      <div v-if="currentOrder">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="订单ID">{{ currentOrder.id }}</el-descriptions-item>
          <el-descriptions-item label="下单时间">{{ formatDate(currentOrder.createTime) }}</el-descriptions-item>
          <el-descriptions-item label="客户名称">{{ currentOrder.userName }}</el-descriptions-item>
          <el-descriptions-item label="联系电话">{{ currentOrder.userPhone }}</el-descriptions-item>
          <el-descriptions-item label="收货地址">{{ currentOrder.address }}</el-descriptions-item>
          <el-descriptions-item label="订单状态">
            <el-tag :type="getStatusType(currentOrder.status)">{{ getStatusText(currentOrder.status) }}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="订单备注">{{ currentOrder.remark || '无' }}</el-descriptions-item>
          <el-descriptions-item label="订单总额">¥{{ currentOrder.totalAmount }}</el-descriptions-item>
        </el-descriptions>

        <div class="order-items">
          <h3>订单商品</h3>
          <el-table :data="currentOrder.items" style="width: 100%">
            <el-table-column prop="productName" label="商品名称"></el-table-column>
            <el-table-column label="商品图片" width="120">
              <template slot-scope="scope">
                <el-image 
                  style="width: 80px; height: 80px"
                  :src="scope.row.productImage"
                  fit="cover">
                </el-image>
              </template>
            </el-table-column>
            <el-table-column prop="price" label="单价" width="100">
              <template slot-scope="scope">
                ¥{{ scope.row.price }}
              </template>
            </el-table-column>
            <el-table-column prop="quantity" label="数量" width="100"></el-table-column>
            <el-table-column prop="temperature" label="温度" width="100"></el-table-column>
            <el-table-column prop="sweetness" label="甜度" width="100"></el-table-column>
            <el-table-column prop="cupSize" label="杯型" width="100"></el-table-column>
            <el-table-column label="小计" width="100">
              <template slot-scope="scope">
                ¥{{ (scope.row.price * scope.row.quantity).toFixed(2) }}
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </el-dialog>

    <!-- 编辑订单状态对话框 -->
    <el-dialog title="更新订单状态" :visible.sync="editDialogVisible" width="30%">
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="当前状态">
          <el-tag :type="getStatusType(currentOrder?.status)">{{ getStatusText(currentOrder?.status) }}</el-tag>
        </el-form-item>
        <el-form-item label="更新状态">
          <el-select v-model="editForm.status" placeholder="请选择状态">
            <el-option
              v-for="item in statusOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitEdit">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { get, put } from '@/utils/request'

export default {
  name: 'OrderList',
  data() {
    return {
      orders: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      loading: false,
      detailDialogVisible: false,
      currentOrder: null,
      editDialogVisible: false,
      editForm: {
        status: null
      },
      statusOptions: [
        { value: 0, label: '待支付' },
        { value: 1, label: '制作中' },
        { value: 2, label: '已完成' }
      ]
    }
  },
  created() {
    this.fetchOrders()
  },
  methods: {
    async fetchOrders() {
      this.loading = true
      try {
        const response = await get(`/api/orders/all?page=${this.currentPage}&size=${this.pageSize}`)
        console.log(response.data.list)
        if (response.code === 200) {
          this.orders = response.data.list
          this.total = response.data.total
        } else {
          this.$message.error(response.message || '获取订单列表失败')
        }
      } catch (error) {
        this.$message.error('获取订单列表失败')
        console.error('Error fetching orders:', error)
      } finally {
        this.loading = false
      }
    },
    formatDate(dateString) {
      if (!dateString) return ''
      const date = new Date(dateString)
      return date.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit'
      })
    },
    getStatusType(status) {
      const statusMap = {
        0: 'info',    // 待支付
        1: 'warning', // 制作中
        2: 'success'  // 已完成
      }
      return statusMap[status] || 'info'
    },
    getStatusText(status) {
      const statusMap = {
        0: '待支付',
        1: '制作中',
        2: '已完成'
      }
      return statusMap[status] || '未知状态'
    },
    handleDetail(row) {
      this.currentOrder = row
      this.detailDialogVisible = true
    },
    handleEdit(row) {
      this.currentOrder = row
      this.editForm.status = row.status
      this.editDialogVisible = true
    },
    async submitEdit() {
      if (this.editForm.status === this.currentOrder.status) {
        this.$message.warning('订单状态未改变')
        return
      }

      try {
        const response = await put(`/api/orders/status?id=${this.currentOrder.id}&status=${this.editForm.status}`)
        if (response.code === 200) {
          this.$message.success('更新成功')
          this.editDialogVisible = false
          this.fetchOrders()
        } else {
          this.$message.error(response.message || '更新失败')
        }
      } catch (error) {
        console.error('Error updating order status:', error)
        this.$message.error('更新失败')
      }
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
      this.fetchOrders()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.fetchOrders()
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

.order-items {
  margin-top: 20px;
  
  h3 {
    margin-bottom: 15px;
    font-weight: 500;
  }
}
</style> 