<template>
  <div class="shell">
    <header class="topbar">
      <div class="brand">
        <div class="brand-dot" />
        <div>
          <div class="brand-title">移动公司运营中心</div>
          <div class="brand-sub">统一门户 · 客服/维修/管理员</div>
        </div>
      </div>
      <div class="user">
        <el-tag size="small" type="info">{{ roleLabel }}</el-tag>
        <span class="username">{{ profile?.username }}</span>
        <el-button size="small" link type="primary" @click="handleLogout">退出</el-button>
      </div>
    </header>
    <nav class="nav">
      <el-menu
        mode="horizontal"
        :default-active="activePath"
        background-color="#0f172a"
        text-color="#e5e7eb"
        active-text-color="#00d0ff"
        router
      >
        <el-menu-item v-for="item in filteredNavs" :key="item.path" :index="item.path">
          {{ item.label }}
        </el-menu-item>
      </el-menu>
    </nav>
    <main class="content">
      <router-view />
    </main>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useUserStore } from '@/stores/user';
import { RoleLabel, type UserRole } from '@/constants/roles';
import { appNavs } from '@/router/nav';

const route = useRoute();
const router = useRouter();
const store = useUserStore();

const profile = computed(() => store.profile);
const roleLabel = computed(() => RoleLabel[(store.profile?.role as UserRole) || 'USER']);

const filteredNavs = computed(() => {
  const role = store.profile?.role;
  return appNavs.filter(item => !item.roles || item.roles.includes(role as UserRole));
});

const activePath = computed(() => {
  const match = filteredNavs.value.find(item => route.path.startsWith(item.path));
  return match?.path || route.path;
});

const handleLogout = async () => {
  await store.logout();
  router.push('/login');
};
</script>

<style scoped>
.shell {
  min-height: 100vh;
  background: #0a1120;
  color: #0f172a;
}
.topbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 14px 24px;
  background: linear-gradient(90deg, #0f172a, #0b5cff);
  color: #e2e8f0;
}
.brand {
  display: flex;
  align-items: center;
  gap: 12px;
}
.brand-dot {
  width: 10px;
  height: 32px;
  background: #00d0ff;
  border-radius: 999px;
}
.brand-title {
  font-weight: 700;
  font-size: 16px;
  letter-spacing: 0.2px;
}
.brand-sub {
  font-size: 12px;
  color: #b6c2cf;
}
.user {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 13px;
}
.username {
  color: #e2e8f0;
}
.nav {
  background: #0f172a;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
}
.content {
  background: linear-gradient(180deg, rgba(255,255,255,0.08), rgba(255,255,255,0.02));
  padding: 24px;
  min-height: calc(100vh - 116px);
}
</style>
