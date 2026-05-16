import apiClient from './api';

const loTrungApi = {
  getById: (id) => {
    return apiClient.get(`/api/lo-trung/${id}`);
  },
  create: (payload) => {
    return apiClient.post('/api/lo-trung', payload);
  },
  update: (id, payload) => {
    return apiClient.put(`/api/lo-trung/${id}`, payload);
  },
  delete: (id) => {
    return apiClient.delete(`/api/lo-trung/${id}`);
  },
  reportByDanGa: (danGaId) => {
    return apiClient.get(`/api/lo-trung/report/dan-ga/${danGaId}`);
  },
  list: (page = 0, size = 10, danGaId = null) => {
    const params = { page, size };
    if (danGaId) {
      params.danGaId = danGaId;
    }
    return apiClient.get('/api/lo-trung', { params });
  }
};

export default loTrungApi;