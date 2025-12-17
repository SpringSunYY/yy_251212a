<template>
  <div class="app-container notification-page">
    <!-- 筛选区，保留基础查询功能 -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="是否已读" prop="readFlag">
        <el-select v-model="queryParams.readFlag" placeholder="请选择是否已读" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker
          clearable
          v-model="queryParams.createTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择创建时间"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleRefresh">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <div class="notification-actions">
      <el-button size="mini" icon="el-icon-refresh" @click="handleRefresh">刷新</el-button>
    </div>

    <!-- 卡片列表 -->
    <div class="notification-list" v-loading="loading">
      <el-row :gutter="16">
        <el-col
          v-for="item in notificationList"
          :key="item.id"
          :xs="24"
          :sm="12"
          :md="8"
          :lg="6"
        >
          <el-card
            class="notification-card"
            :class="{'is-read': item.readFlag === 'Y' || item.readFlag === '1'}"
            shadow="hover"
          >
            <div class="notification-card-header">
              <span class="notification-title">通知 #{{ item.id }}</span>
              <el-tag
                size="mini"
                :type="(item.readFlag === 'Y' || item.readFlag === '1') ? 'info' : 'success'"
              >
                {{ (item.readFlag === 'Y' || item.readFlag === '1') ? '已读' : '未读' }}
              </el-tag>
            </div>
            <div class="notification-content" v-html="item.content"></div>
            <div class="notification-footer">
              <span class="time">{{ parseTime(item.createTime, '{y}-{m}-{d} {h}:{i}') }}</span>
              <el-button
                v-if="!(item.readFlag === 'Y' || item.readFlag === '1')"
                type="primary"
                size="mini"
                @click="handleMarkRead(item)"
              >
                确认已读
              </el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <div v-if="!loading && notificationList.length === 0" class="notification-empty">
        <el-empty description="暂无通知"></el-empty>
      </div>

      <!-- 底部加载更多 -->
      <div class="notification-load-more" v-if="total > notificationList.length">
        <el-button
          :loading="loadingMore"
          type="text"
          @click="handleLoadMore"
        >
          加载更多
        </el-button>
      </div>
      <div class="notification-load-more finished" v-else-if="notificationList.length > 0">
        已加载全部
      </div>
    </div>
  </div>
</template>

<script>
import { listNotification, updateNotification } from "@/api/manage/notification";

export default {
  name: "Notification",
  dicts: ['sys_yes_no'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 加载更多状态
      loadingMore: false,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 通知表格数据
      notificationList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        readFlag: null,
        createTime: null
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询通知列表 */
    getList(append = false) {
      if (!append) {
        this.loading = true;
      } else {
        this.loadingMore = true;
      }

      listNotification(this.queryParams).then(response => {
        const rows = response.rows || [];
        if (append) {
          this.notificationList = this.notificationList.concat(rows);
        } else {
          this.notificationList = rows;
        }
        this.total = response.total;
      }).finally(() => {
        this.loading = false;
        this.loadingMore = false;
      });
    },
    /** 搜索按钮操作 */
    handleRefresh() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleRefresh();
    },
    /** 底部加载更多 */
    handleLoadMore() {
      if (this.loadingMore || this.notificationList.length >= this.total) {
        return;
      }
      this.queryParams.pageNum += 1;
      this.getList(true);
    },
    /** 标记为已读 */
    handleMarkRead(row) {
      const payload = { ...row, readFlag: 'Y' };
      updateNotification(payload).then(() => {
        this.$modal.msgSuccess("已标记为已读");
        row.readFlag = 'Y';
      });
    }
  }
};
</script>

<style scoped>
.notification-page {
  display: flex;
  flex-direction: column;
}

.notification-actions {
  margin-bottom: 10px;
  text-align: right;
}

.notification-list {
  min-height: 200px;
}

.notification-card {
  margin-bottom: 16px;
  transition: all 0.2s;
}

.notification-card.is-read {
  opacity: 0.7;
}

.notification-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.notification-title {
  font-weight: 600;
}

.notification-content {
  min-height: 60px;
  margin-bottom: 8px;
  color: #606266;
  font-size: 13px;
}

.notification-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
  color: #909399;
}

.notification-load-more {
  margin: 16px 0;
  text-align: center;
  color: #909399;
}

.notification-load-more.finished {
  font-size: 12px;
}

.notification-empty {
  margin-top: 40px;
}
</style>
