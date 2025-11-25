import http from '@/api/http';

export const billingApi = {
  createPayment(payload: Record<string, unknown>) {
    return http.post('/billing/payments', payload).then(res => res.data);
  },
  listPayments(accountId: number) {
    return http.get(`/billing/accounts/${accountId}/payments`).then(res => res.data);
  }
};
