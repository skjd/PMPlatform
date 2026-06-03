<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import {
  createDesignAsset,
  deleteDesignAsset,
  listDesignAssets,
  type DesignAsset,
  type DesignAssetPayload,
  updateDesignAsset,
} from '../../api/designAsset'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const projectIdFilter = ref<number | undefined>()
const assets = ref<DesignAsset[]>([])

const form = reactive<DesignAssetPayload>({
  projectId: 1,
  taskId: undefined,
  assetName: '',
  assetType: '',
  contentType: '',
  externalLink: '',
  localFilePath: '',
  version: '',
  description: '',
})

function resetForm() {
  editingId.value = null
  form.projectId = projectIdFilter.value || 1
  form.taskId = undefined
  form.assetName = ''
  form.assetType = ''
  form.contentType = ''
  form.externalLink = ''
  form.localFilePath = ''
  form.version = ''
  form.description = ''
}

async function loadAssets() {
  loading.value = true
  try {
    assets.value = await listDesignAssets(projectIdFilter.value)
  } finally {
    loading.value = false
  }
}

function openCreateDialog() {
  resetForm()
  dialogVisible.value = true
}

function openEditDialog(asset: DesignAsset) {
  editingId.value = asset.id
  Object.assign(form, asset)
  dialogVisible.value = true
}

async function submitAsset() {
  if (editingId.value) {
    await updateDesignAsset(editingId.value, form)
    ElMessage.success('Design asset updated')
  } else {
    await createDesignAsset(form)
    ElMessage.success('Design asset created')
  }
  dialogVisible.value = false
  await loadAssets()
}

async function removeAsset(asset: DesignAsset) {
  await ElMessageBox.confirm(`Delete design asset ${asset.assetName}?`, 'Delete design asset', { type: 'warning' })
  await deleteDesignAsset(asset.id)
  ElMessage.success('Design asset deleted')
  await loadAssets()
}

onMounted(loadAssets)
</script>

<template>
  <section class="page">
    <div class="page-toolbar">
      <h1>Design Assets</h1>
      <div class="toolbar-actions">
        <el-input-number v-model="projectIdFilter" :min="1" controls-position="right" placeholder="Project ID" />
        <el-button @click="loadAssets">Search</el-button>
        <el-button type="primary" @click="openCreateDialog">New Asset</el-button>
      </div>
    </div>

    <el-table v-loading="loading" :data="assets" border>
      <el-table-column prop="assetName" label="Asset Name" min-width="180" />
      <el-table-column prop="projectId" label="Project ID" width="120" />
      <el-table-column prop="taskId" label="Task ID" width="120" />
      <el-table-column prop="assetType" label="Type" width="130" />
      <el-table-column prop="contentType" label="Content" width="130" />
      <el-table-column prop="version" label="Version" width="120" />
      <el-table-column label="Actions" width="160" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEditDialog(row)">Edit</el-button>
          <el-button size="small" type="danger" @click="removeAsset(row)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingId ? 'Edit Design Asset' : 'New Design Asset'" width="680px">
      <el-form label-width="112px">
        <el-form-item label="Project ID" required>
          <el-input-number v-model="form.projectId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Task ID">
          <el-input-number v-model="form.taskId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Asset Name" required>
          <el-input v-model="form.assetName" />
        </el-form-item>
        <el-form-item label="Asset Type" required>
          <el-input v-model="form.assetType" />
        </el-form-item>
        <el-form-item label="Content Type">
          <el-input v-model="form.contentType" />
        </el-form-item>
        <el-form-item label="External Link">
          <el-input v-model="form.externalLink" />
        </el-form-item>
        <el-form-item label="Local Path">
          <el-input v-model="form.localFilePath" />
        </el-form-item>
        <el-form-item label="Version">
          <el-input v-model="form.version" />
        </el-form-item>
        <el-form-item label="Description">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button type="primary" @click="submitAsset">Save</el-button>
      </template>
    </el-dialog>
  </section>
</template>