<template>
  <div class="detail-container">
    <el-header>
      <div class="header-content">
        <div class="header-left">
          <el-button icon="el-icon-arrow-left" circle @click="goBack" style="margin-right: 20px"></el-button>
          <h1>Chi Tiết Đàn Gà</h1>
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
      <!-- Dan Ga Details Card -->
      <el-card v-loading="loadingDanGa" class="dan-ga-detail-card">
        <div slot="header" class="clearfix">
          <span>Thông tin đàn gà</span>
        </div>
        <div v-if="danGa">
          <el-row :gutter="20">
            <el-col :span="12">
              <p><strong>Tên đàn:</strong> {{ danGa.tenDan }}</p>
              <p><strong>Ngày bắt đầu:</strong> {{ formatDate(danGa.ngayBatDau) }}</p>
              <p><strong>Số lượng ban đầu:</strong> {{ danGa.soLuongBanDau }}</p>
            </el-col>
            <el-col :span="12">
              <p><strong>Ghi chú:</strong> {{ danGa.ghiChu || 'Không có ghi chú' }}</p>
            </el-col>
          </el-row>
        </div>
        <div v-else style="text-align: center; color: #909399;">
          Không tìm thấy thông tin đàn gà
        </div>
      </el-card>

      <!-- Lo Trung List Card and Chart side-by-side -->
      <div class="two-column-row">
      <el-card v-loading="loadingLoTrung" class="lo-trung-list-card half-card">
        <div slot="header" class="clearfix" style="display:flex; align-items:center; gap:12px; justify-content:space-between">
          <div style="display:flex; align-items:center; gap:12px;">
            <span>Danh sách lô trứng</span>
            <el-button type="primary" size="small" @click="openLoTrungModal(null)">Thêm lô trứng</el-button>
          </div>
          <div style="display:flex; align-items:center; gap:12px;">
            <el-input
              v-model="searchLoTrung"
              placeholder="Tìm kiếm..."
              style="width: 300px"
              @input="handleSearchLoTrung"
              clearable
            />
          </div>
        </div>

        <el-table :data="loTrungs" stripe style="width: 100%" class="clickable-table" @row-click="openLoTrungModal">
          <el-table-column prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="ngayThu" label="Ngày thu" width="120">
            <template slot-scope="scope">
              {{ formatDate(scope.row.ngayThu) }}
            </template>
          </el-table-column>
          <el-table-column prop="soLuong" label="Số lượng" width="120"></el-table-column>
          <el-table-column prop="tuoiTrung" label="Tuổi trứng" width="120"></el-table-column>

        </el-table>

        <el-dialog :visible.sync="showLoTrungModal" width="600px" @close="closeLoTrungModal">
          <div v-loading="loadingLoTrungDetail || savingLoTrung || deletingLoTrung">
            <div v-if="selectedLoTrung">
              <el-form :model="selectedLoTrung" label-width="120px">
                <div v-if="selectedLoTrung && selectedLoTrung.id">
                  <el-form-item label="ID">
                    <div>{{ selectedLoTrung.id }}</div>
                  </el-form-item>
                </div>
                <el-form-item label="Ngày thu">
                  <el-date-picker v-model="selectedLoTrung.ngayThu" type="date" placeholder="Chọn ngày" style="width:100%" />
                </el-form-item>
                <el-form-item label="Số lượng">
                  <el-input-number v-model="selectedLoTrung.soLuong" :min="0" style="width:100%" />
                </el-form-item>
                <el-form-item label="Ghi chú">
                  <el-input type="textarea" v-model="selectedLoTrung.ghiChu" rows="3" />
                </el-form-item>
              </el-form>
            </div>
            <div v-else style="text-align: center; color: #909399; padding: 20px;">Đang tải...</div>
          </div>
          <span slot="footer" class="dialog-footer">
            <el-button @click="closeLoTrungModal">Hủy</el-button>
            <el-button v-if="selectedLoTrung && selectedLoTrung.id" type="danger" @click="deleteLoTrung" :loading="deletingLoTrung">Xóa</el-button>
            <el-button type="primary" @click="saveLoTrung" :loading="savingLoTrung">{{ selectedLoTrung && selectedLoTrung.id ? 'Lưu' : 'Tạo' }}</el-button>
          </span>
        </el-dialog>

        <div class="empty-state" v-if="!loadingLoTrung && loTrungs.length === 0">
          Chưa có lô trứng nào trong đàn gà này.
        </div>

        <div class="pagination-wrapper" v-if="totalPagesLoTrung > 1">
          <el-pagination
            :current-page="pageLoTrung"
            :page-size="sizeLoTrung"
            :total="totalElementsLoTrung"
            layout="prev, pager, next"
            @current-change="handlePageChangeLoTrung"
          />
        </div>
      </el-card>

      <!-- Vẽ biểu đồ ở đây -->
      <el-card class="chart-card half-card bieu-do-list-card" >
          <div slot="header" class="clearfix">
            <span>Biểu đồ số lượng trứng theo tuổi</span>
          </div>
          <!-- Biểu đồ sẽ được thêm vào đây sau --> 
              <div v-loading="loadingReport">
                <div v-if="reportData">
                  <div class="chart-summary">
                    <div class="summary-item">
                      <div class="summary-value">{{ reportData.tongSoLuong }}</div>
                      <div class="summary-label">Tổng hiện tại</div>
                    </div>
                    <div class="summary-item">
                      <div class="summary-value">{{ reportData.soLuongDaBan }}</div>
                      <div class="summary-label">Đã bán</div>
                    </div>
                    <div class="summary-item">
                      <div class="summary-value">{{ reportData.soLuongChuaBan }}</div>
                      <div class="summary-label">Chưa bán</div>
                    </div>
                  </div>

                  <div class="bar-chart">
                    <div class="bar-column" v-for="(item, idx) in chartBuckets" :key="idx">
                      <div class="bar" :style="{ height: (maxBucketValue ? (item.value / maxBucketValue * 100) : 0) + '%' }"></div>
                      <div class="bar-label">{{ item.label }}</div>
                      <div class="bar-value">{{ item.value }}</div>
                    </div>
                  </div>
                </div>
                <div v-else style="padding:20px; color:#909399">Không có dữ liệu báo cáo.</div>
              </div>
            </el-card>
          </div>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex';
import danGaApi from '../api/danGaApi';
import loTrungApi from '../api/loTrungApi';

export default {
  name: 'DetailDanGa',
  data() {
    return {
      danGaId: null,
      danGa: null,
      loTrungs: [],
      loadingDanGa: false,
      loadingLoTrung: false,
      loadingLoTrungDetail: false,
      pageLoTrung: 1,
      sizeLoTrung: 10,
      totalPagesLoTrung: 0,
      totalElementsLoTrung: 0,
      searchLoTrung: ''
      ,showLoTrungModal: false,
      selectedLoTrung: null
      ,savingLoTrung: false,
      deletingLoTrung: false
      ,reportData: null,
      loadingReport: false
    };
  },
  computed: {
    ...mapGetters('auth', ['user']),
    chartBuckets() {
      if (!this.reportData) return [];
      return [
        { label: 'Tổng', value: this.reportData.tongSoLuong || 0 },
        { label: 'Đã bán', value: this.reportData.soLuongDaBan || 0 },
        { label: 'Chưa bán', value: this.reportData.soLuongChuaBan || 0 },
        { label: 'Tuần 1', value: this.reportData.tuan1 || 0 },
        { label: 'Tuần 2', value: this.reportData.tuan2 || 0 },
        { label: 'Tuần 3', value: this.reportData.tuan3 || 0 },
        { label: '>3 tuần', value: this.reportData.hon3Tuan || 0 }
      ];
    },
    maxBucketValue() {
      const vals = this.chartBuckets.map(b => b.value);
      return vals.length ? Math.max(...vals) : 0;
    }
  },
  created() {
    this.danGaId = this.$route.params.danGaId;
    if (this.danGaId) {
      this.fetchDanGaDetail();
      this.fetchLoTrungList();
      this.fetchReport();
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
    async fetchDanGaDetail() {
      this.loadingDanGa = true;
      try {
        const response = await danGaApi.getById(this.danGaId);
        this.danGa = response.data?.data;
      } catch (error) {
        console.error('Lỗi khi tải chi tiết đàn gà:', error);
        this.$message.error('Không thể tải chi tiết đàn gà. Vui lòng thử lại.');
      } finally {
        this.loadingDanGa = false;
      }
    },
    async fetchLoTrungList() {
      this.loadingLoTrung = true;
      try {
        const response = await loTrungApi.list(this.pageLoTrung - 1, this.sizeLoTrung, this.danGaId);
        const pageData = response.data?.data;
        this.loTrungs = pageData?.content || [];
        this.totalPagesLoTrung = pageData?.totalPages || 0;
        this.totalElementsLoTrung = pageData?.totalElements || 0;
      } catch (error) {
        console.error('Lỗi khi tải danh sách lô trứng:', error);
        this.$message.error('Không thể tải danh sách lô trứng. Vui lòng thử lại.');
      } finally {
        this.loadingLoTrung = false;
      }
    },

    async fetchReport() {
      if (!this.danGaId) return;
      this.loadingReport = true;
      try {
        const response = await loTrungApi.reportByDanGa(this.danGaId);
        this.reportData = response.data?.data || null;
      } catch (error) {
        console.error('Lỗi khi tải báo cáo tuổi trứng:', error);
        this.$message.error('Không thể tải báo cáo tuổi trứng.');
      } finally {
        this.loadingReport = false;
      }
    },
    async openLoTrungModal(row) {
      if (row && row.id) {
        this.selectedLoTrung = null;
        this.showLoTrungModal = true;
        await this.fetchLoTrungDetail(row.id);
      } else {
        // create new
        this.selectedLoTrung = {
          ngayThu: null,
          soLuong: null,
          ghiChu: '',
          danGaId: this.danGaId
        };
        this.showLoTrungModal = true;
      }
    },
    async fetchLoTrungDetail(id) {
      this.loadingLoTrungDetail = true;
      try {
        const response = await loTrungApi.getById(id);
        const data = response.data?.data;
        if (data) {
          // Convert ngayThu to Date object for date-picker
          if (data.ngayThu) {
            data.ngayThu = new Date(data.ngayThu);
          }
          this.selectedLoTrung = data;
        }
      } catch (error) {
        console.error('Lỗi khi tải chi tiết lô trứng:', error);
        this.$message.error('Không thể tải chi tiết lô trứng. Vui lòng thử lại.');
      } finally {
        this.loadingLoTrungDetail = false;
      }
    },
    closeLoTrungModal() {
      this.showLoTrungModal = false;
      this.selectedLoTrung = null;
      this.loadingLoTrungDetail = false;
    },

    async saveLoTrung() {
      if (!this.selectedLoTrung) return;
      // basic validation
      if (!this.selectedLoTrung.ngayThu) {
        this.$message.error('Vui lòng chọn ngày thu');
        return;
      }
      if (this.selectedLoTrung.soLuong == null) {
        this.$message.error('Vui lòng nhập số lượng');
        return;
      }

      this.savingLoTrung = true;
      try {
        const formatDateForBackend = (value) => {
          if (!value) return null;
          const d = (value instanceof Date) ? value : new Date(value);
          const pad = (n) => (n < 10 ? '0' + n : '' + n);
          return `${d.getFullYear()}/${pad(d.getMonth() + 1)}/${pad(d.getDate())}`;
        };

        const payload = {
          ...this.selectedLoTrung,
          ngayThu: formatDateForBackend(this.selectedLoTrung.ngayThu),
          danGaId: this.danGaId
        };
        if (this.selectedLoTrung.id) {
          await loTrungApi.update(this.selectedLoTrung.id, payload);
          this.$message.success('Cập nhật lô trứng thành công');
        } else {
          await loTrungApi.create(payload);
          this.$message.success('Tạo lô trứng thành công');
        }
        this.closeLoTrungModal();
        await this.fetchLoTrungList();
        this.fetchReport();
      } catch (error) {
        console.error('Lỗi khi lưu lô trứng:', error);
        this.$message.error('Không thể lưu lô trứng. Vui lòng thử lại.');
      } finally {
        this.savingLoTrung = false;
      }
    },

    async deleteLoTrung() {
      if (!this.selectedLoTrung || !this.selectedLoTrung.id) return;
      this.$confirm('Bạn có chắc muốn xóa lô trứng này?', 'Xác nhận', {
        confirmButtonText: 'Xóa',
        cancelButtonText: 'Hủy',
        type: 'warning'
      }).then(async () => {
        this.deletingLoTrung = true;
        try {
          await loTrungApi.delete(this.selectedLoTrung.id);
          this.$message.success('Xóa lô trứng thành công');
          this.closeLoTrungModal();
          await this.fetchLoTrungList();
          this.fetchReport();
        } catch (error) {
          console.error('Lỗi khi xóa lô trứng:', error);
          this.$message.error('Không thể xóa lô trứng. Vui lòng thử lại.');
        } finally {
          this.deletingLoTrung = false;
        }
      }).catch(() => {});
    },
    handlePageChangeLoTrung(page) {
      this.pageLoTrung = page;
      this.fetchLoTrungList();
    },
    handleSearchLoTrung() {
      this.pageLoTrung = 1; // Reset về trang đầu khi search
      this.fetchLoTrungList();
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

.dan-ga-detail-card {
  margin-top: 20px;
}

.lo-trung-list-card {
  margin-top: 20px;
}

.bieu-do-list-card {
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

.chart-summary {
  display:flex;
  gap:20px;
  margin-bottom:16px;
}
.summary-item {
  display:flex;
  flex-direction:column;
  align-items:center;
  padding:8px 12px;
  background:#fff;
  border-radius:6px;
  box-shadow:0 1px 3px rgba(0,0,0,0.06);
}
.summary-value { font-size:18px; font-weight:600; }
.summary-label { font-size:12px; color:#909399; }

.bar-chart { display:flex; gap:16px; align-items:flex-end; padding:12px 8px; height:220px; }
.bar-column { display:flex; flex-direction:column; align-items:center; width:60px; }
.bar-column { display:flex; flex-direction:column; align-items:center; width:60px; height:100%; justify-content:flex-end; }
.bar { width:100%; background:#67c23a; border-radius:4px 4px 0 0; transition:height .25s ease; min-height:2px; }
.bar-label { margin-top:8px; font-size:12px; color:#606266; text-align:center; }
.bar-value { font-size:12px; color:#303133; margin-top:4px; }

.two-column-row { display:flex; gap:20px; align-items:flex-start; }
.half-card { flex: 1 1 50%; box-sizing: border-box; }

@media (max-width: 900px) {
  .two-column-row { flex-direction: column; }
}
</style>
