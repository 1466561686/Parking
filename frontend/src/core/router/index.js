import { createRouter, createWebHistory } from 'vue-router'

const Login = () => import('../../views/login/Login.vue')
const Home = () => import('../../views/home/Home.vue')
const Dashboard = () => import('../../views/dashboard/Dashboard.vue')
const ParkingMap = () => import('../../views/parking/ParkingMap.vue')
const Reports = () => import('../../views/reports/Reports.vue')
const Cashier = () => import('../../views/cashier/Cashier.vue')
const ParkingRecords = () => import('../../views/records/ParkingRecords.vue')
const Members = () => import('../../views/members/Members.vue')

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: {
      requireAuth: false
    }
  },
  {
    path: '/home',
    name: 'Home',
    component: Home,
    meta: {
      requireAuth: true
    },
    children: [
      {
        path: '',
        name: 'Dashboard',
        component: Dashboard,
        meta: {
          requireAuth: true
        }
      },
      {
        path: 'parking-map',
        name: 'ParkingMap',
        component: ParkingMap,
        meta: {
          requireAuth: true
        }
      },
      {
        path: 'reports',
        name: 'Reports',
        component: Reports,
        meta: {
          requireAuth: true
        }
      },
      {
        path: 'cashier',
        name: 'Cashier',
        component: Cashier,
        meta: {
          requireAuth: true
        }
      },
      {
        path: 'parking-records',
        name: 'ParkingRecords',
        component: ParkingRecords,
        meta: {
          requireAuth: true
        }
      },
      {
        path: 'members',
        name: 'Members',
        component: Members,
        meta: {
          requireAuth: true
        }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.requireAuth) {
    const token = localStorage.getItem('token')
    if (token) {
      next()
    } else {
      next('/login')
    }
  } else {
    next()
  }
})

export default router
