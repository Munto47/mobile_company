<template>
  <el-row :gutter="24">
    <el-col :span="12">
      <el-card>
        <h3>在线开户</h3>
        <el-form :model="form" label-width="100px">
          <el-form-item label="客户姓名">
            <el-input v-model="form.customerName" />
          </el-form-item>
          <el-form-item label="证件号码">
            <el-input v-model="form.idNumber" />
          </el-form-item>
          <el-form-item label="套餐代码">
            <el-input v-model="form.planCode" />
          </el-form-item>
          <el-form-item label="联系电话">
            <el-input v-model="form.contactNumber" />
          </el-form-item>
          <el-button type="primary" @click="handleCreate">提交申请</el-button>
        </el-form>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card>
        <h3>我的账户</h3>
        <el-table :data="accounts">
          <el-table-column prop="accountId" label="账户ID" width="120" />
          <el-table-column prop="planCode" label="套餐" />
          <el-table-column prop="status" label="状态" />
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { customerApi } from '@/api/modules/customer';

const form = reactive({
  customerName: '',
  idNumber: '',
  planCode: '',
  contactNumber: ''
});

const accounts = ref<any[]>([]);

const fetchAccounts = async () => {
  const res = await customerApi.listAccounts(1);
  accounts.value = res.data ?? [];
};

const handleCreate = async () => {
  await customerApi.createAccount({ ...form });
  ElMessage.success('开户申请已提交');
  await fetchAccounts();
};

onMounted(fetchAccounts);
</script>
