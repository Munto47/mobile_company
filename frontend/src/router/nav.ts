import type { UserRole } from '@/constants/roles';

export type NavItem = {
  path: string;
  label: string;
  roles?: UserRole[];
};

export const appNavs: NavItem[] = [
  { path: '/dashboard', label: '总览', roles: ['USER', 'ADMIN', 'CUSTOMER_SERVICE', 'REPAIR'] },
  { path: '/customers', label: '账户', roles: ['USER'] },
  { path: '/billing', label: '账单', roles: ['USER'] },
  { path: '/service-requests', label: '维修申请', roles: ['USER'] },
  { path: '/complaints', label: '投诉申请', roles: ['USER'] },
  { path: '/support/complaints', label: '客服工单', roles: ['CUSTOMER_SERVICE', 'ADMIN'] },
  { path: '/repair/workbench', label: '维修工单', roles: ['REPAIR', 'ADMIN'] },
  { path: '/admin/overview', label: '管理员', roles: ['ADMIN'] },
  { path: '/admin/users', label: '用户与权限', roles: ['ADMIN'] },
  { path: '/admin/ops', label: '运营看板', roles: ['ADMIN'] }
];
