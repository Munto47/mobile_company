import axios from 'axios';
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/stores/user';

const http = axios.create({
  baseURL: '/api',
  timeout: 10000
});

http.interceptors.request.use(config => {
  const store = useUserStore();
  if (store.token) {
    config.headers = config.headers ?? {};
    config.headers.Authorization = `Bearer ${store.token}`;
  }
  return config;
});

http.interceptors.response.use(
  response => {
    const payload = response.data;
    if (payload && typeof payload === 'object' && 'code' in payload && payload.code !== 'SUCCESS') {
      ElMessage.error(payload.message || '请求失败');
      return Promise.reject(new Error(payload.message || '请求失败'));
    }
    return response;
  },
  error => {
    const message = error.response?.data?.message || error.message || '网络请求失败';
    ElMessage.error(message);
    return Promise.reject(error);
  }
);

export default http;
