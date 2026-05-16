<template>
  <div class="login-container">
    <div class="login-box">
      <h1 class="login-title">Quản Lý Trại Gà</h1>
      
      <el-form
        ref="loginForm"
        :model="form"
        :rules="rules"
        label-width="100px"
        @submit.native.prevent="handleLogin"
      >
        <el-form-item label="Tên đăng nhập" prop="username">
          <el-input
            v-model="form.username"
            placeholder="Nhập tên đăng nhập"
            icon-class="el-icon-document"
            @keyup.enter.native="handleLogin"
          ></el-input>
        </el-form-item>

        <el-form-item label="Mật khẩu" prop="password">
          <el-input
            v-model="form.password"
            placeholder="Nhập mật khẩu"
            type="password"
            @keyup.enter.native="handleLogin"
          ></el-input>
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            :loading="isLoading"
            @click="handleLogin"
            style="width: 100%"
          >
            {{ isLoading ? 'Đang đăng nhập...' : 'Đăng nhập' }}
          </el-button>
        </el-form-item>
      </el-form>

      <el-alert
        v-if="error"
        type="error"
        :title="error"
        :closable="true"
        @close="clearError"
        style="margin-top: 16px"
      ></el-alert>
    </div>
  </div>
</template>

<script>
import { mapActions, mapGetters } from 'vuex';

export default {
  name: 'LoginPage',
  data() {
    const validateUsername = (rule, value, callback) => {
      if (!value) {
        callback(new Error('Vui lòng nhập tên đăng nhập'));
      } else {
        callback();
      }
    };

    const validatePassword = (rule, value, callback) => {
      if (!value) {
        callback(new Error('Vui lòng nhập mật khẩu'));
      } else if (value.length < 6) {
        callback(new Error('Mật khẩu phải có ít nhất 6 ký tự'));
      } else {
        callback();
      }
    };

    return {
      form: {
        username: '',
        password: ''
      },
      rules: {
        username: [{ validator: validateUsername, trigger: 'blur' }],
        password: [{ validator: validatePassword, trigger: 'blur' }]
      }
    };
  },
  computed: {
    ...mapGetters('auth', ['isLoading', 'error'])
  },
  methods: {
    ...mapActions('auth', ['login', 'clearError']),
    handleLogin() {
      this.$refs.loginForm.validate(async (valid) => {
        if (valid) {
          try {
            await this.login({
              username: this.form.username,
              password: this.form.password
            });
            // Đăng nhập thành công - router guard sẽ chuyển hướng
            this.$router.push('/');
          } catch (error) {
            // Lỗi đã được xử lý trong store
            console.error('Lỗi đăng nhập:', error);
          }
        }
      });
    }
  }
};
</script>

<style scoped>
.login-container {
  width: 100%;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

.login-box {
  background: white;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 400px;
}

.login-title {
  text-align: center;
  color: #667eea;
  margin-bottom: 30px;
  font-size: 24px;
  font-weight: bold;
}

.el-form-item {
  margin-bottom: 22px;
}

.el-button {
  border-radius: 4px;
  font-weight: 500;
}

:v-deep .el-input__inner {
  border-radius: 4px;
}

:v-deep .el-alert {
  border-radius: 4px;
}
</style>
