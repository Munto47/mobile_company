<template>
  <div class="grid">
    <el-card v-for="card in cards" :key="card.title" class="stat" shadow="never">
      <div class="stat-header">
        <div class="stat-title">{{ card.title }}</div>
        <el-tag :type="card.tagType" size="small">{{ card.tag }}</el-tag>
      </div>
      <div class="stat-value">{{ card.value }}</div>
      <div class="stat-sub">{{ card.sub }}</div>
    </el-card>
  </div>
  <el-card class="panel" shadow="never">
    <div class="panel-title">本周事件流转</div>
    <el-table :data="events" size="small">
      <el-table-column prop="type" label="类型" width="120" />
      <el-table-column prop="count" label="数量" width="100" />
      <el-table-column prop="owner" label="责任组" />
      <el-table-column prop="eta" label="预估完成" width="160" />
      <el-table-column prop="status" label="状态" width="120">
        <template #default="{ row }">
          <el-tag size="small" :type="row.statusTag">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
const cards = [
  { title: '新增用户', value: '128', sub: '最近 7 天注册', tag: '用户', tagType: 'info' },
  { title: '客服处理', value: '64', sub: '投诉/咨询处理量', tag: '客服', tagType: 'primary' },
  { title: '维修完结', value: '38', sub: '完成维修工单', tag: '维修', tagType: 'success' },
  { title: '账单支付', value: '￥82,300', sub: '本周到账金额', tag: '账单', tagType: 'warning' }
];

const events = [
  { type: '投诉', count: 21, owner: '客服一组', eta: '今日 18:00', status: '处理中', statusTag: 'warning' },
  { type: '维修', count: 12, owner: '维修二组', eta: '明日 12:00', status: '派单中', statusTag: 'info' },
  { type: '账单催缴', count: 9, owner: '运营', eta: '本周', status: '待确认', statusTag: 'default' },
  { type: '库存补货', count: 5, owner: '仓储', eta: '已创建', status: '已创建', statusTag: 'success' }
];
</script>

<style scoped>
.grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 16px;
  margin-bottom: 16px;
}
.stat {
  background: white;
}
.stat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 14px;
  color: #5b677a;
}
.stat-title {
  font-weight: 600;
  color: #1f2937;
}
.stat-value {
  font-size: 28px;
  font-weight: 700;
  margin: 10px 0 4px;
}
.stat-sub {
  color: #6b7280;
  font-size: 13px;
}
.panel {
  margin-top: 12px;
}
.panel-title {
  font-weight: 600;
  margin-bottom: 12px;
}
</style>
