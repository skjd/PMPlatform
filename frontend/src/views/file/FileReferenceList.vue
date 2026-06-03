<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import {
  createFileReference,
  deleteFileReference,
  listFileReferences,
  type FileReference,
  type FileReferencePayload,
  updateFileReference,
} from '../../api/fileReference'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const projectIdFilter = ref<number | undefined>()
const files = ref<FileReference[]>([])

const form = reactive<FileReferencePayload>({
  projectId: 1,
  taskId: undefined,
  fileName: '',
  fileType: '',
  filePath: '',
  version: '',
  description: '',
})

function resetForm() {
  editingId.value = null
  form.projectId = projectIdFilter.value || 1
  form.taskId = undefined
  form.fileName = ''
  form.fileType = ''
  form.filePath = ''
  form.version = ''
  form.description = ''
}

async function loadFiles() {
  loading.value = true
  try {
    files.value = await listFileReferences(projectIdFilter.value)
  } finally {
    loading.value = false
  }
}

function openCreateDialog() {
  resetForm()
  dialogVisible.value = true
}

function openEditDialog(file: FileReference) {
  editingId.value = file.id
  Object.assign(form, file)
  dialogVisible.value = true
}

async function submitFile() {
  if (editingId.value) {
    await updateFileReference(editingId.value, form)
    ElMessage.success('File reference updated')
  } else {
    await createFileReference(form)
    ElMessage.success('File reference created')
  }
  dialogVisible.value = false
  await loadFiles()
}

async function removeFile(file: FileReference) {
  await ElMessageBox.confirm(`Delete file reference ${file.fileName}?`, 'Delete file reference', { type: 'warning' })
  await deleteFileReference(file.id)
  ElMessage.success('File reference deleted')
  await loadFiles()
}

onMounted(loadFiles)
</script>

<template>
  <section class="page">
    <div class="page-toolbar">
      <h1>File References</h1>
      <div class="toolbar-actions">
        <el-input-number v-model="projectIdFilter" :min="1" controls-position="right" placeholder="Project ID" />
        <el-button @click="loadFiles">Search</el-button>
        <el-button type="primary" @click="openCreateDialog">New File</el-button>
      </div>
    </div>

    <el-table v-loading="loading" :data="files" border>
      <el-table-column prop="fileName" label="File Name" min-width="180" />
      <el-table-column prop="projectId" label="Project ID" width="120" />
      <el-table-column prop="taskId" label="Task ID" width="120" />
      <el-table-column prop="fileType" label="Type" width="120" />
      <el-table-column prop="version" label="Version" width="120" />
      <el-table-column prop="filePath" label="Path" min-width="260" />
      <el-table-column label="Actions" width="160" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEditDialog(row)">Edit</el-button>
          <el-button size="small" type="danger" @click="removeFile(row)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingId ? 'Edit File Reference' : 'New File Reference'" width="640px">
      <el-form label-width="112px">
        <el-form-item label="Project ID" required>
          <el-input-number v-model="form.projectId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Task ID">
          <el-input-number v-model="form.taskId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="File Name" required>
          <el-input v-model="form.fileName" />
        </el-form-item>
        <el-form-item label="Type">
          <el-input v-model="form.fileType" />
        </el-form-item>
        <el-form-item label="Version">
          <el-input v-model="form.version" />
        </el-form-item>
        <el-form-item label="Path" required>
          <el-input v-model="form.filePath" />
        </el-form-item>
        <el-form-item label="Description">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button type="primary" @click="submitFile">Save</el-button>
      </template>
    </el-dialog>
  </section>
</template>