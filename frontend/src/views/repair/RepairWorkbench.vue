<template>
  <el-card shadow="never">
    <div class="panel-header">
      <div>
        <div class="title">维修工单</div>
        <div class="sub">接单、更新进度、标记完结</div>
      </div>
      <el-button type="primary" link @click="refresh" :loading="loading">刷新</el-button>
    </div>
    <el-table :data="tickets" size="small" :loading="loading">
      <el-table-column prop="ticketId" label="工单号" width="90" />
      <el-table-column prop="accountId" label="账户ID" width="100" />
      <el-table-column prop="deviceModel" label="设备" />
      <el-table-column prop="status" label="状态" width="110">
        <template #default="{ row }">
          <el-tag size="small" :type="statusTag(row.status)">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="assignedEngineer" label="工程师" />
      <el-table-column prop="createdAt" label="创建时间" width="170" />
      <el-table-column label="操作" width="220" fixed="right">
        <template #default="{ row }">
          <el-button size="small" type="primary" text @click="takeOrder(row)">接单</el-button>
          <el-button size="small" type="success" text @click="finishOrder(row)">完结</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue';
import { ElMessage } from 'element-plus';
import { serviceRequestApi } from '@/api/modules/serviceRequest';
import { useUserStore } from '@/stores/user';

type Ticket = {
  ticketId: number;
  accountId: number;
  deviceModel: string;
  status: string;
  assignedEngineer?: string;
  createdAt?: string;
};

const tickets = ref<Ticket[]>([]);
const loading = ref(false);
const userStore = useUserStore();
const engineerName = computed(() => userStore.profile?.username || '工程师');

const statusTag = (status: string) => {
  if (status === 'PENDING') return 'info';
  if (status === 'IN_PROGRESS') return 'warning';
  if (status === 'DONE' || status === 'COMPLETED') return 'success';
  return 'default';
};

const fetchTickets = async () => {
  loading.value = true;
  try {
    const res = await serviceRequestApi.list();
    tickets.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const refresh = fetchTickets;

const takeOrder = async (row: Ticket) => {
  await serviceRequestApi.update(row.ticketId, { status: 'IN_PROGRESS', assignedEngineer: engineerName.value });
  ElMessage.success('已接单');
  await fetchTickets();
};

const finishOrder = async (row: Ticket) => {
  await serviceRequestApi.update(row.ticketId, { status: 'DONE', assignedEngineer: row.assignedEngineer || engineerName.value });
  ElMessage.success('已完结');
  await fetchTickets();
};

onMounted(fetchTickets);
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
