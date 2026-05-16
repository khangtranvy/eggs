import apiClient from './api';

const traiGaApi = {
  getById: (id) => {
    return apiClient.get(`/api/trai-ga/${id}`);
  },
  list: (page = 0, size = 9, search = '') => {
    return apiClient.get('/api/trai-ga', {
      params: {
        page,
        size,
        search
      }
    });
  }
};

export default traiGaApi;
