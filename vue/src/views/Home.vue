<template>
  <el-card class="main-card" style="margin: 15px; min-height: calc(100vh - 80px)">
    <!--    头部数据-->
    <div>
      <el-row :gutter="20" class="topInfo">
        <el-col :span="6" :xs="12" :sm="12" :md="6">
          <div id="stuNumDiv" class="el-colDiv">
            <div id="ssv1-main-text" class="nowDiv">实时</div>
            <span class="title">学生统计</span><br/>
            <span class="digital">{{ this.studentNum }}</span><br/>
            <span class="last-span">当前分类总记录数</span>
          </div>
        </el-col>
        <el-col :span="6" :xs="12" :sm="12" :md="6">
          <div id="haveRoomDiv" class="el-colDiv">
            <div id="ssv2-main-text" class="nowDiv">实时</div>
            <span class="title">住宿人数</span><br/>
            <span class="digital">{{ this.haveRoomStudentNum }}</span><br/>
            <span class="last-span">当前分类总记录数</span>
          </div>
        </el-col>
        <el-col :span="6" :xs="12" :sm="12" :md="6">
          <div id="repairNum" class="el-colDiv">
            <div id="ssv3-main-text" class="nowDiv">实时</div>
            <span class="title">报修统计</span><br/>
            <span class="digital">{{ this.repairOrderNum }}</span><br/>
            <span class="last-span">当前分类总记录数</span>
          </div>
        </el-col>
        <el-col :span="6" :xs="12" :sm="12" :md="6">
          <div id="emptyRoom" class="el-colDiv">
            <div id="ssv4-main-text" class="nowDiv">实时</div>
            <span class="title">空宿舍统计</span><br/>
            <span class="digital">{{ this.noFullRoomNum }}</span><br/>
            <span class="last-span">当前分类总记录数</span>
          </div>
        </el-col>
      </el-row>
    </div>
    <!-- 下部-->
    <div class="bottom-content">
      <!--   左侧 宿舍通告-->
      <div class="notice-section">
        <div class="section-title">
          <el-icon class="title-icon"><Bell /></el-icon>
          <span>宿舍通告</span>
        </div>
        <el-timeline>
          <el-timeline-item v-for="(activity, index) in activities.slice(0, 8)" :key="index"
                            :timestamp="activity.releaseTime">
            <span class="notice-item">{{ activity.title }}</span>
          </el-timeline-item>
        </el-timeline>
      </div>
      <!--   中部-->
      <div class="chart-section">
        <div class="section-title">
          <el-icon class="title-icon"><PieChart /></el-icon>
          <span>宿舍学生人数分布图</span>
        </div>
        <div class="chart-container">
          <home_echarts/>
        </div>
      </div>
    </div>
  </el-card>
</template>

<script src="@/assets/js/Home.js"></script>

<style scoped>
@import '../assets/css/Home.css';

.main-card {
  border-radius: 12px;
  overflow: hidden;
}

.bottom-content {
  display: flex;
  width: 100%;
  margin-top: 40px;
  gap: 30px;
  flex-wrap: wrap;
}

.notice-section {
  flex: 1;
  min-width: 300px;
}

.chart-section {
  flex: 2;
  min-width: 500px;
}

.section-title {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  color: var(--text-primary);
}

.title-icon {
  margin-right: 10px;
  color: var(--primary-color);
}

.notice-item {
  font-size: 15px;
  color: var(--text-primary);
  font-weight: 500;
  transition: var(--transition);
  cursor: pointer;
}

.notice-item:hover {
  color: var(--primary-color);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .bottom-content {
    flex-direction: column;
  }
  
  .notice-section,
  .chart-section {
    width: 100%;
  }
  
  .el-colDiv {
    height: 120px;
    padding: 15px;
  }
  
  .digital {
    font-size: 28px;
  }
  
  .title {
    font-size: 16px;
  }
}
</style>