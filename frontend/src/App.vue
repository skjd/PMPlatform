<template>
  <el-container class="app-shell">
    <el-aside width="220px" class="sidebar">
      <div class="brand">PMPlatform</div>
      <el-menu router :default-active="$route.path" class="menu">
        <el-menu-item index="/">
          <span>Home</span>
        </el-menu-item>
        <el-menu-item index="/projects">
          <span>Projects</span>
        </el-menu-item>
        <el-menu-item index="/tasks">
          <span>Tasks</span>
        </el-menu-item>
        <el-menu-item index="/files">
          <span>Files</span>
        </el-menu-item>
        <el-menu-item index="/design-assets">
          <span>Design Assets</span>
        </el-menu-item>
        <el-menu-item index="/activity">
          <span>Activity</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">Focused project management for AI-assisted teams</el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>