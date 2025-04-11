<template>
  <div class="specs-container">
    <el-card>
      <div slot="header" class="header">
        <span>商品规格管理</span>
        <el-button type="primary" size="small" @click="handleAdd">添加规格</el-button>
      </div>
      
      <!-- 商品选择 -->
      <div class="filter-container">
        <el-select v-model="selectedProduct" placeholder="选择商品" clearable @change="handleProductChange">
          <el-option 
            v-for="item in products" 
            :key="item.id" 
            :label="item.name" 
            :value="item.id">
          </el-option>
        </el-select>
      </div>
      
      <!-- 规格列表 -->
      <el-table 
        :data="specs" 
        style="width: 100%"
        v-loading="loading"
        border>
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="name" label="规格名称" min-width="120"></el-table-column>
        <el-table-column prop="price" label="价格调整" width="120">
          <template slot-scope="scope">
            <span :class="{ 'price-increase': scope.row.price > 0, 'price-decrease': scope.row.price < 0 }">
              {{ scope.row.price > 0 ? '+' : '' }}{{ scope.row.price.toFixed(2) }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.status"
              @change="handleToggleStatus(scope.row)"
              active-color="#13ce66"
              inactive-color="#ff4949">
            </el-switch>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template slot-scope="scope">
            {{ scope.row.createTime | formatDate }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button 
              size="mini" 
              type="primary" 
              @click="handleEdit(scope.row)">编辑</el-button>
            <el-button 
              size="mini" 
              type="danger" 
              @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加/编辑规格对话框 -->
    <el-dialog :title="dialogType === 'add' ? '添加规格' : '编辑规格'" :visible.sync="dialogVisible" width="50%">
      <el-form :model="specForm" :rules="rules" ref="specForm" label-width="100px">
        <el-form-item label="商品" prop="productId" v-if="dialogType === 'add'">
          <el-select v-model="specForm.productId" placeholder="请选择商品">
            <el-option 
              v-for="item in products" 
              :key="item.id" 
              :label="item.name" 
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="规格名称" prop="name">
          <el-input v-model="specForm.name"></el-input>
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="specForm.price" :precision="2" :step="0.1" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch v-model="specForm.status"></el-switch>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { get, post, put, del } from '@/utils/request'

export default {
  name: 'ProductSpecs',
  data() {
    return {
      loading: false,
      products: [],
      selectedProduct: null,
      specs: [],
      dialogVisible: false,
      dialogType: 'add',
      specForm: {
        id: '',
        productId: '',
        name: '',
        price: 0,
        status: true,
        sort: 0
      },
      rules: {
        productId: [
          { required: true, message: '请选择商品', trigger: 'change' }
        ],
        name: [
          { required: true, message: '请输入规格名称', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        price: [
          { required: true, message: '请输入价格调整', trigger: 'blur' }
        ],
        sort: [
          { required: true, message: '请输入排序值', trigger: 'blur' }
        ]
      }
    }
  },
  filters: {
    formatDate(date) {
      if (!date) return '';
      return new Date(date).toLocaleString();
    }
  },
  methods: {
    // 加载商品列表
    async loadProducts() {
      try {
        const response = await get('/api/product/getAllProduct')
        if (response.code === 200) {
          this.products = response.list
        } else {
          this.$message.error(response.message || '获取商品列表失败')
        }
      } catch (error) {
        console.error('获取商品列表失败:', error)
        this.$message.error('获取商品列表失败，请稍后重试')
      }
    },
    
    // 加载规格列表
    async loadSpecs() {
      if (!this.selectedProduct) {
        this.specs = []
        return
      }
      
      this.loading = true
      try {
        const response = await get(`/api/product-spec/list?productId=${this.selectedProduct}`)
        if (response.code === 200) {
          this.specs = response.data || []
        } else {
          this.$message.error(response.message || '获取规格列表失败')
        }
      } catch (error) {
        console.error('获取规格列表失败:', error)
        this.$message.error('获取规格列表失败，请稍后重试')
      } finally {
        this.loading = false
      }
    },
    
    // 商品选择变化
    handleProductChange() {
      this.loadSpecs()
    },
    
    // 添加规格
    handleAdd() {
      this.dialogType = 'add'
      this.dialogVisible = true
      this.specForm = {
        id: '',
        productId: this.selectedProduct || '',
        name: '',
        price: 0,
        status: true,
        sort: 0
      }
    },
    
    // 编辑规格
    handleEdit(row) {
      this.dialogType = 'edit'
      this.dialogVisible = true
      this.specForm = {
        id: row.id,
        productId: row.productId,
        name: row.name,
        price: row.price,
        status: row.status,
        sort: row.sort
      }
    },
    
    // 切换规格状态
    async handleToggleStatus(row) {
      const newStatus = !row.status
      const actionText = newStatus ? '启用' : '禁用'
      
      try {
        const response = await put('/api/product-spec/update', {
          id: row.id,
          productId: row.productId,
          name: row.name,
          price: row.price,
          status: newStatus
        })
        
        if (response.code === 200) {
          row.status = newStatus
          this.$message({
            type: 'success',
            message: `${actionText}成功!`
          })
        } else {
          this.$message.error(response.message || `${actionText}失败`)
        }
      } catch (error) {
        console.error(`${actionText}规格失败:`, error)
        this.$message.error(`${actionText}失败，请稍后重试`)
      }
    },
    
    // 删除规格
    handleDelete(row) {
      this.$confirm('确认删除该规格?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await del(`/api/product-spec/delete?id=${row.id}`)
          if (response.code === 200) {
            this.$message({
              type: 'success',
              message: '删除成功!'
            })
            this.loadSpecs()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除规格失败:', error)
          this.$message.error('删除失败，请稍后重试')
        }
      }).catch(() => {})
    },
    
    // 提交表单
    submitForm() {
      this.$refs.specForm.validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.dialogType === 'add') {
              response = await post('/api/product-spec/create', this.specForm)
            } else {
              response = await put('/api/product-spec/update', this.specForm)
            }
            
            if (response.code === 200) {
              this.$message({
                type: 'success',
                message: this.dialogType === 'add' ? '添加成功!' : '更新成功!'
              })
              this.dialogVisible = false
              this.loadSpecs()
            } else {
              this.$message.error(response.message || (this.dialogType === 'add' ? '添加失败' : '更新失败'))
            }
          } catch (error) {
            console.error(this.dialogType === 'add' ? '添加规格失败:' : '更新规格失败:', error)
            this.$message.error((this.dialogType === 'add' ? '添加' : '更新') + '失败，请稍后重试')
          }
        } else {
          return false
        }
      })
    }
  },
  mounted() {
    this.loadProducts()
    // 从路由参数中获取商品ID
    const productId = this.$route.query.productId
    if (productId) {
      this.selectedProduct = Number(productId)
      this.loadSpecs()
    }
  },
  watch: {
    '$route.query.productId': {
      handler(newVal) {
        if (newVal) {
          this.selectedProduct = Number(newVal)
          this.loadSpecs()
        }
      },
      immediate: true
    }
  }
}
</script>

<style lang="scss" scoped>
.specs-container {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.filter-container {
  margin-bottom: 20px;
  display: flex;
  gap: 20px;
  align-items: center;
}

.el-select {
  width: 300px;
}

.price-increase {
  color: #f56c6c;
}

.price-decrease {
  color: #67c23a;
}
</style> 