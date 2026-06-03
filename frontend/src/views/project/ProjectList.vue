<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import {
  createProject,
  deleteProject,
  listProjects,
  type Project,
  type ProjectPayload,
  updateProject,
} from '../../api/project'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const projects = ref<Project[]>([])

const form = reactive<ProjectPayload>({
  projectCode: '',
  name: '',
  description: '',
  status: 'planning',
  ownerId: undefined,
  startDate: '',
  endDate: '',
})

function resetForm() {
  editingId.value = null
  form.projectCode = ''
  form.name = ''
  form.description = ''
  form.status = 'planning'
  form.ownerId = undefined
  form.startDate = ''
  form.endDate = ''
}

async function loadProjects() {
  loading.value = true
  try {
    projects.value = await listProjects()
  } finally {
    loading.value = false
  }
}

function openCreateDialog() {
  resetForm()
  dialogVisible.value = true
}

function openEditDialog(project: Project) {
  editingId.value = project.id
  form.projectCode = project.projectCode
  form.name = project.name
  form.description = project.description || ''
  form.status = project.status
  form.ownerId = project.ownerId
  form.startDate = project.startDate || ''
  form.endDate = project.endDate || ''
  dialogVisible.value = true
}

function buildPayload(): ProjectPayload {
  return {
    projectCode: form.projectCode,
    name: form.name,
    description: form.description,
    status: form.status,
    ownerId: form.ownerId,
    startDate: form.startDate || undefined,
    endDate: form.endDate || undefined,
  }
}

async function submitProject() {
  if (editingId.value) {
    await updateProject(editingId.value, buildPayload())
    ElMessage.success('Project updated')
  } else {
    await createProject(buildPayload())
    ElMessage.success('Project created')
  }
  dialogVisible.value = false
  await loadProjects()
}

async function removeProject(project: Project) {
  await ElMessageBox.confirm(`Delete project ${project.name}?`, 'Delete project', {
    type: 'warning',
  })
  await deleteProject(project.id)
  ElMessage.success('Project deleted')
  await loadProjects()
}

onMounted(loadProjects)
</script>

<template>
  <section class="page">
    <div class="page-toolbar">
      <h1>Projects</h1>
      <el-button type="primary" @click="openCreateDialog">New Project</el-button>
    </div>

    <el-table v-loading="loading" :data="projects" border>
      <el-table-column prop="projectCode" label="Code" min-width="140" />
      <el-table-column prop="name" label="Name" min-width="180" />
      <el-table-column prop="status" label="Status" width="120" />
      <el-table-column prop="ownerId" label="Owner ID" width="120" />
      <el-table-column prop="startDate" label="Start Date" width="140" />
      <el-table-column prop="endDate" label="End Date" width="140" />
      <el-table-column label="Actions" width="160" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEditDialog(row)">Edit</el-button>
          <el-button size="small" type="danger" @click="removeProject(row)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingId ? 'Edit Project' : 'New Project'" width="560px">
      <el-form label-width="96px">
        <el-form-item label="Code" required>
          <el-input v-model="form.projectCode" />
        </el-form-item>
        <el-form-item label="Name" required>
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="Status">
          <el-input v-model="form.status" />
        </el-form-item>
        <el-form-item label="Owner ID">
          <el-input-number v-model="form.ownerId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Start Date">
          <el-date-picker v-model="form.startDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="End Date">
          <el-date-picker v-model="form.endDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="Description">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button type="primary" @click="submitProject">Save</el-button>
      </template>
    </el-dialog>
  </section>
</template>