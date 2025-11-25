import http from '@/api/http';

export const serviceRequestApi = {
  submit(payload: Record<string, unknown>) {
    return http.post('/service-requests', payload).then(res => res.data);
  },
  detail(ticketId: number) {
    return http.get(`/service-requests/${ticketId}`).then(res => res.data);
  },
  list(params?: { accountId?: number }) {
    return http.get('/service-requests', { params }).then(res => res.data);
  },
  update(ticketId: number, payload: Record<string, unknown>) {
    return http.patch(`/service-requests/${ticketId}`, payload).then(res => res.data);
  }
};
