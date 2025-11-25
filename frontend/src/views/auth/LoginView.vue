<template>
  <el-row justify="center">
    <el-col :span="8">
      <el-card>
        <h2>{{ isRegister ? '注册账户' : '登录账户' }}</h2>
        <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
          <el-form-item label="用户名" prop="username">
            <el-input v-model="form.username" autocomplete="off" />
          </el-form-item>
          <el-form-item v-if="isRegister" label="邮箱" prop="email">
            <el-input v-model="form.email" autocomplete="off" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="form.password" show-password />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="handleSubmit" :loading="loading">
              {{ isRegister ? '注册并登录' : '登录' }}
            </el-button>
            <el-button type="text" @click="toggleMode">
              {{ isRegister ? '已有账号，前往登录' : '没有账号？立即注册' }}
            </el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import type { FormInstance, FormRules } from 'element-plus';
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/stores/user';
import { authApi } from '@/api/modules/auth';

const userStore = useUserStore();
const formRef = ref<FormInstance>();
const loading = ref(false);
const isRegister = ref(false);
const form = reactive({ username: '', email: '', password: '' });

const rules: FormRules<typeof form> = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  email: [{ required: () => isRegister.value, message: '请输入邮箱', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
};

const handleSubmit = async () => {
  if (!formRef.value) return;
  try {
    await formRef.value.validate();
  } catch {
    return;
  }

  loading.value = true;
  try {
    if (isRegister.value) {
      await authApi.register({ username: form.username, email: form.email, password: form.password });
      ElMessage.success('注册成功，正在为您登录');
    }
    await userStore.login(form.username, form.password);
  } catch (err: unknown) {
    console.error('Login/Register failed:', err);
  } finally {
    loading.value = false;
  }
};

const toggleMode = () => {
  isRegister.value = !isRegister.value;
};
</script>
