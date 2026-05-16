import authApi from '../../api/authApi';

const state = {
  token: localStorage.getItem('token') || null,
  user: JSON.parse(localStorage.getItem('user')) || null,
  isLoggedIn: !!localStorage.getItem('token'),
  loading: false,
  error: null
};

const getters = {
  isLoggedIn: (state) => state.isLoggedIn,
  user: (state) => state.user,
  token: (state) => state.token,
  isLoading: (state) => state.loading,
  error: (state) => state.error
};

const mutations = {
  SET_TOKEN(state, token) {
    state.token = token;
    state.isLoggedIn = !!token;
    if (token) {
      localStorage.setItem('token', token);
    } else {
      localStorage.removeItem('token');
    }
  },

  SET_USER(state, user) {
    state.user = user;
    if (user) {
      localStorage.setItem('user', JSON.stringify(user));
    } else {
      localStorage.removeItem('user');
    }
  },

  SET_LOADING(state, loading) {
    state.loading = loading;
  },

  SET_ERROR(state, error) {
    state.error = error;
  },

  CLEAR_AUTH(state) {
    state.token = null;
    state.user = null;
    state.isLoggedIn = false;
    state.error = null;
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  }
};

const actions = {
  /**
   * Thực hiện đăng nhập
   */
  async login({ commit }, { username, password }) {
    commit('SET_LOADING', true);
    commit('SET_ERROR', null);

    try {
      const response = await authApi.login(username, password);
      const { data } = response.data;

      // Lưu token và user info
      commit('SET_TOKEN', data.token);
      commit('SET_USER', {
        id: data.id,
        username: data.username,
        hoTen: data.hoTen,
        soDienThoai: data.soDienThoai,
        roles: data.roles,
        farms: data.farms
      });

      commit('SET_LOADING', false);
      return data;
    } catch (error) {
      const errorMessage = error.response?.data?.message || 'Đăng nhập thất bại';
      commit('SET_ERROR', errorMessage);
      commit('SET_LOADING', false);
      throw error;
    }
  },

  /**
   * Thực hiện đăng xuất
   */
  async logout({ commit }) {
    try {
      await authApi.logout();
    } catch (error) {
      console.error('Lỗi khi đăng xuất:', error);
    } finally {
      commit('CLEAR_AUTH');
    }
  },

  /**
   * Xóa lỗi
   */
  clearError({ commit }) {
    commit('SET_ERROR', null);
  }
};

export default {
  namespaced: true,
  state,
  getters,
  mutations,
  actions
};
