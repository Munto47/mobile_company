import { defineStore } from 'pinia';
import router from '@/router';
import { authApi } from '@/api/modules/auth';
import { roleHomePath, type UserRole } from '@/constants/roles';

interface UserState {
  token: string | null;
  profile: {
    id: number | null;
    username: string;
    role: UserRole;
  } | null;
}

export const useUserStore = defineStore('user', {
  state: (): UserState => ({
    token: localStorage.getItem('mc_token'),
    profile: null
  }),
  actions: {
    async login(username: string, password: string) {
      const { data } = await authApi.login({ username, password });
      this.setToken(data.token);
      await this.fetchProfile();
      const target = roleHomePath[this.profile?.role || 'USER'];
      await router.push(target);
    },
    async fetchProfile() {
      const profileRes = await authApi.profile();
      this.profile = profileRes.data;
    },
    async logout() {
      this.setToken(null);
      this.profile = null;
      await router.push('/login');
    },
    setToken(token: string | null) {
      this.token = token;
      if (token) {
        localStorage.setItem('mc_token', token);
      } else {
        localStorage.removeItem('mc_token');
      }
    }
  }
});
