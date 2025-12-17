<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="音效编号" prop="id">
        <el-input
          v-model="queryParams.id"
          placeholder="请输入音效编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="音效名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入音效名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['manage:focusSound:add']"
        >新增</el-button>
      </el-col>
    </el-row>

    <!-- 卡片形式展示音效列表 -->
    <div class="sound-card-list" v-loading="loading">
      <el-row :gutter="20">
        <el-col
          v-for="item in focusSoundList"
          :key="item.id"
          :span="8"
        >
          <el-card shadow="hover" class="sound-card">
            <div class="sound-card-header">
              <div class="sound-card-title">
                <span class="sound-name">{{ item.name || '未命名音效' }}</span>
                <span
                  v-if="item.userName"
                  class="sound-user"
                >
                  {{ item.userName }}
                </span>
              </div>
            </div>

            <div class="sound-card-content">
              <div
                v-if="item.content"
                class="sound-desc"
                :title="item.content"
              >
                {{ item.content }}
              </div>
              <div v-else class="sound-desc empty">暂无描述</div>
            </div>

            <div class="sound-card-middle">
              <el-button
                v-if="item.fileUrl"
                type="primary"
                size="mini"
                icon="el-icon-video-play"
                @click="playSound(item)"
              >
                播放音效
              </el-button>
            </div>

            <div class="sound-card-actions">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(item)"
                v-hasPermi="['manage:focusSound:edit']"
              >修改</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(item)"
                v-hasPermi="['manage:focusSound:remove']"
              >删除</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <div
        class="load-more-wrapper"
        v-if="focusSoundList.length < total"
      >
        <el-button
          type="primary"
          plain
          :loading="loadingMore"
          @click="loadMore"
        >加载更多</el-button>
      </div>

      <div
        class="no-data"
        v-if="!loading && !focusSoundList.length"
      >
        暂无数据
      </div>
    </div>

    <!-- 添加或修改专注音效对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="音效名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入音效名称" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input
            type="textarea"
            v-model="form.content"
            :rows="4"
            placeholder="请输入描述"
          />
        </el-form-item>
        <el-form-item label="音效文件" prop="fileUrl">
          <file-upload :file-size="50" :file-type="['MP3','mp3']" v-model="form.fileUrl"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import { listFocusSound, getFocusSound, delFocusSound, addFocusSound, updateFocusSound } from "@/api/manage/focusSound";
import audioBus from "@/utils/audioBus";

export default {
  name: "FocusSound",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 底部加载更多状态
      loadingMore: false,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 专注音效列表数据
      focusSoundList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: null,
        name: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户编号不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "音效名称不能为空", trigger: "blur" }
        ],
        fileUrl: [
          { required: true, message: "文件地址不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询专注音效列表 */
    getList() {
      this.loading = true;
      listFocusSound(this.queryParams).then(response => {
        // 查询时重置列表
        this.focusSoundList = response.rows;
        this.total = response.total;
        this.loading = false;
        // 更新全局播放器可用的播放列表
        this.updateGlobalPlaylist();
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        userId: null,
        name: null,
        content: null,
        fileUrl: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加专注音效";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id;
      getFocusSound(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改专注音效";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateFocusSound(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFocusSound(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const id = row.id;
      this.$modal.confirm('是否确认删除专注音效编号为"' + id + '"的数据项？').then(function() {
        return delFocusSound(id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 播放音效（mp3）- 通过全局播放器播放 */
    playSound(item) {
      if (!item || !item.fileUrl) {
        this.$message.warning("没有可播放的音效文件");
        return;
      }
      audioBus.$emit("play", {
        id: item.id,
        name: item.name,
        userName: item.userName,
        fileUrl: item.fileUrl,
      });
    },
    /** 底部加载更多 */
    loadMore() {
      if (this.loadingMore) {
        return;
      }
      if (this.focusSoundList.length >= this.total) {
        return;
      }
      this.loadingMore = true;
      this.queryParams.pageNum += 1;
      listFocusSound(this.queryParams).then(response => {
        this.focusSoundList = this.focusSoundList.concat(response.rows);
        this.total = response.total;
        // 追加数据后，同步更新全局播放列表
        this.updateGlobalPlaylist();
      }).finally(() => {
        this.loadingMore = false;
      });
    },
    // 同步当前查询结果到全局播放器的播放列表
    updateGlobalPlaylist() {
      const playlist = this.focusSoundList.map(item => ({
        id: item.id,
        name: item.name,
        userName: item.userName,
        fileUrl: item.fileUrl,
      }));
      audioBus.$emit("updatePlaylist", playlist);
    }
  }
};
</script>

<style scoped>
.sound-card-list {
  margin-top: 14px;
}

.sound-card {
  margin-bottom: 20px;
  display: flex;
  flex-direction: column;
  height: 100%;
  border-radius: 12px;
  overflow: hidden;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  transition: transform 0.16s ease, box-shadow 0.16s ease;
}

.sound-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
}

.sound-card ::v-deep .el-card__body {
  padding: 14px 16px 12px;
}

.sound-card-header {
  margin-bottom: 2px;
}

.sound-card-title {
  font-size: 15px;
  font-weight: 600;
  margin-bottom: 2px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.sound-name {
  flex: 1;
  margin-right: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.sound-user {
  font-size: 12px;
  color: #909399;
  padding: 2px 6px;
  border-radius: 10px;
  background: #f4f4f5;
  max-width: 120px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.sound-card-content {
  font-size: 13px;
  color: #606266;
  margin: 6px 0 10px;
  min-height: 40px;
}

.sound-desc {
  max-height: 40px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  word-break: break-all;
}

.sound-desc.empty {
  color: #C0C4CC;
}

.sound-card-middle {
  margin-bottom: 10px;
  display: flex;
  justify-content: flex-start;
}

.sound-card-actions {
  border-top: 1px solid #f0f2f5;
  padding-top: 8px;
  margin-top: auto;
  text-align: right;
}

.load-more-wrapper {
  text-align: center;
  margin: 10px 0 20px;
}

.no-data {
  text-align: center;
  color: #909399;
  padding: 40px 0;
}
</style>
