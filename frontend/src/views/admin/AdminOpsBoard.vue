<template>
  <el-row :gutter="16">
    <el-col :span="12">
      <el-card shadow="never">
        <div class="panel-title">关键指标</div>
        <el-descriptions :column="1" border>
          <el-descriptions-item label="日活用户">8,120</el-descriptions-item>
          <el-descriptions-item label="客服平均响应">2m 10s</el-descriptions-item>
          <el-descriptions-item label="维修完结率">92%</el-descriptions-item>
          <el-descriptions-item label="账单支付成功率">98.6%</el-descriptions-item>
        </el-descriptions>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card shadow="never">
        <div class="panel-title">风险提醒</div>
        <el-timeline>
          <el-timeline-item type="warning" timestamp="今天">
            投诉高于平均值，建议调配客服资源
          </el-timeline-item>
          <el-timeline-item type="danger" timestamp="今天">
            部分账单支付渠道延时，关注支付成功率波动
          </el-timeline-item>
          <el-timeline-item type="info" timestamp="昨日">
            维修备件库存低于阈值，需补货
          </el-timeline-item>
        </el-timeline>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
</script>

<style scoped>
.panel-title {
  font-weight: 700;
  margin-bottom: 12px;
}
</style>
