<template>
  <el-config-provider namespace="el">
    <div class="bg">
      <div class="bg-shape"></div>
      <div class="bg-shape2"></div>
      <router-view />
    </div>
  </el-config-provider>
</template>

<style scoped>
.bg {
  min-height: 100vh;
  position: relative;
  background: linear-gradient(135deg, #0b1224 0%, #0e1a33 35%, #111827 100%);
}
.bg-shape,
.bg-shape2 {
  position: absolute;
  filter: blur(80px);
  opacity: 0.35;
  border-radius: 50%;
}
.bg-shape {
  width: 320px;
  height: 320px;
  background: #1f5eff;
  top: -60px;
  right: 10%;
}
.bg-shape2 {
  width: 260px;
  height: 260px;
  background: #00d0ff;
  bottom: -80px;
  left: 8%;
}
</style>
