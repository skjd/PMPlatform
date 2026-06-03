<script setup lang="ts">
import { onMounted, ref } from 'vue'

import { listActivityLogs, type ActivityLog } from '../../api/activityLog'

const loading = ref(false)
const projectIdFilter = ref<number | undefined>()
const logs = ref<ActivityLog[]>([])

async function loadLogs() {
  loading.value = true
  try {
    logs.value = await listActivityLogs(projectIdFilter.value)
  } finally {
    loading.value = false
  }
}

onMounted(loadLogs)
</script>

<template>
  <section class="page">
    <div class="page-toolbar">
      <h1>Activity</h1>
      <div class="toolbar-actions">
        <el-input-number v-model="projectIdFilter" :min="1" controls-position="right" placeholder="Project ID" />
        <el-button @click="loadLogs">Search</el-button>
      </div>
    </div>

    <el-table v-loading="loading" :data="logs" border>
      <el-table-column prop="createdAt" label="Created At" min-width="180" />
      <el-table-column prop="projectId" label="Project ID" width="120" />
      <el-table-column prop="taskId" label="Task ID" width="120" />
      <el-table-column prop="objectType" label="Object Type" width="140" />
      <el-table-column prop="objectId" label="Object ID" width="120" />
      <el-table-column prop="action" label="Action" width="160" />
      <el-table-column prop="operatorId" label="Operator ID" width="130" />
      <el-table-column prop="oldValue" label="Old Value" min-width="180" />
      <el-table-column prop="newValue" label="New Value" min-width="180" />
    </el-table>
  </section>
</template>