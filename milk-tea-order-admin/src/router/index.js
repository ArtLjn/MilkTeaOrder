import Vue from 'vue'
import VueRouter from 'vue-router'
import Layout from '../layout/index.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/index.vue')
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/dashboard/index.vue'),
        meta: { title: 'Dashboard', icon: 'dashboard' }
      }
    ]
  },
  {
    path: '/order',
    component: Layout,
    children: [
      {
        path: 'list',
        name: 'OrderList',
        component: () => import('../views/orders/list.vue'),
        meta: { title: '订单管理', icon: 'order' }
      }
    ]
  },
  {
    path: '/product',
    component: Layout,
    children: [
      {
        path: 'list',
        name: 'ProductList',
        component: () => import('../views/products/list.vue'),
        meta: { title: '商品管理', icon: 'product' }
      },
      {
        path: 'specs',
        name: 'ProductSpecs',
        component: () => import('../views/products/specs.vue'),
        meta: { title: '商品规格', icon: 'el-icon-s-operation' }
      }
    ]
  },
  {
    path:"/member",
    component: Layout,
    children: [
      {
        path: 'list',
        name: 'MemberList',
        component: () => import('../views/members/list.vue'),
        meta: { title: '会员管理', icon: 'member' }
      }
    ]
  }
]

const router = new VueRouter({
  routes
})

export default router 