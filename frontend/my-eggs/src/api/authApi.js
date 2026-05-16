import apiClient from './api';

/**
 * Auth API endpoints
 */
export const authApi = {
  /**
   * Đăng nhập
   * @param {string} username - Tên đăng nhập
   * @param {string} password - Mật khẩu
   * @returns {Promise}
   */
  login: (username, password) => {
    return apiClient.post('/api/auth/login', {
      username,
      password
    });
  },

  /**
   * Đăng xuất
   * @returns {Promise}
   */
  logout: () => {
    return apiClient.post('/api/auth/logout');
  }
};

export default authApi;
