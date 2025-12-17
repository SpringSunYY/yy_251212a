<template>
  <div class="interrupt-page">
    <div class="interrupt-shell">
      <div class="interrupt-left">
        <div class="chip">干扰屏蔽模式</div>
        <div class="title">
          {{ interruptInfo.focusTitle || '未命名干扰' }}
        </div>
        <div class="subtitle">远离干扰，给自己一小段干净的时间。</div>
        <div class="desc" v-if="interruptInfo.content">
          {{ interruptInfo.content }}
        </div>
        <div class="timer-block">
          <div class="timer">{{ formattedDuration }}</div>
          <div class="timer-label">已屏蔽时长</div>
        </div>
        <el-button
          type="warning"
          plain
          icon="el-icon-check"
          :loading="endLoading"
          @click="handleEndInterrupt"
        >
          结束干扰屏蔽
        </el-button>
      </div>
      <div class="interrupt-right">
        <div class="circle"></div>
        <div class="ring ring-1"></div>
        <div class="ring ring-2"></div>
      </div>
    </div>
  </div>
</template>

<script>
import { addFocusInterrupt } from "@/api/manage/focusInterrupt";

export default {
  name: "InterruptModePage",
  data() {
    return {
      interruptInfo: {
        userId: null,
        focusTitle: "",
        content: "",
        startTime: null // 时间戳（毫秒）
      },
      now: Date.now(),
      timer: null,
      endLoading: false
    };
  },
  computed: {
    durationMs() {
      if (!this.interruptInfo.startTime) return 0;
      return Math.max(0, this.now - this.interruptInfo.startTime);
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
    this.loadInterruptInfo();
    this.startTimer();
  },
  beforeDestroy() {
    if (this.timer) {
      clearInterval(this.timer);
      this.timer = null;
    }
  },
  methods: {
    loadInterruptInfo() {
      try {
        const raw = window.sessionStorage.getItem("currentInterruptSession");
        if (!raw) {
          this.$message.error("当前没有正在进行的干扰屏蔽模式");
          this.$router.replace("/index");
          return;
        }
        const parsed = JSON.parse(raw);
        this.interruptInfo = {
          userId: parsed.userId || null,
          focusTitle: parsed.focusTitle || "",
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
    handleEndInterrupt() {
      this.$confirm("确定要结束本次干扰屏蔽吗？", "提示", {
        type: "warning"
      }).then(() => {
        this.endLoading = true;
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
        const payload = {
          userId: this.interruptInfo.userId,
          focusTitle: this.interruptInfo.focusTitle,
          startTime: formatDateTime(new Date(this.interruptInfo.startTime)),
          endTime: formatDateTime(endDate),
          content: this.interruptInfo.content || ""
          // duration 由后端根据开始/结束时间计算，保持与专注模式逻辑一致
        };
        addFocusInterrupt(payload)
          .then(() => {
            this.$message.success("本次干扰屏蔽已结束，记录已保存");
            window.sessionStorage.removeItem("currentInterruptSession");
            this.$router.replace("/index");
          })
          .finally(() => {
            this.endLoading = false;
          });
      }).catch(() => {});
    }
  }
};
</script>

<style scoped lang="scss">
.interrupt-page {
  position: fixed;
  inset: 0;
  background: linear-gradient(135deg, #fff7ed, #fef3c7);
  display: flex;
  align-items: center;
  justify-content: center;
}

.interrupt-shell {
  display: flex;
  align-items: stretch;
  justify-content: space-between;
  background: #ffffff;
  border-radius: 18px;
  box-shadow: 0 22px 45px rgba(15, 23, 42, 0.18);
  overflow: hidden;
  width: 760px;
  max-width: 92vw;
}

.interrupt-left {
  flex: 1.2;
  padding: 28px 32px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.chip {
  display: inline-flex;
  align-items: center;
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 11px;
  background: rgba(251, 146, 60, 0.1);
  color: #ea580c;
}

.title {
  font-size: 22px;
  font-weight: 600;
  color: #111827;
}

.subtitle {
  font-size: 13px;
  color: #6b7280;
}

.desc {
  font-size: 13px;
  color: #4b5563;
  background: #f9fafb;
  border-radius: 10px;
  padding: 8px 10px;
  max-height: 80px;
  overflow: auto;
}

.timer-block {
  margin-top: 4px;
  margin-bottom: 6px;
}

.timer {
  font-size: 34px;
  font-weight: 700;
  color: #111827;
  letter-spacing: 0.08em;
}

.timer-label {
  font-size: 12px;
  color: #9ca3af;
}

.interrupt-right {
  flex: 1;
  position: relative;
  background: radial-gradient(circle at 10% 20%, #fdba74, #f97316);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.circle {
  width: 140px;
  height: 140px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.12);
  box-shadow: 0 0 0 14px rgba(255, 255, 255, 0.08);
}

.ring {
  position: absolute;
  border-radius: 50%;
  border: 1px dashed rgba(254, 249, 195, 0.8);
}

.ring-1 {
  width: 190px;
  height: 190px;
}

.ring-2 {
  width: 240px;
  height: 240px;
}

@media (max-width: 768px) {
  .interrupt-shell {
    flex-direction: column;
  }

  .interrupt-right {
    display: none;
  }
}
</style>


