<template>
  <div class="detail-container">
    <el-header>
      <div class="header-content">
        <div class="header-left">
          <el-button icon="el-icon-arrow-left" circle @click="goBack" style="margin-right: 20px"></el-button>
          <h1>Chi Tiết Trại Gà</h1>
        </div>
        <div class="user-info">
          <span v-if="user" class="username">{{ user.hoTen || user.username }}</span>
          <el-button type="danger" size="small" @click="handleLogout">
            Đăng xuất
          </el-button>
        </div>
      </div>
    </el-header>

    <div class="content">
      <!-- Farm Details Card -->
      <el-card v-loading="loadingTraiGa" class="farm-detail-card">
        <div slot="header" class="clearfix">
          <span>Thông tin trại gà</span>
        </div>
        <div v-if="traiGa">
          <el-row :gutter="20">
            <el-col :span="12">
              <p><strong>Tên trại:</strong> {{ traiGa.tenTrai }}</p>
              <p><strong>Địa chỉ:</strong> {{ traiGa.diaChi }}</p>
              <p><strong>Ngày tạo:</strong> {{ formatDate(traiGa.ngayTao) }}</p>
            </el-col>
            <el-col :span="12">
              <p><strong>Số lượng đàn:</strong> {{ traiGa.soLuongDan }}</p>
              <p><strong>Số lượng trứng:</strong> {{ traiGa.soLuongTrung }}</p>
            </el-col>
          </el-row>
        </div>
        <div v-else style="text-align: center; color: #909399;">
          Không tìm thấy thông tin trại gà
        </div>
      </el-card>

      <!-- Chicken Flocks List Card -->
      <el-card v-loading="loadingDanGa" class="dan-ga-list-card">
        <div slot="header" class="clearfix">
          <span>Danh sách đàn gà</span>
          <el-input
            v-model="searchDanGa"
            placeholder="Tìm kiếm theo tên đàn gà..."
            style="width: 300px"
            @input="handleSearchDanGa"
            clearable
          />
        </div>

        <el-table :data="danGas" stripe style="width: 100%" @row-click="handleRowClick" class="clickable-table">
          <el-table-column prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="tenDan" label="Tên đàn" min-width="150"></el-table-column>
          <el-table-column prop="ngayBatDau" label="Ngày bắt đầu" width="150">
            <template slot-scope="scope">
              {{ formatDate(scope.row.ngayBatDau) }}
            </template>
          </el-table-column>
          <el-table-column prop="soLuongBanDau" label="Số lượng ban đầu" width="150"></el-table-column>
          <el-table-column prop="ghiChu" label="Ghi chú" min-width="150"></el-table-column>
        </el-table>

        <div class="empty-state" v-if="!loadingDanGa && danGas.length === 0">
          Chưa có đàn gà nào trong trại này.
        </div>

        <div class="pagination-wrapper" v-if="totalPagesDanGa > 1">
          <el-pagination
            :current-page="pageDanGa"
            :page-size="sizeDanGa"
            :total="totalElementsDanGa"
            layout="prev, pager, next"
            @current-change="handlePageChangeDanGa"
          />
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex';
import traiGaApi from '../api/traiGaApi';
import danGaApi from '../api/danGaApi';

export default {
  name: 'DetailTraiGa',
  data() {
    return {
      farmId: null,
      traiGa: null,
      danGas: [],
      loadingTraiGa: false,
      loadingDanGa: false,
      pageDanGa: 1,
      sizeDanGa: 10,
      totalPagesDanGa: 0,
      totalElementsDanGa: 0,
      searchDanGa: ''
    };
  },
  computed: {
    ...mapGetters('auth', ['user'])
  },
  created() {
    this.farmId = this.$route.params.farmId;
    if (this.farmId) {
      this.fetchTraiGaDetail();
      this.fetchDanGaList();
    }
  },
  methods: {
    ...mapActions('auth', ['logout']),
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
    async fetchTraiGaDetail() {
      this.loadingTraiGa = true;
      try {
        const response = await traiGaApi.getById(this.farmId);
        this.traiGa = response.data?.data;
      } catch (error) {
        console.error('Lỗi khi tải chi tiết trại gà:', error);
        this.$message.error('Không thể tải chi tiết trại gà. Vui lòng thử lại.');
      } finally {
        this.loadingTraiGa = false;
      }
    },
    async fetchDanGaList() {
      this.loadingDanGa = true;
      try {
        const response = await danGaApi.list(this.pageDanGa - 1, this.sizeDanGa, this.farmId, this.searchDanGa);
        const pageData = response.data?.data;
        this.danGas = pageData?.content || [];
        this.totalPagesDanGa = pageData?.totalPages || 0;
        this.totalElementsDanGa = pageData?.totalElements || 0;
      } catch (error) {
        console.error('Lỗi khi tải danh sách đàn gà:', error);
        this.$message.error('Không thể tải danh sách đàn gà. Vui lòng thử lại.');
      } finally {
        this.loadingDanGa = false;
      }
    },
    handlePageChangeDanGa(page) {
      this.pageDanGa = page;
      this.fetchDanGaList();
    },
    handleSearchDanGa() {
      this.pageDanGa = 1; // Reset về trang đầu khi search
      this.fetchDanGaList();
    },
    handleRowClick(row) {
      this.$router.push({
        name: 'DetailDanGa',
        params: { danGaId: row.id }
      });
    },
    goBack() {
      this.$router.back();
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
.detail-container {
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

.header-left {
  display: flex;
  align-items: center;
}

.header-left h1 {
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

.farm-detail-card {
  margin-top: 20px;
}

.dan-ga-list-card {
  margin-top: 20px;
}

p {
  margin: 8px 0;
  color: #606266;
}

strong {
  color: #303133;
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

::v-deep .el-button--primary {
  border-radius: 4px;
}

.clickable-table {
  cursor: pointer;
}

.clickable-table tr:hover {
  background-color: #f5f7fa !important;
}
</style>
