<template>
  <div class="header-container">
    <div class="header-left">
      <Clock class="clock-component"/>
    </div>
    <div class="header-right">
      <el-dropdown trigger="click" class="user-dropdown">
        <div class="user-info">
          <div class="user-avatar">
            <el-icon size="24px"><Avatar /></el-icon>
          </div>
          <div class="user-details">
            <div class="user-name">{{ userName }}</div>
            <div class="user-role">{{ userRole }}</div>
          </div>
          <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu class="dropdown-menu">
            <el-dropdown-item @click="selfInfoManage" class="dropdown-item">
              <el-icon class="item-icon"><Setting /></el-icon>
              <span>个人信息</span>
            </el-dropdown-item>
            <el-dropdown-item @click="SignOut" class="dropdown-item">
              <el-icon class="item-icon"><SwitchButton /></el-icon>
              <span>退出登录</span>
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
import request from "@/utils/request";
import Clock from "@/components/Clock";

const {ElMessage} = require("element-plus");

export default {
  name: "Header",
  components: {
    Clock
  },
  data() {
    return {
      userName: '用户',
      userRole: '学生'
    }
  },
  created() {
    this.loadUserInfo();
  },
  methods: {
    loadUserInfo() {
      const userStr = sessionStorage.getItem('user');
      if (userStr) {
        const user = JSON.parse(userStr);
        this.userName = user.name || '用户';
      }
      
      const identityStr = sessionStorage.getItem('identity');
      if (identityStr) {
        const identity = JSON.parse(identityStr);
        switch (identity) {
          case 'stu':
            this.userRole = '学生';
            break;
          case 'dormManager':
            this.userRole = '宿管员';
            break;
          case 'admin':
            this.userRole = '管理员';
            break;
          default:
            this.userRole = '用户';
        }
      }
    },
    SignOut() {
      sessionStorage.clear();
      request.get("/main/signOut");
      ElMessage({
        message: '用户退出登录',
        type: 'success',
      });
      this.$router.replace({path: '/login'});
    },
    selfInfoManage() {
      this.$router.push("/selfInfo");
    }
  },
}
</script>

<style scoped>
.header-container {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  background-color: var(--card-background);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  position: relative;
  z-index: 5;
}

.header-left {
  display: flex;
  align-items: center;
}

.clock-component {
  font-size: 18px;
  color: var(--text-secondary);
}

.header-right {
  display: flex;
  align-items: center;
}

.user-dropdown {
  cursor: pointer;
}

.user-info {
  display: flex;
  align-items: center;
  padding: 8px 12px;
  border-radius: 20px;
  transition: var(--transition);
}

.user-info:hover {
  background-color: rgba(24, 144, 255, 0.1);
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background: linear-gradient(135deg, var(--primary-color), #40a9ff);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  margin-right: 12px;
}

.user-details {
  margin-right: 8px;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
}

.user-role {
  font-size: 12px;
  color: var(--text-light);
}

.dropdown-icon {
  font-size: 14px;
  color: var(--text-secondary);
  transition: var(--transition);
}

.user-info:hover .dropdown-icon {
  color: var(--primary-color);
  transform: rotate(180deg);
}

.dropdown-menu {
  border-radius: 8px;
  box-shadow: var(--shadow-hover);
  border: none;
  padding: 8px 0;
}

.dropdown-item {
  display: flex;
  align-items: center;
  padding: 10px 20px;
  transition: var(--transition);
}

.dropdown-item:hover {
  background-color: rgba(24, 144, 255, 0.1);
}

.item-icon {
  margin-right: 10px;
  font-size: 16px;
  color: var(--text-secondary);
}

.dropdown-item:hover .item-icon {
  color: var(--primary-color);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header-container {
    padding: 0 10px;
  }
  
  .user-details {
    display: none;
  }
  
  .user-avatar {
    margin-right: 0;
  }
}
</style>