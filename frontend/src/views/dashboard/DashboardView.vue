<template>
<div class="hero">
  <div class="hero-text">
    <div class="eyebrow">移动公司 · 智慧服务</div>
    <h1>开户、缴费、维修、投诉，一站解决</h1>
    <p>按角色定制的工作台与用户中心，轻盈的交互，便捷的体验。</p>
    <div class="hero-actions">
      <router-link to="/billing" class="btn primary">立即缴费</router-link>
      <router-link to="/service-requests" class="btn ghost">提交维修</router-link>
    </div>
  </div>
  <div class="hero-graphic">
    <div class="circle" />
    <div class="chip">5G 套餐</div>
    <div class="card">账单 · 投诉 · 工单</div>
  </div>
</div>
<div class="cards">
  <el-card v-for="card in quickLinks" :key="card.title" class="quick-card" shadow="hover">
    <div class="card-title">
      <span>{{ card.title }}</span>
      <el-tag size="small" type="info">{{ card.tag }}</el-tag>
    </div>
    <p>{{ card.description }}</p>
    <router-link :to="card.route">立即前往</router-link>
  </el-card>
</div>
</template>

<script setup lang="ts">
const quickLinks = [
  { title: '开户中心', description: '实名认证后在线开通新账号', route: '/customers', tag: '用户' },
  { title: '账单与缴费', description: '查看账单、完成线上缴费', route: '/billing', tag: '用户' },
  { title: '设备维修', description: '提交维修申请，查看处理进度', route: '/service-requests', tag: '用户' },
  { title: '投诉建议', description: '快速反馈服务问题，及时跟踪处理结果', route: '/complaints', tag: '用户' }
];
</script>

<style scoped>
.hero {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 24px;
  padding: 24px;
  background: linear-gradient(135deg, rgba(31,94,255,0.12), rgba(0,208,255,0.08));
  border-radius: 16px;
  color: #e5e7eb;
  position: relative;
  overflow: hidden;
}
.hero-text h1 {
  margin: 8px 0;
  color: #fff;
}
.hero-text p {
  color: #cbd5e1;
}
.hero-actions {
  display: flex;
  gap: 12px;
  margin-top: 12px;
}
.btn {
  padding: 10px 14px;
  border-radius: 10px;
  text-decoration: none;
  font-weight: 600;
}
.btn.primary {
  background: #1f5eff;
  color: #fff;
}
.btn.ghost {
  border: 1px solid rgba(255, 255, 255, 0.3);
  color: #fff;
}
.hero-graphic {
  position: relative;
  min-height: 180px;
}
.circle {
  width: 180px;
  height: 180px;
  background: radial-gradient(circle at 30% 30%, #00d0ff, #1f5eff);
  border-radius: 50%;
  position: absolute;
  right: 10px;
  top: 10px;
  filter: blur(2px);
  opacity: 0.9;
}
.chip, .card {
  position: absolute;
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(6px);
  border-radius: 12px;
  padding: 10px 12px;
  color: #fff;
  box-shadow: 0 10px 30px rgba(0,0,0,0.15);
}
.chip { top: 24px; left: 24px; }
.card { bottom: 24px; right: 24px; }
.cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 16px;
  margin-top: 24px;
}
.quick-card {
  min-height: 160px;
}
.quick-card a {
  color: #1f5eff;
  font-weight: 500;
}
.card-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.eyebrow {
  color: #9ca3af;
  font-size: 13px;
  letter-spacing: 0.3px;
}
</style>
