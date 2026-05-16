<template>
  <div class="home-container">
    <el-header>
      <div class="header-content">
        <h1>Quản Lý Trại Gà</h1>
        <div class="user-info">
          <span v-if="user" class="username">{{ user.hoTen || user.username }}</span>
          <el-button type="danger" size="small" @click="handleLogout">
            Đăng xuất
          </el-button>
        </div>
      </div>
    </el-header>

    <div class="content">
      <el-card>
        <div slot="header" class="clearfix">
          <span>Thông tin người dùng</span>
        </div>
        <el-row :gutter="20">
          <el-col :span="12">
            <p><strong>Tên tài khoản:</strong> {{ user.username }}</p>
            <p><strong>Họ tên:</strong> {{ user.hoTen }}</p>
            <p><strong>Số điện thoại:</strong> {{ user.soDienThoai }}</p>
          </el-col>
          <el-col :span="12">
            <p><strong>Vai trò:</strong> {{ getRole() }}</p>
            <p><strong>Số trại:</strong> {{ user.farms ? user.farms.length : 0 }}</p>
          </el-col>
        </el-row>
      </el-card>
    </div>

    <div class="content">
      <el-card :body-style="{ padding: '20px' }" v-loading="loadingTraiGa">
        <div slot="header" class="clearfix">
          <span>Danh sách trại đang quản lý</span>
        </div>

        <el-row :gutter="20" class="trai-ga-list">
          <el-col v-for="traiGa in traiGas" :key="traiGa.id" :span="8">
            <el-card class="trai-ga-card" shadow="hover">
              <div class="card-title" @click="goDetail(traiGa.id)">{{ traiGa.tenTrai }}</div>
              <div class="card-content">
                <p><strong>Địa chỉ:</strong> {{ traiGa.diaChi || 'Chưa có địa chỉ' }}</p>
                <p><strong>Số lượng đàn:</strong> {{ traiGa.soLuongDan || 0 }}</p>
                <p><strong>Số lượng trứng:</strong> {{ traiGa.soLuongTrung || 0 }}</p>
                <p><strong>Ngày tạo:</strong> {{ formatDate(traiGa.ngayTao) }}</p>
              </div>
            </el-card>
          </el-col>

          <el-col v-if="!loadingTraiGa && traiGas.length === 0" :span="24">
            <div class="empty-state">Chưa có trại gà để hiển thị.</div>
          </el-col>
        </el-row>

        <div class="pagination-wrapper" v-if="totalPages > 1" >
          <el-pagination
            :current-page="page"
            :page-size="size"
            :total="totalElements"
            layout="prev, pager, next"
            @current-change="handlePageChange"
          />
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex';
import traiGaApi from '../api/traiGaApi';

export default {
  name: 'HomePage',
  data() {
    return {
      traiGas: [],
      page: 1,
      size: 9,
      totalPages: 0,
      totalElements: 0,
      loadingTraiGa: false
    };
  },
  computed: {
    ...mapGetters('auth', ['user'])
  },
  created() {
    this.fetchTraiGa();
  },
  methods: {
    ...mapActions('auth', ['logout']),
    getRole() {
      if (!this.user || !this.user.roles) {
        return '';
      }
      const result = [...new Set(this.user.roles.map(item => item.tenVaiTro))].join(', ');
      return result;
    },
    formatDate(value) {
      if (!value) {
        return 'N/A';
      }
      const date = new Date(value);
      return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
      });
    },
    async fetchTraiGa() {
      this.loadingTraiGa = true;
      try {
        const response = await traiGaApi.list(this.page - 1, this.size);
        const pageData = response.data?.data;
        this.traiGas = pageData?.content || [];
        this.totalPages = pageData?.totalPages || 0;
        this.totalElements = pageData?.totalElements || 0;
      } catch (error) {
        console.error('Lỗi khi tải danh sách trại gà:', error);
        this.$message.error('Không thể tải danh sách trại gà. Vui lòng thử lại.');
      } finally {
        this.loadingTraiGa = false;
      }
    },
    handlePageChange(page) {
      this.page = page;
      this.fetchTraiGa();
    },
    goDetail(farmId) {
      this.$router.push({
        name: 'DetailTraiGa',
        params: { farmId: farmId }
      });
    },
    async handleLogout() {
      this.$confirm('Bạn có chắc chắn muốn đăng xuất?', 'Xác nhận', {
        confirmButtonText: 'Có',
        cancelButtonText: 'Không',
        type: 'warning'
      }).then(async () => {
        await this.logout();
        this.$router.push('/login');
        this.$message.success('Đăng xuất thành công');
      }).catch(() => {});
    }
  }
};
</script>

<style scoped>
.home-container {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.el-header {
  background-color: #667eea;
  color: white;
  padding: 0 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.header-content {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.header-content h1 {
  margin: 0;
  font-size: 22px;
  font-weight: bold;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 20px;
}

.username {
  color: white;
  font-weight: 500;
}

.content {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.el-card {
  margin-top: 20px;
}

p {
  margin: 8px 0;
  color: #606266;
}

strong {
  color: #303133;
}

.trai-ga-list {
  margin-top: 10px;
}

.trai-ga-card {
  border-radius: 8px;
  min-height: 240px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  background-image: url('~@/assets/ga-trung.jpg');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  position: relative;
  overflow: hidden;
}

/* Dark overlay for text contrast */
/* .trai-ga-card::before {
  content: "";
  position: absolute;
  inset: 0;
  background: linear-gradient(to bottom, rgba(0, 0, 0, 0.3), rgba(0, 0, 0, 0.5));
  z-index: 0;
} */

/* body của el-card */
/* .trai-ga-card .el-card__body {
  position: relative;
  z-index: 1;
  min-height: 240px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  padding: 16px !important;
} */

.card-title {
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 12px;
  /* text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.7); */
}

.card-content p {
  margin: 6px 0;
  /* text-shadow: 1px 1px 3px rgba(0, 0, 0, 0.7); */
  font-size: 14px;
}

.empty-state {
  text-align: center;
  padding: 40px 0;
  color: #909399;
  font-size: 16px;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

::v-deep .el-card__header {
  font-size: 20px;
}
</style>
