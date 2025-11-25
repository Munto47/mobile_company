import http from '@/api/http';

export const customerApi = {
  createAccount(payload: Record<string, unknown>) {
    return http.post('/customers', payload).then(res => res.data);
  },
  getAccount(accountId: number) {
    return http.get(`/customers/${accountId}`).then(res => res.data);
  },
  listAccounts(customerId: number) {
    return http.get(`/customers/${customerId}/accounts`).then(res => res.data);
  }
};
