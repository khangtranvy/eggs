import axios from 'axios';
import store from '../store';

// Tạo instance axios với base URL
const apiClient = axios.create({
  baseURL: process.env.VUE_APP_API_URL || 'http://localhost:8080',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
});

// Request Interceptor - Thêm token vào header
apiClient.interceptors.request.use(
  (config) => {
    const token = store.state.auth.token;
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Response Interceptor - Xử lý lỗi và token hết hạn
apiClient.interceptors.response.use(
  (response) => {
    return response;
  },
  (error) => {
    if (error.response && error.response.status === 401) {
      // Token hết hạn hoặc không hợp lệ
      store.dispatch('auth/logout');
      // Redirect to login page (Vue Router sẽ handle)
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

export default apiClient;
