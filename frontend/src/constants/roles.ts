export type UserRole = 'ADMIN' | 'CUSTOMER_SERVICE' | 'REPAIR' | 'USER';

export const RoleLabel: Record<UserRole, string> = {
  ADMIN: '管理员',
  CUSTOMER_SERVICE: '客服',
  REPAIR: '维修',
  USER: '用户'
};

export const roleHomePath: Record<UserRole, string> = {
  ADMIN: '/admin/overview',
  CUSTOMER_SERVICE: '/support/complaints',
  REPAIR: '/repair/workbench',
  USER: '/dashboard'
};

export const roleAllows = (role: string | undefined, allowList?: UserRole[]) => {
  if (!allowList || allowList.length === 0) return true;
  if (!role) return false;
  return allowList.includes(role as UserRole);
};
