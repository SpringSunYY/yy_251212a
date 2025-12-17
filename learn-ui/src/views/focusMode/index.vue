<template>
  <div class="focus-mode-page">
    <div class="focus-mode-card">
      <div class="focus-header">
        <div class="focus-title">
          正在专注：{{ focusInfo.focusTitle || '未命名专注' }}
        </div>
        <div class="focus-subtitle" v-if="focusInfo.focusMode">
          模式：{{ focusInfo.focusMode }}
        </div>
      </div>
      <div class="focus-main">
        <div class="focus-timer">
          {{ formattedDuration }}
        </div>
        <div class="focus-timer-label">已专注时长</div>
        <div class="focus-desc" v-if="focusInfo.content">
          {{ focusInfo.content }}
        </div>
        <div class="focus-hint">
          请保持专注，直到你准备好结束本次专注。
        </div>
      </div>
      <div class="focus-actions">
        <el-button type="danger" icon="el-icon-switch-button" @click="openEndDialog">
          结束专注模式
        </el-button>
      </div>
    </div>

    <!-- 结束专注模式需要再次输入密码 -->
    <el-dialog
      title="结束专注模式"
      :visible.sync="endDialogVisible"
      width="400px"
      append-to-body
    >
      <el-form :model="endForm" :rules="endFormRules" ref="endForm" label-width="80px">
        <el-form-item label="专注标题">
          <span>{{ focusInfo.focusTitle }}</span>
        </el-form-item>
        <el-form-item label="专注密码" prop="focusPassword">
          <el-input
            v-model="endForm.focusPassword"
            type="password"
            placeholder="请输入开始时设置的专注密码"
            show-password
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelEndDialog">取 消</el-button>
        <el-button type="primary" :loading="endDialogLoading" @click="handleEndFocus">
          确 定
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { addFocusSession } from "@/api/manage/focusSession";

export default {
  name: "FocusModePage",
  data() {
    return {
      focusInfo: {
        userId: null,
        focusTitle: "",
        focusPassword: "",
        focusMode: "",
        content: "",
        startTime: null // 时间戳（毫秒）
      },
      now: Date.now(),
      timer: null,
      endDialogVisible: false,
      endDialogLoading: false,
      endForm: {
        focusPassword: ""
      },
      endFormRules: {
        focusPassword: [
          { required: true, message: "请输入专注密码", trigger: "blur" }
        ]
      }
    };
  },
  computed: {
    durationMs() {
      if (!this.focusInfo.startTime) return 0;
      return Math.max(0, this.now - this.focusInfo.startTime);
    },
    formattedDuration() {
      const totalSeconds = Math.floor(this.durationMs / 1000);
      const h = Math.floor(totalSeconds / 3600);
      const m = Math.floor((totalSeconds % 3600) / 60);
      const s = totalSeconds % 60;
      const pad = n => (n < 10 ? "0" + n : "" + n);
      if (h > 0) {
        return `${pad(h)}:${pad(m)}:${pad(s)}`;
      }
      return `${pad(m)}:${pad(s)}`;
    }
  },
  created() {
    this.loadFocusInfo();
    this.startTimer();
  },
  beforeDestroy() {
    if (this.timer) {
      clearInterval(this.timer);
      this.timer = null;
    }
  },
  methods: {
    loadFocusInfo() {
      try {
        const raw = window.sessionStorage.getItem("currentFocusSession");
        if (!raw) {
          this.$message.error("当前没有正在进行的专注模式");
          this.$router.replace("/index");
          return;
        }
        const parsed = JSON.parse(raw);
        this.focusInfo = {
          userId: parsed.userId || null,
          focusTitle: parsed.focusTitle || "",
          focusPassword: parsed.focusPassword || "",
          focusMode: parsed.focusMode || "",
          content: parsed.content || "",
          startTime: parsed.startTime || Date.now()
        };
      } catch (e) {
        // 解析异常则直接返回首页
        this.$router.replace("/index");
      }
    },
    startTimer() {
      this.timer = setInterval(() => {
        this.now = Date.now();
      }, 1000);
    },
    openEndDialog() {
      this.endForm.focusPassword = "";
      this.endDialogVisible = true;
    },
    cancelEndDialog() {
      if (this.$refs.endForm) {
        this.$refs.endForm.resetFields();
      }
      this.endDialogVisible = false;
    },
    handleEndFocus() {
      this.$refs.endForm.validate(valid => {
        if (!valid) return;
        if (this.endForm.focusPassword !== this.focusInfo.focusPassword) {
          this.$message.error("专注密码不正确，请重新输入");
          return;
        }
        this.endDialogLoading = true;
        const endDate = new Date();
        const pad = n => (n < 10 ? "0" + n : "" + n);
        const formatDateTime = d => {
          const y = d.getFullYear();
          const m = pad(d.getMonth() + 1);
          const dd = pad(d.getDate());
          const hh = pad(d.getHours());
          const mm = pad(d.getMinutes());
          const ss = pad(d.getSeconds());
          return `${y}-${m}-${dd} ${hh}:${mm}:${ss}`;
        };
        const durationMinutes = Math.floor(this.durationMs / 60000);
        const payload = {
          userId: this.focusInfo.userId,
          focusTitle: this.focusInfo.focusTitle,
          focusPassword: this.focusInfo.focusPassword,
          startTime: formatDateTime(new Date(this.focusInfo.startTime)),
          endTime: formatDateTime(endDate),
          duration: durationMinutes,
          focusMode: this.focusInfo.focusMode || "专注模式",
          content: this.focusInfo.content || ""
        };
        addFocusSession(payload)
          .then(() => {
            this.$message.success("本次专注已结束，记录已保存");
            window.sessionStorage.removeItem("currentFocusSession");
            this.endDialogVisible = false;
            this.$router.replace("/index");
          })
          .finally(() => {
            this.endDialogLoading = false;
          });
      });
    }
  }
};
</script>

<style scoped lang="scss">
.focus-mode-page {
  position: fixed;
  inset: 0;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
}

.focus-mode-card {
  background: #ffffff;
  border-radius: 16px;
  box-shadow: 0 18px 40px rgba(31, 45, 61, 0.12);
  padding: 32px 40px 28px;
  min-width: 420px;
  max-width: 520px;
  display: flex;
  flex-direction: column;
}

.focus-header {
  margin-bottom: 16px;
}

.focus-title {
  font-size: 22px;
  font-weight: 600;
  color: #1f2933;
  margin-bottom: 4px;
}

.focus-subtitle {
  font-size: 13px;
  color: #6b7280;
}

.focus-main {
  text-align: center;
  padding: 12px 0 8px;
}

.focus-timer {
  font-size: 40px;
  font-weight: 700;
  color: #111827;
  letter-spacing: 0.08em;
}

.focus-timer-label {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 4px;
  letter-spacing: 0.16em;
  text-transform: uppercase;
}

.focus-desc {
  margin-top: 16px;
  font-size: 13px;
  color: #4b5563;
  padding: 8px 10px;
  background: #f9fafb;
  border-radius: 8px;
  text-align: left;
  max-height: 80px;
  overflow: auto;
}

.focus-hint {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 12px;
}

.focus-actions {
  margin-top: 16px;
  text-align: right;
}
</style>


