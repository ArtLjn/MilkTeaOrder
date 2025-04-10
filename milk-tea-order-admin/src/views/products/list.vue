<template>
  <div class="products-container">
    <el-card>
      <div slot="header" class="header">
        <span>商品列表</span>
        <el-button type="primary" size="small" @click="handleAdd">添加商品</el-button>
      </div>
      
      <el-table :data="products" style="width: 100%">
        <el-table-column prop="name" label="商品名称"></el-table-column>
        <el-table-column prop="price" label="价格" width="100"></el-table-column>
        <el-table-column prop="category" label="分类" width="120"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '上架' ? 'success' : 'info'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="250">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button 
              size="mini" 
              :type="scope.row.status === '上架' ? 'warning' : 'success'"
              @click="handleToggleStatus(scope.row)"
            >
              {{ scope.row.status === '上架' ? '下架' : '上架' }}
            </el-button>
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
  name: 'ProductList',
  data() {
    return {
      products: [
        {
          id: 1,
          name: '珍珠奶茶',
          price: '¥18.00',
          category: '奶茶',
          status: '上架'
        },
        {
          id: 2,
          name: '水果茶',
          price: '¥22.00',
          category: '果茶',
          status: '上架'
        },
        {
          id: 3,
          name: '抹茶拿铁',
          price: '¥25.00',
          category: '咖啡',
          status: '下架'
        }
      ],
      currentPage: 1,
      pageSize: 10,
      total: 100
    }
  },
  methods: {
    handleAdd() {
      console.log('添加商品')
    },
    handleEdit(row) {
      console.log('编辑商品', row)
    },
    handleToggleStatus(row) {
      const newStatus = row.status === '上架' ? '下架' : '上架'
      this.$confirm(`确认${newStatus}该商品?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        row.status = newStatus
        this.$message({
          type: 'success',
          message: `${newStatus}成功!`
        })
      }).catch(() => {})
    },
    handleDelete(row) {
      this.$confirm('确认删除该商品?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        console.log('删除商品', row)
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
.products-container {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination-container {
  margin-top: 20px;
  text-align: right;
}
</style> 