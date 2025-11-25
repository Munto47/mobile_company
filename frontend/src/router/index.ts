import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router';
import MainLayout from '@/layouts/MainLayout.vue';
import { roleAllows, roleHomePath, type UserRole } from '@/constants/roles';

const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    component: () => import('@/views/auth/LoginView.vue'),
    meta: { public: true }
  },
  {
    path: '/',
    component: MainLayout,
    children: [
      { path: '', redirect: '/dashboard' },
      {
        path: 'dashboard',
        component: () => import('@/views/dashboard/DashboardView.vue'),
        meta: { roles: ['USER', 'ADMIN', 'CUSTOMER_SERVICE', 'REPAIR'] }
      },
      {
        path: 'customers',
        component: () => import('@/views/customer/CustomerAccounts.vue'),
        meta: { roles: ['USER'] }
      },
      {
        path: 'billing',
        component: () => import('@/views/billing/BillingCenter.vue'),
        meta: { roles: ['USER'] }
      },
      {
        path: 'service-requests',
        component: () => import('@/views/service/RepairRequestView.vue'),
        meta: { roles: ['USER'] }
      },
      {
        path: 'complaints',
        component: () => import('@/views/complaint/ComplaintCenter.vue'),
        meta: { roles: ['USER'] }
      },
      {
        path: 'support/complaints',
        component: () => import('@/views/support/SupportComplaintView.vue'),
        meta: { roles: ['CUSTOMER_SERVICE', 'ADMIN'] }
      },
      {
        path: 'repair/workbench',
        component: () => import('@/views/repair/RepairWorkbench.vue'),
        meta: { roles: ['REPAIR', 'ADMIN'] }
      },
      {
        path: 'admin/overview',
        component: () => import('@/views/admin/AdminOverview.vue'),
        meta: { roles: ['ADMIN'] }
      },
      {
        path: 'admin/users',
        component: () => import('@/views/admin/AdminUserManage.vue'),
        meta: { roles: ['ADMIN'] }
      },
      {
        path: 'admin/ops',
        component: () => import('@/views/admin/AdminOpsBoard.vue'),
        meta: { roles: ['ADMIN'] }
      }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/dashboard' }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

import { useUserStore } from '@/stores/user';

router.beforeEach(async (to, from, next) => {
  const store = useUserStore();
  if (to.meta.public) {
    next();
    return;
  }
  if (!store.token) {
    next('/login');
    return;
  }
  if (!store.profile) {
    try {
      await store.fetchProfile();
    } catch (error) {
      await store.logout();
      return;
    }
  }
  const role = store.profile?.role as UserRole | undefined;
  const allowed = roleAllows(role, to.meta.roles as UserRole[] | undefined);
  if (!allowed) {
    next(roleHomePath[role || 'USER']);
    return;
  }
  next();
});

export default router;
