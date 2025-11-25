<template>
  <el-card shadow="never">
    <div class="panel-header">
      <div>
        <div class="title">客服工单</div>
        <div class="sub">按优先级处理投诉，及时更新状态</div>
      </div>
      <el-button type="primary" link @click="refresh" :loading="loading">刷新</el-button>
    </div>
    <el-table :data="complaints" size="small" :loading="loading">
      <el-table-column prop="complaintId" label="编号" width="90" />
      <el-table-column prop="customerId" label="客户ID" width="90" />
      <el-table-column prop="category" label="类型" />
      <el-table-column prop="content" label="内容" />
      <el-table-column prop="status" label="状态" width="110">
        <template #default="{ row }">
          <el-tag size="small" :type="statusTag(row.status)">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="resolution" label="处理结果" />
      <el-table-column prop="createdAt" label="创建时间" width="170" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button size="small" type="primary" text @click="markProcessing(row)">标记处理中</el-button>
          <el-button size="small" type="success" text @click="markResolved(row)">完成</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { complaintApi } from '@/api/modules/complaint';

type Complaint = {
  complaintId: number;
  customerId: number;
  category: string;
  content: string;
  status: string;
  resolution?: string;
  createdAt?: string;
};

const complaints = ref<Complaint[]>([]);
const loading = ref(false);

const statusTag = (status: string) => {
  if (status === 'OPEN') return 'info';
  if (status === 'IN_PROGRESS') return 'warning';
  if (status === 'RESOLVED' || status === 'CLOSED') return 'success';
  return 'default';
};

const fetchComplaints = async () => {
  loading.value = true;
  try {
    const res = await complaintApi.list();
    complaints.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const refresh = fetchComplaints;

const markProcessing = async (row: Complaint) => {
  await complaintApi.update(row.complaintId, { status: 'IN_PROGRESS', resolution: row.resolution });
  ElMessage.success('已标记处理中');
  await fetchComplaints();
};

const markResolved = async (row: Complaint) => {
  await complaintApi.update(row.complaintId, { status: 'RESOLVED', resolution: row.resolution || '已完成' });
  ElMessage.success('已完成');
  await fetchComplaints();
};

onMounted(fetchComplaints);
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
