<template>
  <el-card>
    <div class="header">
      <div>
        <h3>账单与缴费</h3>
        <p class="sub">选择套餐并完成本月缴费</p>
      </div>
      <el-tag type="info" size="large">套餐可随月更换</el-tag>
    </div>
    <el-form inline :model="paymentForm" class="payment-form">
      <el-form-item label="账户ID">
        <el-input-number v-model="paymentForm.accountId" :min="1" />
      </el-form-item>
      <el-form-item label="套餐">
        <el-select v-model="paymentForm.planCode" placeholder="选择套餐">
          <el-option v-for="plan in plans" :key="plan.code" :label="planLabel(plan)" :value="plan.code">
            <div class="plan-option">
              <span class="plan-name">{{ plan.name }}</span>
              <span class="plan-meta">￥{{ plan.price }}/月 · {{ plan.data }} · {{ plan.voice }}</span>
            </div>
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="支付渠道">
        <el-select v-model="paymentForm.channel" placeholder="请选择">
          <el-option label="支付宝" value="ALIPAY" />
          <el-option label="微信支付" value="WECHAT" />
          <el-option label="银联" value="UNIONPAY" />
        </el-select>
      </el-form-item>
      <el-form-item label="金额">
        <el-input-number v-model="paymentForm.amount" :min="1" :step="10" :precision="2" />
      </el-form-item>
      <el-button type="primary" @click="handlePay">立即缴费</el-button>
    </el-form>
    <el-divider />
    <div class="plan-cards">
      <el-card v-for="plan in plans" :key="plan.code" shadow="hover" class="plan-card" @click="selectPlan(plan)">
        <div class="plan-title">{{ plan.name }}</div>
        <div class="plan-price">￥{{ plan.price }} / 月</div>
        <div class="plan-meta">{{ plan.data }} · {{ plan.voice }}</div>
      </el-card>
    </div>
    <el-divider />
    <el-table :data="payments">
      <el-table-column prop="paymentId" label="支付单号" />
      <el-table-column prop="planCode" label="套餐" />
      <el-table-column prop="channel" label="渠道" />
      <el-table-column prop="amount" label="金额" />
      <el-table-column prop="status" label="状态" />
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { billingApi } from '@/api/modules/billing';

const payments = ref<any[]>([]);
const paymentForm = reactive({ accountId: 1, channel: 'ALIPAY', amount: 100, planCode: 'BASIC' });

const plans = [
  { code: 'BASIC', name: '基础包', price: 49, data: '10GB 流量', voice: '100 分钟' },
  { code: 'PLUS', name: '畅享包', price: 99, data: '40GB 流量', voice: '300 分钟' },
  { code: 'PRO', name: '至尊包', price: 169, data: '100GB 流量', voice: '1000 分钟' }
];

const fetchPayments = async () => {
  const res = await billingApi.listPayments(paymentForm.accountId);
  payments.value = res.data ?? [];
};

const planLabel = (plan: (typeof plans)[number]) => `${plan.name} · ￥${plan.price}/月`;

const selectPlan = (plan: (typeof plans)[number]) => {
  paymentForm.planCode = plan.code;
  paymentForm.amount = plan.price;
};

const handlePay = async () => {
  await billingApi.createPayment(paymentForm);
  ElMessage.success('支付成功');
  await fetchPayments();
};

onMounted(fetchPayments);
</script>

<style scoped>
.payment-form {
  margin-bottom: 24px;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.sub {
  color: #6b7280;
  margin: 4px 0 0;
}
.plan-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}
.plan-card {
  cursor: pointer;
  border: 1px solid #e5e7eb;
}
.plan-title {
  font-weight: 700;
}
.plan-price {
  font-size: 18px;
  color: #1f5eff;
  margin: 6px 0;
}
.plan-meta {
  color: #6b7280;
  font-size: 13px;
}
.plan-option {
  display: flex;
  flex-direction: column;
}
.plan-option .plan-meta {
  color: #6b7280;
  font-size: 12px;
}
</style>
