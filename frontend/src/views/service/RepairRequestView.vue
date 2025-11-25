<template>
  <el-row :gutter="20">
    <el-col :span="12">
      <el-card>
        <h3>提交维修申请</h3>
        <el-form :model="form" label-width="120px">
          <el-form-item label="账户ID">
            <el-input-number v-model="form.accountId" :min="1" />
          </el-form-item>
          <el-form-item label="设备型号">
            <el-select v-model="form.deviceModel" filterable placeholder="选择设备或输入">
              <el-option v-for="item in deviceOptions" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>
          <el-form-item label="故障描述">
            <el-select v-model="form.description" filterable allow-create default-first-option placeholder="请选择或输入">
              <el-option v-for="item in issueOptions" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>
          <el-button type="primary" @click="handleSubmit">提交</el-button>
        </el-form>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card>
        <div class="list-header">
          <h3>我的维修记录</h3>
          <el-input-number v-model="queryAccountId" :min="1" size="small" placeholder="账户ID" />
          <el-button size="small" type="primary" @click="fetchList" :loading="loading">刷新</el-button>
        </div>
        <el-table :data="tickets" size="small" :loading="loading">
          <el-table-column prop="ticketId" label="工单号" width="100" />
          <el-table-column prop="deviceModel" label="设备" />
          <el-table-column prop="description" label="描述" />
          <el-table-column prop="status" label="状态" width="110">
            <template #default="{ row }">
              <el-tag size="small" :type="statusTag(row.status)">{{ row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="assignedEngineer" label="工程师" width="120" />
          <el-table-column prop="createdAt" label="创建时间" width="170" />
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { serviceRequestApi } from '@/api/modules/serviceRequest';

const form = reactive({ accountId: 1, deviceModel: '', description: '' });
const tickets = ref<any[]>([]);
const loading = ref(false);
const queryAccountId = ref<number | null>(1);
const deviceOptions = ['iPhone 15', '华为 Mate', '小米 14', 'OPPO Find', '其他设备'];
const issueOptions = ['无法开机', '碎屏/外观损伤', '信号弱/掉线', '电池续航差', '系统卡顿', '其他问题'];

const statusTag = (status: string) => {
  if (status === 'PENDING') return 'info';
  if (status === 'IN_PROGRESS') return 'warning';
  if (status === 'DONE' || status === 'COMPLETED') return 'success';
  return 'default';
};

const fetchList = async () => {
  loading.value = true;
  try {
    const params = queryAccountId.value ? { accountId: queryAccountId.value } : undefined;
    const res = await serviceRequestApi.list(params);
    tickets.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const handleSubmit = async () => {
  await serviceRequestApi.submit(form);
  ElMessage.success('工单提交成功');
  await fetchList();
};

onMounted(fetchList);
</script>

<style scoped>
.list-header {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}
</style>
