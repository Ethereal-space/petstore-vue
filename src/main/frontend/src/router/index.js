import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/',
    component: () => import('../components/AppLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue')
      },
      {
        path: 'categories',
        name: 'Categories',
        component: () => import('../views/CategoryList.vue')
      },
      {
        path: 'products',
        name: 'Products',
        component: () => import('../views/ProductList.vue')
      },
      {
        path: 'items',
        name: 'Items',
        component: () => import('../views/ItemList.vue')
      },
      {
        path: 'accounts',
        name: 'Accounts',
        component: () => import('../views/AccountList.vue')
      },
      {
        path: 'orders',
        name: 'Orders',
        component: () => import('../views/OrderList.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const username = sessionStorage.getItem('username')
  if (to.path !== '/login' && !username) {
    next('/login')
  } else {
    next()
  }
})

export default router
