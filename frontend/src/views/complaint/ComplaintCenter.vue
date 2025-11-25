<template>
  <el-row :gutter="20">
    <el-col :span="10">
      <el-card>
        <h3>我要投诉</h3>
        <el-form :model="form" label-width="100px">
          <el-form-item label="客户ID">
            <el-input-number v-model="form.customerId" :min="1" />
          </el-form-item>
          <el-form-item label="投诉类型">
            <el-select v-model="form.category">
              <el-option v-for="item in complaintOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
          <el-form-item label="投诉内容">
            <el-select v-model="form.content" filterable allow-create default-first-option placeholder="请选择或输入">
              <el-option v-for="item in presetContents" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>
          <el-button type="primary" @click="handleSubmit">提交投诉</el-button>
        </el-form>
      </el-card>
    </el-col>
    <el-col :span="14">
      <el-card>
        <div class="list-header">
          <h3>我的投诉记录</h3>
          <el-input-number v-model="queryCustomerId" :min="1" size="small" placeholder="客户ID" />
          <el-button size="small" type="primary" @click="fetchList" :loading="loading">刷新</el-button>
        </div>
        <el-table :data="complaints" size="small" :loading="loading">
          <el-table-column prop="complaintId" label="编号" width="90" />
          <el-table-column prop="category" label="类型" width="110" />
          <el-table-column prop="content" label="内容" />
          <el-table-column prop="status" label="状态" width="110">
            <template #default="{ row }">
              <el-tag size="small" :type="statusTag(row.status)">{{ row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="resolution" label="处理结果" />
          <el-table-column prop="createdAt" label="创建时间" width="170" />
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { complaintApi } from '@/api/modules/complaint';

const form = reactive({ customerId: 1, category: 'SERVICE', content: '' });
const complaintOptions = [
  { label: '网络质量', value: 'NETWORK' },
  { label: '费用争议', value: 'BILLING' },
  { label: '客服服务', value: 'SERVICE' },
  { label: '其他', value: 'OTHER' }
];
const presetContents = [
  '宽带断网/速度慢',
  '套餐费用有误',
  '客服响应不及时',
  '语音质量差',
  '其他问题'
];
const complaints = ref<any[]>([]);
const loading = ref(false);
const queryCustomerId = ref<number | null>(1);

const statusTag = (status: string) => {
  if (status === 'OPEN') return 'info';
  if (status === 'IN_PROGRESS') return 'warning';
  if (status === 'RESOLVED' || status === 'CLOSED') return 'success';
  return 'default';
};

const fetchList = async () => {
  loading.value = true;
  try {
    const params = queryCustomerId.value ? { customerId: queryCustomerId.value } : undefined;
    const res = await complaintApi.list(params);
    complaints.value = res.data || [];
  } finally {
    loading.value = false;
  }
};

const handleSubmit = async () => {
  await complaintApi.submit(form);
  ElMessage.success('投诉已提交');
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
