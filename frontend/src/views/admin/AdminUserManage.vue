<template>
  <el-card shadow="never">
    <div class="panel-header">
      <div>
        <div class="title">用户与权限</div>
        <div class="sub">管理员可以分配客服/维修/管理员角色，普通用户保持 USER</div>
      </div>
      <el-button type="primary" link @click="refresh" :loading="loading">刷新</el-button>
    </div>
    <el-table :data="users" size="small" :loading="loading">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="role" label="角色" width="160">
        <template #default="{ row }">
          <el-select v-model="row.role" placeholder="角色" size="small" @change="onRoleChange(row)">
            <el-option v-for="r in roleOptions" :key="r.value" :value="r.value" :label="r.label" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="状态" width="120">
        <template #default>
          <el-tag size="small" type="success">活跃</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { RoleLabel, type UserRole } from '@/constants/roles';
import { authApi } from '@/api/modules/auth';

const roleOptions = Object.entries(RoleLabel).map(([value, label]) => ({ value, label }));
const users = ref<{ id: number; username: string; email: string; role: UserRole }[]>([]);
const loading = ref(false);

const fetchUsers = async () => {
  loading.value = true;
  try {
    const res = await authApi.listUsers();
    users.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const onRoleChange = async (row: { id: number; username: string; role: UserRole }) => {
  try {
    await authApi.updateUserRole(row.id, row.role);
    ElMessage.success(`已将 ${row.username} 设为 ${RoleLabel[row.role]}`);
  } catch (e) {
    ElMessage.error('更新失败');
    await fetchUsers();
  }
};

const refresh = fetchUsers;

onMounted(fetchUsers);
</script>

<style scoped>
.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}
.title {
  font-weight: 700;
  font-size: 16px;
}
.sub {
  color: #6b7280;
  font-size: 13px;
}
</style>
