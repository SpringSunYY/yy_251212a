<template>
  <div class="app-container home-dashboard">
    <!-- 头部：欢迎 + 当前时间 -->
    <div class="home-header">
      <div class="home-header-left">
        <div class="home-welcome">你好，{{ username || '用户' }}</div>
        <div class="home-subtitle">这里是你的待办任务时间视图</div>
        <el-button
          type="info"
          icon="el-icon-connection"
          @click="goToOfflineMode"
          size="small"
          style="margin-top: 8px"
        >
          离线模式
        </el-button>
      </div>
      <div class="home-header-right">
        <div class="home-time-label">当前时间</div>
        <div class="home-time-value">{{ formattedNow }}</div>
      </div>
    </div>

    <el-row :gutter="10" class="chart-container">
      <el-col :span="12" class="chart-wrapper">
        <div class="chart-inner">
          <div class="chart-body">
            <BarAutoCarouselCharts :chart-name="focusSessionName"
                                   :chart-data="focusSessionData"/>
          </div>
          <div class="chart-footer">
            <el-button
              type="primary"
              icon="el-icon-time"
              @click="openFocusDialog"
              v-hasPermi="['manage:focusSession:add']"
            >
              开始专注模式
            </el-button>
          </div>
        </div>
      </el-col>
      <el-col :span="12" class="chart-wrapper">
        <div class="chart-inner">
          <div class="chart-body">
            <LineSimpleCharts
              :chart-data="focusInterruptData"
              :chartTitle="focusInterruptName"/>
          </div>
          <div class="chart-footer">
            <el-button
              type="warning"
              icon="el-icon-no-smoking"
              @click="openInterruptDialog"
              v-hasPermi="['manage:focusInterrupt:add']"
            >
              开始干扰屏蔽
            </el-button>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 待办任务 + 未读通知 左右布局 -->
    <div class="home-main">
      <!-- 待办任务时间视图（左侧） -->
      <el-card class="task-card" shadow="hover">
        <div slot="header" class="task-card-header">
          <span>我的待办任务（未完成）</span>
          <span class="task-card-extra">
          共 {{ taskList.length }} 条
        </span>
        </div>

        <el-empty
          v-if="!loading && (!taskList || taskList.length === 0)"
          description="当前没有未完成的待办任务"
        />

        <div v-else class="task-timeline-wrapper">
          <el-skeleton v-if="loading" animated :rows="4"/>

          <el-timeline v-else>
            <el-timeline-item
              v-for="item in taskList"
              :key="item.id"
              :timestamp="formatDate(item.planTime)"
              :color="getPriorityColor(item.priority)"
            >
              <div class="task-item">
                <div class="task-item-main">
                  <span class="task-title">{{ item.title }}</span>
                  <el-tag
                    v-if="item.priority"
                    size="mini"
                    :type="getPriorityTagType(item.priority)"
                    class="task-priority"
                  >
                    优先级：{{ item.priority }}
                  </el-tag>
                </div>
                <div class="task-meta">
                  <span v-if="item.dueTime">
                    截止：{{ formatDate(item.dueTime) }}
                  </span>
                  <span v-if="item.createTime">
                    创建：{{ formatDate(item.createTime) }}
                  </span>
                </div>
              </div>
            </el-timeline-item>
          </el-timeline>
        </div>
      </el-card>

      <!-- 未读通知（右侧） -->
      <el-card class="notification-card" shadow="hover">
        <div slot="header" class="notification-card-header">
          <span>我的通知（未读）</span>
          <span class="notification-card-extra">
          共 {{ notificationList.length }} 条
        </span>
        </div>

        <el-empty
          v-if="!notificationLoading && (!notificationList || notificationList.length === 0)"
          description="当前没有未读通知"
        />

        <div v-else class="notification-list">
          <el-skeleton v-if="notificationLoading" animated :rows="4"/>
          <div v-else>
            <div
              v-for="item in notificationList"
              :key="item.id"
              class="notification-item"
            >
              <div class="notification-item-header">
                <span class="notification-title">通知 #{{ item.id }}</span>
                <el-tag size="mini" type="success">未读</el-tag>
              </div>
              <div class="notification-content" v-html="item.content"></div>
              <div class="notification-footer">
                <span class="time">
                  {{ parseTime ? parseTime(item.createTime, '{y}-{m}-{d} {h}:{i}') : formatDate(item.createTime) }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 开始专注模式对话框 -->
    <el-dialog
      title="开始专注模式"
      :visible.sync="focusDialogVisible"
      width="400px"
      append-to-body
    >
      <el-form
        ref="focusForm"
        :model="focusForm"
        :rules="focusFormRules"
        label-width="80px"
      >
        <el-form-item label="专注标题" prop="focusTitle">
          <el-input
            v-model="focusForm.focusTitle"
            placeholder="请输入本次专注的标题"
            maxlength="50"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="专注密码" prop="focusPassword">
          <el-input
            v-model="focusForm.focusPassword"
            type="password"
            placeholder="请输入本次专注的密码"
            show-password
          />
        </el-form-item>
        <el-form-item label="专注模式" prop="focusMode">
          <el-input
            v-model="focusForm.focusMode"
            placeholder="例如：番茄钟、深度工作等"
            maxlength="50"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="专注描述">
          <el-input
            type="textarea"
            v-model="focusForm.content"
            :rows="3"
            placeholder="可以简单说明这次专注的内容或目标（可选）"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelFocusDialog">取 消</el-button>
        <el-button type="primary" :loading="focusDialogLoading" @click="handleStartFocus">
          确 定
        </el-button>
      </div>
    </el-dialog>

    <!-- 开始干扰屏蔽模式对话框 -->
    <el-dialog
      title="开始干扰屏蔽模式"
      :visible.sync="interruptDialogVisible"
      width="400px"
      append-to-body
    >
      <el-form
        ref="interruptFormRef"
        :model="interruptForm"
        :rules="interruptFormRules"
        label-width="90px"
      >
        <el-form-item label="干扰标题" prop="focusTitle">
          <el-input
            v-model="interruptForm.focusTitle"
            placeholder="例如：屏蔽刷短视频、屏蔽聊天软件等"
            maxlength="50"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="干扰描述">
          <el-input
            type="textarea"
            v-model="interruptForm.content"
            :rows="3"
            placeholder="可以简单说明这次干扰的内容或目标（可选）"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelInterruptDialog">取 消</el-button>
        <el-button type="primary" :loading="interruptDialogLoading" @click="handleStartInterrupt">
          确 定
        </el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {listTask} from "@/api/manage/task";
import {listNotification} from "@/api/manage/notification";
import BarAutoCarouselCharts from "@/components/BarAutoCarouselCharts/index.vue";
import LineSimpleCharts from "@/components/LineSimpleCharts/index.vue";
import {statisticsFocusSession} from "@/api/manage/focusSession";
import {statisticsFocusInterrupt} from "@/api/manage/focusInterrupt";

export default {
  name: "Index",
  components: {LineSimpleCharts, BarAutoCarouselCharts},
  data() {
    return {
      focusSessionData: {},
      focusSessionName: "专注记录统计（单位：小时）",
      focusInterruptData: {},
      focusInterruptName: "干扰屏蔽记录统计（单位：小时）",
      username: "",
      userId: "",
      now: new Date(),
      timer: null,
      loading: false,
      taskList: [],
      // 未读通知
      notificationLoading: false,
      notificationList: [],
      // 专注模式
      focusDialogVisible: false,
      focusForm: {
        focusTitle: "",
        focusPassword: "",
        focusMode: "",
        content: ""
      },
      focusDialogLoading: false,
      focusFormRules: {
        focusTitle: [
          {required: true, message: "请输入专注标题", trigger: "blur"}
        ],
        focusPassword: [
          {required: true, message: "请输入专注密码", trigger: "blur"}
        ],
        focusMode: [
          {required: true, message: "请输入专注模式", trigger: "blur"}
        ]
      },
      // 干扰屏蔽模式
      interruptDialogVisible: false,
      interruptForm: {
        focusTitle: "",
        content: ""
      },
      interruptDialogLoading: false,
      interruptFormRules: {
        focusTitle: [
          {required: true, message: "请输入干扰标题", trigger: "blur"}
        ]
      }
    };
  },
  computed: {
    formattedNow() {
      const y = this.now.getFullYear();
      const m = String(this.now.getMonth() + 1).padStart(2, "0");
      const d = String(this.now.getDate()).padStart(2, "0");
      const hh = String(this.now.getHours()).padStart(2, "0");
      const mm = String(this.now.getMinutes()).padStart(2, "0");
      const ss = String(this.now.getSeconds()).padStart(2, "0");
      return `${y}-${m}-${d} ${hh}:${mm}:${ss}`;
    }
  },
  created() {
    // 获取用户名和用户ID
    this.userId = this.$store.state.user.id;
    this.username = this.$store.state.user.name;

    this.startTimer();
    this.loadTasks();
    this.loadNotifications();
    this.getFocusSessionData();
    this.getFocusInterruptData();
  },
  beforeDestroy() {
    if (this.timer) {
      clearInterval(this.timer);
      this.timer = null;
    }
  },
  methods: {
    getFocusInterruptData() {
      statisticsFocusInterrupt().then(res => {
        if (!res.data || !res.data.names || !res.data.values) {
          return;
        }
        var names = []
        var values = []
        res.data.names.forEach((name, index) => {
          names.push(name)
          var value = res.data.values[index]
          // 将时间转换为小时
          value = value / 3600
          value = value.toFixed(3)
          values.push(value)
        })
        this.focusInterruptData = {
          names: names,
          values: values
        };
      })
    },
    getFocusSessionData() {
      statisticsFocusSession().then(res => {
        if (!res.data || !res.data.names || !res.data.values) {
          return;
        }
        var names = []
        var values = []
        res.data.names.forEach((name, index) => {
          names.push(name)
          var value = res.data.values[index]
          // 将时间转换为小时
          value = value / 3600
          value = value.toFixed(3)
          values.push(value)
        })
        this.focusSessionData = {
          names: names,
          values: values
        };
      })
    },
    /** 打开专注模式对话框 */
    openFocusDialog() {
      this.focusForm.focusTitle = "";
      this.focusForm.focusPassword = "";
      this.focusForm.focusMode = "";
      this.focusForm.content = "";
      this.focusDialogVisible = true;
    },
    /** 取消专注模式对话框 */
    cancelFocusDialog() {
      if (this.$refs.focusForm) {
        this.$refs.focusForm.resetFields();
      }
      this.focusDialogVisible = false;
    },
    /** 提交并开始专注模式（仅前端记录，不立即入库） */
    handleStartFocus() {
      this.$refs.focusForm.validate(valid => {
        if (!valid) return;
        if (!this.userId) {
          this.$modal && this.$modal.msgError && this.$modal.msgError("用户信息未初始化，请稍后重试");
          return;
        }
        this.focusDialogLoading = true;
        const startTime = Date.now();
        // 将当前专注信息仅保存在前端 sessionStorage，供专注页使用
        const focusInfo = {
          userId: this.userId,
          focusTitle: this.focusForm.focusTitle,
          focusPassword: this.focusForm.focusPassword,
          focusMode: this.focusForm.focusMode,
          content: this.focusForm.content,
          startTime
        };
        window.sessionStorage.setItem("currentFocusSession", JSON.stringify(focusInfo));
        this.focusDialogVisible = false;
        this.focusDialogLoading = false;
        // 跳转到专注模式页面（无侧边栏）
        this.$router.push({path: "/focus-mode"});
      });
    },
    /** 打开干扰屏蔽模式对话框 */
    openInterruptDialog() {
      this.interruptForm.focusTitle = "";
      this.interruptForm.content = "";
      this.interruptDialogVisible = true;
    },
    /** 取消干扰屏蔽模式对话框 */
    cancelInterruptDialog() {
      if (this.$refs.interruptFormRef) {
        this.$refs.interruptFormRef.resetFields();
      }
      this.interruptDialogVisible = false;
    },
    /** 提交并开始干扰屏蔽模式（仅前端记录，不立即入库） */
    handleStartInterrupt() {
      this.$refs.interruptFormRef.validate(valid => {
        if (!valid) return;
        if (!this.userId) {
          this.$modal && this.$modal.msgError && this.$modal.msgError("用户信息未初始化，请稍后重试");
          return;
        }
        this.interruptDialogLoading = true;
        const startTime = Date.now();
        const interruptInfo = {
          userId: this.userId,
          focusTitle: this.interruptForm.focusTitle,
          content: this.interruptForm.content,
          startTime
        };
        window.sessionStorage.setItem("currentInterruptSession", JSON.stringify(interruptInfo));
        this.interruptDialogVisible = false;
        this.interruptDialogLoading = false;
        // 跳转到干扰屏蔽模式页面（无侧边栏）
        this.$router.push({path: "/interrupt-mode"});
      });
    },
    /** 跳转到离线模式页面 */
    goToOfflineMode() {
      this.$router.push({path: "/offline-mode"});
    },
    startTimer() {
      this.timer = setInterval(() => {
        this.now = new Date();
      }, 1000);
    },
    /** 查询当前用户未完成的待办任务（status = '0'） */
    loadTasks() {
      if (!this.userId) {
        // 如果用户信息尚未初始化，则稍后重试一次
        setTimeout(this.loadTasks, 500);
        return;
      }
      this.loading = true;
      const query = {
        pageNum: 1,
        pageSize: 50,
        status: "0",
        userId: this.userId
      };
      listTask(query)
        .then(response => {
          const rows = response && response.rows ? response.rows : [];
          // 按计划时间升序排序
          this.taskList = rows.slice().sort((a, b) => {
            const aTime = a.planTime ? new Date(a.planTime).getTime() : 0;
            const bTime = b.planTime ? new Date(b.planTime).getTime() : 0;
            return aTime - bTime;
          });
        })
        .finally(() => {
          this.loading = false;
        });
    },
    /** 查询当前用户未读通知（read_flag = 'N'） */
    loadNotifications() {
      if (!this.userId) {
        setTimeout(this.loadNotifications, 500);
        return;
      }
      this.notificationLoading = true;
      const query = {
        pageNum: 1,
        pageSize: 10,
        readFlag: "N"
      };
      listNotification(query)
        .then(response => {
          const rows = response && response.rows ? response.rows : [];
          this.notificationList = rows;
        })
        .finally(() => {
          this.notificationLoading = false;
        });
    },
    formatDate(value) {
      if (!value) {
        return "";
      }
      // 如果后端已经是 yyyy-MM-dd 这样的字符串，直接返回
      if (typeof value === "string" && value.length <= 10) {
        return value;
      }
      const date = new Date(value);
      if (Number.isNaN(date.getTime())) {
        return value;
      }
      const y = date.getFullYear();
      const m = String(date.getMonth() + 1).padStart(2, "0");
      const d = String(date.getDate()).padStart(2, "0");
      return `${y}-${m}-${d}`;
    },
    getPriorityColor(priority) {
      if (!priority) return "#409EFF";
      const p = String(priority).toLowerCase();
      if (p.includes("高") || p === "3") return "#F56C6C";
      if (p.includes("中") || p === "2") return "#E6A23C";
      if (p.includes("低") || p === "1") return "#67C23A";
      return "#409EFF";
    },
    getPriorityTagType(priority) {
      if (!priority) return "info";
      const p = String(priority).toLowerCase();
      if (p.includes("高") || p === "3") return "danger";
      if (p.includes("中") || p === "2") return "warning";
      if (p.includes("低") || p === "1") return "success";
      return "info";
    }
  }
};
</script>

<style scoped lang="scss">
.home-dashboard {
  display: flex;
  flex-direction: column;
  gap: 16px;

  .chart-container {
    .chart-wrapper {
      height: 40vh;
      padding: 0 4px 0 0;

      .chart-inner {
        display: flex;
        flex-direction: column;
        height: 100%;
        background: #fff;
        border-radius: 8px;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
        padding: 12px 16px 10px;
        box-sizing: border-box;
      }

      .chart-body {
        flex: 1;
        overflow: hidden;
      }

      .chart-footer {
        text-align: right;
        padding-top: 8px;
      }
    }
  }


  .home-main {
    display: flex;
    gap: 16px;
    align-items: flex-start;
  }

  .home-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 12px 16px;
    background: #f5f7fa;
    border-radius: 4px;

    .home-header-left {
      .home-welcome {
        font-size: 20px;
        font-weight: 600;
        margin-bottom: 4px;
      }

      .home-subtitle {
        font-size: 13px;
        color: #909399;
      }
    }

    .home-header-right {
      text-align: right;

      .home-time-label {
        font-size: 12px;
        color: #909399;
      }

      .home-time-value {
        font-size: 16px;
        font-weight: 500;
        margin-top: 2px;
      }
    }
  }

  .task-card {
    flex: 2;

    .task-card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      font-size: 14px;

      .task-card-extra {
        font-size: 12px;
        color: #909399;
      }
    }

    .task-timeline-wrapper {
      padding-top: 4px;
    }

    .task-item {
      .task-item-main {
        display: flex;
        align-items: center;
        margin-bottom: 4px;

        .task-title {
          font-weight: 500;
          margin-right: 8px;
        }

        .task-priority {
          margin-left: 4px;
        }
      }

      .task-meta {
        font-size: 12px;
        color: #909399;

        span + span {
          margin-left: 12px;
        }
      }
    }
  }

  .notification-card {
    flex: 1;

    .notification-card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      font-size: 14px;

      .notification-card-extra {
        font-size: 12px;
        color: #909399;
      }
    }

    .notification-list {
      max-height: 360px;
      overflow-y: auto;
    }

    .notification-item {
      padding: 8px 0;
      border-bottom: 1px solid #f0f0f0;

      &:last-child {
        border-bottom: none;
      }

      .notification-item-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 4px;

        .notification-title {
          font-weight: 500;
        }
      }

      .notification-content {
        font-size: 13px;
        color: #606266;
        margin-bottom: 4px;
      }

      .notification-footer {
        font-size: 12px;
        color: #909399;
        text-align: right;
      }
    }
  }
}
</style>


