<template>
  <div class="user-container">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <span>用户管理</span>
        <el-button style="float: right; padding: 3px 0" type="text" @click="handleAdd">新增用户</el-button>
      </div>

      <el-table
        v-loading="loading"
        :data="userList"
        border
        style="width: 100%"
      >
        <el-table-column
          prop="id"
          label="ID"
          width="80"
          align="center"
        />
        
        <el-table-column
          label="头像"
          width="100"
          align="center"
        >
          <template slot-scope="scope">
            <el-avatar :size="40" :src="scope.row.avatar"></el-avatar>
          </template>
        </el-table-column>

        <el-table-column
          prop="nickname"
          label="昵称"
          width="150"
          align="center"
        />

        <el-table-column
          prop="phone"
          label="手机号"
          width="150"
          align="center"
        />

        <el-table-column
          label="性别"
          width="100"
          align="center"
        >
          <template slot-scope="scope">
            <el-tag :type="scope.row.gender === 1 ? 'primary' : 'info'">
              {{ scope.row.gender === 1 ? '男' : scope.row.gender === 2 ? '女' : '未知' }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column
          label="操作"
          align="center"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="handleEdit(scope.row)"
            >编辑</el-button>
            <el-button
              size="mini"
              type="danger"
              @click="handleDelete(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 编辑/新增用户对话框 -->
      <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
        <el-form :model="userForm" :rules="rules" ref="userForm" label-width="100px">
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="userForm.phone" placeholder="请输入手机号"></el-input>
          </el-form-item>
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="userForm.nickname" placeholder="请输入昵称"></el-input>
          </el-form-item>
          <el-form-item label="性别" prop="gender">
            <el-select v-model="userForm.gender" placeholder="请选择性别">
              <el-option label="未知" :value="0"></el-option>
              <el-option label="男" :value="1"></el-option>
              <el-option label="女" :value="2"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="密码" prop="password" v-if="dialogType === 'add'">
            <el-input v-model="userForm.password" type="password" placeholder="请输入密码"></el-input>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="submitForm">确 定</el-button>
        </div>
      </el-dialog>
    </el-card>
  </div>
</template>

<script>
import { get, post, put, del } from '@/utils/request'

export default {
  name: 'SystemUser',
  data() {
    return {
      loading: false,
      userList: [],
      dialogVisible: false,
      dialogType: 'add', // 'add' or 'edit'
      userForm: {
        phone: '',
        nickname: '',
        gender: 0,
        password: ''
      },
      rules: {
        phone: [
          { required: true, message: '请输入手机号', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
        ],
        nickname: [
          { required: true, message: '请输入昵称', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能小于6位', trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    dialogTitle() {
      return this.dialogType === 'add' ? '新增用户' : '编辑用户'
    }
  },
  created() {
    this.getUserList()
  },
  methods: {
    async getUserList() {
      try {
        this.loading = true
        const res = await get('/api/user/all')
        this.userList = res.data || []
      } catch (error) {
        console.error('获取用户列表失败:', error)
        this.$message.error('获取用户列表失败')
      } finally {
        this.loading = false
      }
    },
    handleAdd() {
      this.dialogType = 'add'
      this.userForm = {
        phone: '',
        nickname: '',
        gender: 0,
        password: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogType = 'edit'
      this.userForm = {
        id: row.id,
        phone: row.phone,
        nickname: row.nickname,
        gender: row.gender
      }
      this.dialogVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该用户?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await del(`/member/delete/${row.id}`)
          this.$message.success('删除成功')
          this.getUserList()
        } catch (error) {
          console.error('删除用户失败:', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {})
    },
    submitForm() {
      this.$refs.userForm.validate(async (valid) => {
        if (valid) {
          try {
            if (this.dialogType === 'add') {
              await post('/member/add', this.userForm)
              this.$message.success('新增成功')
            } else {
              await put(`/member/update/${this.userForm.id}`, this.userForm)
              this.$message.success('编辑成功')
            }
            this.dialogVisible = false
            this.getUserList()
          } catch (error) {
            console.error(this.dialogType === 'add' ? '新增用户失败:' : '编辑用户失败:', error)
            this.$message.error(this.dialogType === 'add' ? '新增失败' : '编辑失败')
          }
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.user-container {
  padding: 20px;

  .el-card {
    .clearfix {
      display: flex;
      align-items: center;
      justify-content: space-between;
      
      span {
        font-size: 16px;
        font-weight: 500;
      }
    }
  }

  .el-avatar {
    display: inline-block;
  }
}
</style> 