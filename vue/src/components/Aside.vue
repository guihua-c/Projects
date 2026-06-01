<template>
  <div class="aside-container">
    <div class="logo-section">
      <el-icon size="30px" class="logo-icon"><OfficeBuilding /></el-icon>
      <span class="logo-text">校园宿舍管理系统</span>
    </div>
    <el-menu
      :default-active="this.path"
      router
      class="main-menu"
      unique-opened
      :collapse-transition="false"
    >
      <el-menu-item index="/home" class="menu-item">
        <el-icon class="menu-icon"><House /></el-icon>
        <span>首页</span>
      </el-menu-item>
      <el-sub-menu v-if="this.judgeIdentity()!==0" index="2" class="sub-menu">
        <template #title>
          <el-icon class="menu-icon"><User /></el-icon>
          <span>用户管理</span>
        </template>
        <el-menu-item v-if="this.judgeIdentity()!==0" index="/stuInfo" class="sub-menu-item">
          <span>学生信息</span>
        </el-menu-item>
        <el-menu-item v-if="this.judgeIdentity()===2" index="/dormManagerInfo" class="sub-menu-item">
          <span>宿管信息</span>
        </el-menu-item>
      </el-sub-menu>
      <el-sub-menu v-if="this.judgeIdentity()!==0" index="3" class="sub-menu">
        <template #title>
          <el-icon class="menu-icon"><Coin /></el-icon>
          <span>宿舍管理</span>
        </template>
        <el-menu-item v-if="this.judgeIdentity()!==0" index="/buildingInfo" class="sub-menu-item">
          <span>楼宇信息</span>
        </el-menu-item>
        <el-menu-item v-if="this.judgeIdentity()!==0" index="/roomInfo" class="sub-menu-item">
          <span>房间信息</span>
        </el-menu-item>
      </el-sub-menu>
      <el-sub-menu v-if="this.judgeIdentity()!==0" index="4" class="sub-menu">
        <template #title>
          <el-icon class="menu-icon"><Message /></el-icon>
          <span>信息管理</span>
        </template>
        <el-menu-item v-if="this.judgeIdentity()===2" index="/noticeInfo" class="sub-menu-item">
          <span>公告信息</span>
        </el-menu-item>
        <el-menu-item v-if="this.judgeIdentity()!==0" index="/repairInfo" class="sub-menu-item">
          <span>报修信息</span>
        </el-menu-item>
      </el-sub-menu>
      <el-sub-menu v-if="this.judgeIdentity()!==0" index="5" class="sub-menu">
        <template #title>
          <el-icon class="menu-icon"><PieChart /></el-icon>
          <span>申请管理</span>
        </template>
        <el-menu-item v-if="this.judgeIdentity()!==0" index="/adjustRoomInfo" class="sub-menu-item">
          <span>调宿申请</span>
        </el-menu-item>
      </el-sub-menu>
      <el-menu-item v-if="this.judgeIdentity()!==0" index="/visitorInfo" class="menu-item">
        <el-icon class="menu-icon"><UserFilled /></el-icon>
        <span>访客管理</span>
      </el-menu-item>
      <el-menu-item v-if="this.judgeIdentity()===0" index="/myRoomInfo" class="menu-item">
        <el-icon class="menu-icon"><School /></el-icon>
        <span>我的宿舍</span>
      </el-menu-item>
      <el-menu-item v-if="this.judgeIdentity()===0" index="/applyChangeRoom" class="menu-item">
        <el-icon class="menu-icon"><TakeawayBox /></el-icon>
        <span>申请调宿</span>
      </el-menu-item>
      <el-menu-item v-if="this.judgeIdentity()===0" index="/applyRepairInfo" class="menu-item">
        <el-icon class="menu-icon"><SetUp /></el-icon>
        <span>报修申请</span>
      </el-menu-item>
      <el-menu-item index="/selfInfo" class="menu-item">
        <el-icon class="menu-icon"><Setting /></el-icon>
        <span>个人信息</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script>
import request from "@/utils/request";
import {ElMessage} from "element-plus";

export default {
  name: "Aside",
  data() {
    return {
      user: {},
      identity: '',
      path: this.$route.path
    }
  },
  created() {
    this.init()
  },
  methods: {
    init() {
      request.get("/main/loadIdentity").then((res) => {
        if (res.code !== "0") {
          ElMessage({
            message: '用户会话过期',
            type: 'error',
          });
          sessionStorage.clear()
          request.get("/main/signOut");

        }
        window.sessionStorage.setItem("identity", JSON.stringify(res.data));
        this.identity = res.data
      });
      request.get("/main/loadUserInfo").then((result) => {
        if (result.code !== "0") {
          ElMessage({
            message: '用户会话过期',
            type: 'error',
          });
          request.get("/main/signOut");
          sessionStorage.clear()
          this.$router.replace({path: "/login"});
        }
        window.sessionStorage.setItem("user", JSON.stringify(result.data));
        this.user = result.data
      });
    },
    judgeIdentity() {
      if (this.identity === 'stu') {
        return 0
      } else if (this.identity === 'dormManager') {
        return 1
      } else
        return 2
    }
  },
}
</script>

<style scoped>
.aside-container {
  width: 200px;
  height: 100vh;
  background-color: var(--card-background);
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.08);
  display: flex;
  flex-direction: column;
  position: relative;
  z-index: 10;
}

.logo-section {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 20px;
  border-bottom: 1px solid var(--border-color);
  background: linear-gradient(135deg, var(--primary-color), #40a9ff);
  color: white;
}

.logo-icon {
  margin-right: 10px;
}

.logo-text {
  font-size: 16px;
  font-weight: 600;
}

.main-menu {
  flex: 1;
  border-right: none;
  background-color: transparent;
}

.menu-item {
  height: 50px;
  line-height: 50px;
  margin: 5px 10px;
  border-radius: 8px;
  transition: var(--transition);
}

.menu-item:hover {
  background-color: rgba(24, 144, 255, 0.1);
}

.menu-item.is-active {
  background-color: rgba(24, 144, 255, 0.2);
  font-weight: 500;
}

.sub-menu {
  margin: 5px 10px;
  border-radius: 8px;
  overflow: hidden;
  background-color: transparent;
}

.sub-menu .el-sub-menu__title {
  height: 50px;
  line-height: 50px;
  transition: var(--transition);
  border-radius: 8px;
}

.sub-menu .el-sub-menu__title:hover {
  background-color: rgba(24, 144, 255, 0.1);
}

.sub-menu-item {
  height: 45px;
  line-height: 45px;
  padding-left: 55px !important;
  transition: var(--transition);
}

.sub-menu-item:hover {
  background-color: rgba(24, 144, 255, 0.1);
}

.menu-icon {
  font-size: 18px;
  margin-right: 10px;
  color: var(--text-secondary);
  transition: var(--transition);
}

.menu-item:hover .menu-icon,
.menu-item.is-active .menu-icon,
.sub-menu .el-sub-menu__title:hover .menu-icon {
  color: var(--primary-color);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .aside-container {
    width: 100%;
    height: auto;
    flex-direction: row;
    flex-wrap: wrap;
  }
  
  .logo-section {
    width: 100%;
    border-bottom: 1px solid var(--border-color);
  }
  
  .main-menu {
    width: 100%;
    display: flex;
    flex-wrap: wrap;
  }
  
  .menu-item,
  .sub-menu {
    flex: 1;
    min-width: 120px;
    margin: 5px;
  }
  
  .sub-menu-item {
    padding-left: 35px !important;
  }
}
</style>