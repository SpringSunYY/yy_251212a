<template>
  <div class="app-container home-dashboard">
    <!-- 头部：欢迎 + 当前时间 -->
    <div class="home-header">
      <div class="home-header-left">
        <div class="home-welcome">你好，{{ username || '用户' }}</div>
        <div class="home-subtitle">这里是你的待办任务时间视图</div>
      </div>
      <div class="home-header-right">
        <div class="home-time-label">当前时间</div>
        <div class="home-time-value">{{ formattedNow }}</div>
      </div>
    </div>

    <!-- 待办任务时间视图 -->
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
        <el-skeleton v-if="loading" animated :rows="4" />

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
  </div>
</template>

<script>
import { listTask } from "@/api/manage/task";

export default {
  name: "Index",
  data() {
    return {
      username: "",
      userId: "",
      now: new Date(),
      timer: null,
      loading: false,
      taskList: []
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
  },
  beforeDestroy() {
    if (this.timer) {
      clearInterval(this.timer);
      this.timer = null;
    }
  },
  methods: {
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
}
</style>


