<template>
  <div class="offline-page">
    <div class="offline-shell">
      <div class="offline-left">
        <div class="chip">离线模式</div>
        <div class="title">离线工作</div>
        <div class="subtitle">离线工作，专注当下，不受网络干扰。</div>
        <div class="timer-block">
          <div class="timer">{{ formattedDuration }}</div>
          <div class="timer-label">离线时长</div>
        </div>
        <el-button
          type="info"
          plain
          icon="el-icon-switch-button"
          @click="goBack"
        >
          返回首页
        </el-button>
      </div>
      <div class="offline-right">
        <div class="circle"></div>
        <div class="ring ring-1"></div>
        <div class="ring ring-2"></div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "OfflineModePage",
  data() {
    return {
      startTime: Date.now(),
      now: Date.now(),
      timer: null
    };
  },
  computed: {
    durationMs() {
      return Math.max(0, this.now - this.startTime);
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
    this.startTimer();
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
        this.now = Date.now();
      }, 1000);
    },
    goBack() {
      this.$router.replace("/index");
    }
  }
};
</script>

<style scoped lang="scss">
.offline-page {
  position: fixed;
  inset: 0;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}

.offline-shell {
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

.offline-left {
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
  background: rgba(107, 114, 128, 0.1);
  color: #6b7280;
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

.offline-right {
  flex: 1;
  position: relative;
  background: linear-gradient(135deg, #e5e7eb, #d1d5db);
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
  border: 1px dashed rgba(209, 213, 219, 0.8);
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
  .offline-shell {
    flex-direction: column;
  }

  .offline-right {
    display: none;
  }
}
</style>
