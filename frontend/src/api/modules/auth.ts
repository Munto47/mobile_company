import http from '@/api/http';

export const authApi = {
  login(payload: { username: string; password: string }) {
    return http.post('/auth/login', payload).then(res => res.data);
  },
  register(payload: { username: string; email: string; password: string }) {
    return http.post('/auth/register', payload).then(res => res.data);
  },
  profile() {
    return http.get('/auth/me').then(res => res.data);
  },
  listUsers() {
    return http.get('/auth/users').then(res => res.data);
  },
  updateUserRole(userId: number, role: string) {
    return http.patch(`/auth/users/${userId}/role`, { role }).then(res => res.data);
  }
};
