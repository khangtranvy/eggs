import apiClient from './api';

const danGaApi = {
  getById: (id) => {
    return apiClient.get(`/api/dan-ga/${id}`);
  },
  list: (page = 0, size = 10, traiGaId = null, search = '') => {
    const params = { page, size };
    if (traiGaId) {
      params.traiGaId = traiGaId;
    }
    if (search) {
      params.search = search;
    }
    return apiClient.get('/api/dan-ga', { params });
  }
};

export default danGaApi;
