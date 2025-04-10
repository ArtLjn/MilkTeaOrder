<template>
  <div class="app-wrapper">
    <div class="sidebar-container" :class="{ 'is-collapsed': isCollapse }">
      <div class="logo-container">
        <router-link to="/" class="logo-link">
          <img src="../assets/logo.png" alt="Logo" class="logo-img">
          <span v-show="!isCollapse" class="logo-text">奶茶点单后台</span>
        </router-link>
      </div>
      
      <el-scrollbar wrap-class="scrollbar-wrapper">
        <el-menu
          :default-active="$route.path"
          :collapse="isCollapse"
          :collapse-transition="true"
          :unique-opened="true"
          mode="vertical"
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409EFF"
          router
        >
          <template v-for="route in routes">
            <el-menu-item 
              v-if="!route.children || route.children.length === 0" 
              :key="route.path"
              :index="route.path"
            >
              <i :class="route.meta.icon"></i>
              <span slot="title">{{ route.meta.title }}</span>
            </el-menu-item>

            <el-submenu 
              v-else 
              :key="route.path" 
              :index="route.path"
            >
              <template slot="title">
                <i :class="route.meta.icon"></i>
                <span>{{ route.meta.title }}</span>
              </template>
              <template v-for="child in route.children">
                <el-menu-item 
                  :key="route.path + '/' + child.path"
                  :index="route.path + '/' + child.path"
                >
                  <span>{{ child.meta.title }}</span>
                </el-menu-item>
              </template>
            </el-submenu>
          </template>
        </el-menu>
      </el-scrollbar>
    </div>

    <div class="main-container" :class="{ 'is-collapsed': isCollapse }">
      <div class="navbar">
        <div class="left-menu">
          <i 
            :class="['collapse-icon', isCollapse ? 'el-icon-s-unfold' : 'el-icon-s-fold']" 
            @click="toggleSidebar"
          ></i>
          <breadcrumb class="breadcrumb" />
        </div>
        
        <div class="right-menu">
          <el-dropdown trigger="click">
            <span class="el-dropdown-link">
              <el-avatar size="small" icon="el-icon-user"></el-avatar>
              <span class="username">{{ currentUser ? currentUser.username : 'Admin' }}</span>
              <i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item @click.native="handleLogout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </div>
      
      <app-main />
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Breadcrumb from './components/Breadcrumb'
import AppMain from './components/AppMain'

export default {
  name: 'MainLayout',
  components: {
    Breadcrumb,
    AppMain
  },
  data() {
    return {
      isCollapse: false,
      routes: [
        {
          path: '/dashboard',
          meta: { title: '首页', icon: 'el-icon-s-home' }
        },
        {
          path: '/order',
          meta: { title: '订单管理', icon: 'el-icon-s-order' },
          children: [
            {
              path: 'list',
              meta: { title: '订单列表' }
            },
            {
              path: 'statistics',
              meta: { title: '订单统计' }
            }
          ]
        },
        {
          path: '/product',
          meta: { title: '商品管理', icon: 'el-icon-goods' },
          children: [
            {
              path: 'list',
              meta: { title: '商品列表' }
            },
            {
              path: 'category',
              meta: { title: '商品分类' }
            },
            {
              path: 'specs',
              meta: { title: '规格管理' }
            }
          ]
        },
        {
          path: '/member',
          meta: { title: '会员管理', icon: 'el-icon-user' },
          children: [
            {
              path: 'list',
              meta: { title: '会员列表' }
            },
            {
              path: 'level',
              meta: { title: '会员等级' }
            }
          ]
        },
        {
          path: '/marketing',
          meta: { title: '营销管理', icon: 'el-icon-present' },
          children: [
            {
              path: 'coupon',
              meta: { title: '优惠券' }
            },
            {
              path: 'activity',
              meta: { title: '活动管理' }
            }
          ]
        },
        {
          path: '/system',
          meta: { title: '系统设置', icon: 'el-icon-setting' },
          children: [
            {
              path: 'user',
              meta: { title: '用户管理' }
            },
            {
              path: 'role',
              meta: { title: '角色权限' }
            },
            {
              path: 'params',
              meta: { title: '参数设置' }
            }
          ]
        }
      ]
    }
  },
  computed: {
    ...mapGetters(['currentUser'])
  },
  methods: {
    toggleSidebar() {
      this.isCollapse = !this.isCollapse
    },
    handleLogout() {
      this.$store.dispatch('logout')
      this.$router.push('/login')
    }
  }
}
</script>

<style lang="scss" scoped>
.app-wrapper {
  position: relative;
  height: 100%;
  width: 100%;
}

.sidebar-container {
  position: fixed;
  top: 0;
  left: 0;
  bottom: 0;
  width: 210px;
  height: 100%;
  background-color: #304156;
  transition: width 0.3s;
  z-index: 1001;
  overflow: hidden;

  &.is-collapsed {
    width: 64px;

    .logo-container {
      padding: 10px;
      
      .logo-link {
        justify-content: center;
        
        .logo-img {
          margin: 0;
        }
      }
    }
  }
}

.logo-container {
  height: 60px;
  padding: 10px 16px;
  background: #2b2f3a;
  overflow: hidden;
  
  .logo-link {
    display: flex;
    align-items: center;
    height: 100%;
    text-decoration: none;
    
    .logo-img {
      width: 32px;
      height: 32px;
      margin-right: 12px;
    }
    
    .logo-text {
      color: #fff;
      font-size: 16px;
      font-weight: 600;
      white-space: nowrap;
    }
  }
}

.main-container {
  position: relative;
  margin-left: 210px;
  min-height: 100%;
  transition: margin-left 0.3s;
  
  &.is-collapsed {
    margin-left: 64px;
  }
}

.navbar {
  height: 60px;
  padding: 0 20px;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  
  .left-menu {
    display: flex;
    align-items: center;
    
    .collapse-icon {
      font-size: 20px;
      cursor: pointer;
      transition: color 0.3s;
      padding: 0 12px;
      
      &:hover {
        color: #409EFF;
      }
    }
    
    .breadcrumb {
      margin-left: 8px;
    }
  }
  
  .right-menu {
    .el-dropdown-link {
      display: flex;
      align-items: center;
      cursor: pointer;
      
      .username {
        margin: 0 8px;
        color: #606266;
      }
    }
  }
}

::v-deep {
  .scrollbar-wrapper {
    overflow-x: hidden !important;
  }
  
  .el-scrollbar__view {
    height: 100%;
  }

  .el-menu {
    border: none;
    height: 100%;
    width: 100% !important;
  }

  .el-menu--collapse {
    width: 64px !important;
  }

  .el-menu-item, .el-submenu__title {
    height: 50px;
    line-height: 50px;
    
    i {
      margin-right: 16px;
      font-size: 18px;
      vertical-align: middle;
    }
  }

  .el-submenu .el-menu-item {
    min-width: 210px !important;
    background-color: #1f2d3d !important;

    &:hover, &.is-active {
      background-color: #001528 !important;
    }
  }
}
</style> 