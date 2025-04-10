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
    path: '/orders',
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
    path: '/products',
    component: Layout,
    children: [
      {
        path: 'list',
        name: 'ProductList',
        component: () => import('../views/products/list.vue'),
        meta: { title: '商品管理', icon: 'product' }
      }
    ]
  }
]

const router = new VueRouter({
  routes
})

export default router 