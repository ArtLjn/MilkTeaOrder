<template>
  <div class="products-container">
    <el-card>
      <div slot="header" class="header">
        <span>商品列表</span>
        <el-button type="primary" size="small" @click="handleAdd">添加商品</el-button>
      </div>
      
      <!-- Add category filter -->
      <div class="filter-container">
        <el-select v-model="selectedCategory" placeholder="选择分类" clearable @change="handleCategoryChange">
          <el-option label="全部" :value="0"></el-option>
          <el-option label="奶茶" :value="1"></el-option>
          <el-option label="果茶" :value="2"></el-option>
          <el-option label="特调" :value="3"></el-option>
        </el-select>
        <el-input
          v-model="searchName"
          placeholder="搜索商品名称"
          clearable
          @clear="handleSearchClear"
          @input="handleSearchInput"
          class="search-input"
        >
          <el-button slot="append" icon="el-icon-search"></el-button>
        </el-input>
      </div>
      
      <el-table 
        :data="filteredProducts" 
        style="width: 100%"
        height="500"
        border>
        <el-table-column prop="name" label="商品名称" min-width="150"></el-table-column>
        <el-table-column prop="price" label="价格" width="100">
          <template slot-scope="scope">
            ¥{{ scope.row.price.toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column prop="categoryId" label="分类" width="100">
          <template slot-scope="scope">
            {{ getCategoryName(scope.row.categoryId) }}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column label="商品图片" width="120">
          <template slot-scope="scope">
            <el-image 
              style="width: 60px; height: 60px"
              :src="scope.row.image"
              :preview-src-list="[scope.row.image]">
            </el-image>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status ? 'success' : 'info'">
              {{ scope.row.status ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="380" fixed="right">
          <template slot-scope="scope">
            <el-button 
              size="mini" 
              type="primary" 
              @click="handleEdit(scope.row)">编辑</el-button>
            <el-button 
              size="mini" 
              type="success" 
              @click="handleSpecs(scope.row)">规格管理</el-button>
            <el-button 
              size="mini" 
              :type="scope.row.status ? 'warning' : 'success'"
              @click="handleToggleStatus(scope.row)"
            >
              {{ scope.row.status ? '下架' : '上架' }}
            </el-button>
            <el-button 
              size="mini" 
              type="danger" 
              @click="handleDelete(scope.row)">删除</el-button>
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

    <!-- Add Product Dialog -->
    <el-dialog :title="dialogType === 'add' ? '添加商品' : '编辑商品'" :visible.sync="dialogVisible" width="50%">
      <el-form :model="productForm" :rules="rules" ref="productForm" label-width="100px">
        <el-form-item label="商品名称" prop="name">
          <el-input v-model="productForm.name"></el-input>
        </el-form-item>
        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="productForm.categoryId" placeholder="请选择分类">
            <el-option label="奶茶" value=1></el-option>
            <el-option label="果茶" value=2></el-option>
            <el-option label="特调" value=3></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="商品价格" prop="price">
          <el-input-number v-model="productForm.price" :precision="2" :step="0.1" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="商品描述" prop="description">
          <el-input type="textarea" v-model="productForm.description"></el-input>
        </el-form-item>
        <el-form-item label="商品图片" prop="image">
          <el-upload
            class="avatar-uploader"
            action="#"
            :show-file-list="false"
            :auto-upload="false"
            :on-change="handleImageChange"
            :before-upload="beforeImageUpload">
            <img v-if="productForm.image" :src="productForm.image" class="avatar">
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
          </el-upload>
        </el-form-item>
        <el-form-item label="商品状态" prop="status">
          <el-switch v-model="productForm.status"></el-switch>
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
import { uploadImage, validateImage } from '@/utils/upload'
import { get, post,put,del } from '@/utils/request'
export default {
  name: 'ProductList',
  data() {
    return {
      products: [],
      selectedCategory: '',
      searchName: '',
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogType: 'add',
      productForm: {
        id: '',
        name: '',
        categoryId: '',
        price: 0,
        description: '',
        image: '',
        status: true
      },
      rules: {
        name: [
          { required: true, message: '请输入商品名称', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        categoryId: [
          { required: true, message: '请选择商品分类', trigger: 'change' }
        ],
        price: [
          { required: true, message: '请输入商品价格', trigger: 'blur' }
        ],
        description: [
          { required: true, message: '请输入商品描述', trigger: 'blur' }
        ],
        image: [
          { required: true, message: '请上传商品图片', trigger: 'change' }
        ]
      }
    }
  },
  computed: {
    filteredProducts() {
      let result = this.products
      
      // Filter by category
      if (this.selectedCategory) {
        result = result.filter(product => product.categoryId === this.selectedCategory)
      }
      
      // Filter by name
      if (this.searchName) {
        const searchLower = this.searchName.toLowerCase()
        result = result.filter(product => 
          product.name.toLowerCase().includes(searchLower)
        )
      }
      
      return result
    }
  },
  methods: {
    handleAdd() {
      this.dialogType = 'add'
      this.dialogVisible = true
      this.productForm = {
        id: '',
        name: '',
        categoryId: '',
        price: 0,
        description: '',
        image: '',
        status: true
      }
    },
    handleEdit(row) {
      this.dialogType = 'edit'
      this.dialogVisible = true
      this.productForm = {
        id: row.id,
        name: row.name,
        categoryId: row.categoryId,
        price: row.price,
        description: row.description,
        image: row.image,
        status: row.status
      }
    },
    handleToggleStatus(row) {
      const newStatus = !row.status
      const actionText = newStatus ? '上架' : '下架'
      this.$confirm(`确认${actionText}该商品?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        put(`/api/product/updateProductStatus?id=${row.id}&status=${newStatus}`).then(response => {
          if (response.code === 200) {
            row.status = newStatus
            this.$message({
              type: 'success',
              message: `${actionText}成功!`
            })
          } else {
            this.$message.error(response.message || `${actionText}失败`)
          }
        }).catch(() => {
          this.$message.error(`${actionText}失败，请稍后重试`)
        })
      }).catch(() => {})
    },
    handleDelete(row) {
      this.$confirm('确认删除该商品?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        del(`/api/product/deleteProduct?id=${row.id}`).then(response => {
          if (response.code === 200) {
            this.$message({
              type: 'success',
              message: '删除成功!'
            })
            this.loadProducts() // 重新加载商品列表
          } else {
            this.$message.error(response.message || '删除失败')
          }
        }).catch(() => {
          this.$message.error('删除失败，请稍后重试')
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
    },
    handleCategoryChange() {
      // Reset to first page when filter changes
      this.currentPage = 1
    },
    handleSearchClear() {
      this.searchName = ''
      this.currentPage = 1
    },
    handleSearchInput() {
      this.currentPage = 1
    },
    submitForm() {
      this.$refs.productForm.validate((valid) => {
        if (valid) {
          // 准备提交的数据
          const productData = {
            id: this.productForm.id,
            name: this.productForm.name,
            categoryId: this.productForm.categoryId,
            price: this.productForm.price,
            description: this.productForm.description,
            image: this.productForm.image,
            status: this.productForm.status
          }

          // 根据dialogType决定调用哪个API
          if (this.dialogType === 'add') {
            post('/api/product/createProduct', productData)
              .then(response => {
                if (response.code === 200) {
                  this.$message({
                    type: 'success',
                    message: '添加商品成功!'
                  })
                  this.dialogVisible = false
                  this.loadProducts()  
                } else {
                  this.$message.error(response.message || '添加商品失败')
                }
              })
              .catch(error => {
                console.error('创建商品失败:', error)
                this.$message.error('添加商品失败，请稍后重试')
              })
          } else {
            // 使用PUT方法更新商品
            put('/api/product/updateProduct', productData)
              .then(response => {
                if (response.code === 200) {
                  this.$message({
                    type: 'success',
                    message: '更新商品成功!'
                  })
                  this.dialogVisible = false
                  this.loadProducts()
                } else {
                  this.$message.error(response.message || '更新商品失败')
                }
              })
              .catch(error => {
                console.error('更新商品失败:', error)
                this.$message.error('更新商品失败，请稍后重试')
              })
          }
        } else {
          return false
        }
      })
    },
    async handleImageChange(file) {
      try {
        const response = await uploadImage(file.raw)
        console.log('上传图片响应', response.code)
        if (response.code === 200) {
          this.productForm.image = response.data.fileDownloadUri
          this.$message({
            type: 'success',
            message: '图片上传成功'
          })
        } else {
          this.$message.error('图片上传失败')
        }
      } catch (error) {
        console.error('上传图片失败:', error)
        this.$message.error('图片上传失败，请稍后重试')
      }
    },
    beforeImageUpload(file) {
      const validation = validateImage(file)
      if (!validation.valid) {
        this.$message.error(validation.message)
      }
      return validation.valid
    },
    loadProducts() {
      return get('/api/product/getAllProduct')
        .then(response => {
          this.products = response.list
        })
        .catch(error => {
          console.error('获取商品列表失败:', error)
          this.$message.error('获取商品列表失败，请稍后重试')
        })
    },
    getCategoryName(categoryId) {
      const categoryMap = {
        1: '奶茶',
        2: '果茶',
        3: '特调'
      }
      return categoryMap[categoryId] || '未知'
    },
    // 跳转到规格管理
    handleSpecs(row) {
      this.loadProducts().then(() => {
        this.$router.push({
          path: '/product/specs',
          query: { productId: row.id }
        })
      })
    },
  },
  mounted() {
    this.loadProducts()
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

.filter-container {
  margin-bottom: 20px;
  display: flex;
  gap: 20px;
  align-items: center;
}

.search-input {
  width: 300px;
}

.pagination-container {
  margin-top: 20px;
  text-align: right;
}

.avatar-uploader {
  .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    &:hover {
      border-color: #409EFF;
    }
  }
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  line-height: 178px;
  text-align: center;
}

.avatar {
  width: 178px;
  height: 178px;
  display: block;
}

// 添加表格样式
.el-table {
  margin-top: 20px;
  
  .el-image {
    border-radius: 4px;
  }
}
</style> 