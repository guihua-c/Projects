<template>
  <div class="layout-container">
    <!--    侧边功能栏-->
    <div class="aside-wrapper">
      <Aside/>
    </div>
    <div class="main-wrapper">
      <!--      头部-->
      <div class="header-wrapper">
        <Header/>
      </div>
      <div class="content-wrapper">
        <!--        内容区域-->
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </div>
    </div>
  </div>
</template>

<script>
import Header from "@/components/Header";
import Aside from "@/components/Aside";

export default {
  name: "layout",
  components: {
    Header,
    Aside,
  },
}
</script>

<style scoped>
.layout-container {
  display: flex;
  width: 100vw;
  height: 100vh;
  overflow: hidden;
}

.aside-wrapper {
  width: 200px;
  height: 100vh;
  flex-shrink: 0;
  overflow-y: auto;
}

.main-wrapper {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 100vh;
  overflow: hidden;
}

.header-wrapper {
  height: 60px;
  flex-shrink: 0;
}

.content-wrapper {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background-color: var(--background-color);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .layout-container {
    flex-direction: column;
  }
  
  .aside-wrapper {
    width: 100%;
    height: auto;
  }
  
  .main-wrapper {
    height: calc(100vh - 60px);
  }
  
  .content-wrapper {
    padding: 10px;
  }
}
</style>