import http from '@/api/http';

export const complaintApi = {
  submit(payload: Record<string, unknown>) {
    return http.post('/complaints', payload).then(res => res.data);
  },
  detail(id: number) {
    return http.get(`/complaints/${id}`).then(res => res.data);
  },
  list(params?: { customerId?: number }) {
    return http.get('/complaints', { params }).then(res => res.data);
  },
  update(id: number, payload: { status: string; resolution?: string }) {
    return http.patch(`/complaints/${id}`, payload).then(res => res.data);
  }
};
