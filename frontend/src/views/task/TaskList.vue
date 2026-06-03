<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import {
  createTaskComment,
  deleteTaskComment,
  listTaskComments,
  type TaskComment,
} from '../../api/comment'
import {
  createTask,
  deleteTask,
  listTasks,
  taskPriorities,
  taskStatuses,
  taskTypes,
  type Task,
  type TaskPayload,
  type TaskPriority,
  type TaskStatus,
  type TaskType,
  updateTask,
} from '../../api/task'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref<number | null>(null)
const projectIdFilter = ref<number | undefined>()
const tasks = ref<Task[]>([])
const commentDialogVisible = ref(false)
const currentTask = ref<Task | null>(null)
const comments = ref<TaskComment[]>([])
const commentContent = ref('')

const form = reactive<TaskPayload>({
  projectId: 1,
  parentTaskId: undefined,
  title: '',
  description: '',
  taskType: 'OTHER',
  status: 'TODO',
  priority: 'MEDIUM',
  assigneeId: undefined,
  reporterId: undefined,
  dueDate: '',
})

function resetForm() {
  editingId.value = null
  form.projectId = projectIdFilter.value || 1
  form.parentTaskId = undefined
  form.title = ''
  form.description = ''
  form.taskType = 'OTHER'
  form.status = 'TODO'
  form.priority = 'MEDIUM'
  form.assigneeId = undefined
  form.reporterId = undefined
  form.dueDate = ''
}

async function loadTasks() {
  loading.value = true
  try {
    tasks.value = await listTasks(projectIdFilter.value)
  } finally {
    loading.value = false
  }
}

function openCreateDialog() {
  resetForm()
  dialogVisible.value = true
}

function openEditDialog(task: Task) {
  editingId.value = task.id
  form.projectId = task.projectId
  form.parentTaskId = task.parentTaskId
  form.title = task.title
  form.description = task.description || ''
  form.taskType = task.taskType
  form.status = task.status
  form.priority = task.priority
  form.assigneeId = task.assigneeId
  form.reporterId = task.reporterId
  form.dueDate = task.dueDate || ''
  dialogVisible.value = true
}

function buildPayload(): TaskPayload {
  return {
    projectId: form.projectId,
    parentTaskId: form.parentTaskId,
    title: form.title,
    description: form.description,
    taskType: form.taskType,
    status: form.status,
    priority: form.priority,
    assigneeId: form.assigneeId,
    reporterId: form.reporterId,
    dueDate: form.dueDate || undefined,
  }
}

async function submitTask() {
  if (editingId.value) {
    await updateTask(editingId.value, buildPayload())
    ElMessage.success('Task updated')
  } else {
    await createTask(buildPayload())
    ElMessage.success('Task created')
  }
  dialogVisible.value = false
  await loadTasks()
}

async function removeTask(task: Task) {
  await ElMessageBox.confirm(`Delete task ${task.title}?`, 'Delete task', {
    type: 'warning',
  })
  await deleteTask(task.id)
  ElMessage.success('Task deleted')
  await loadTasks()
}

async function openCommentDialog(task: Task) {
  currentTask.value = task
  commentContent.value = ''
  comments.value = await listTaskComments(task.id)
  commentDialogVisible.value = true
}

async function submitComment() {
  if (!currentTask.value || !commentContent.value.trim()) {
    return
  }
  await createTaskComment(currentTask.value.id, commentContent.value.trim())
  ElMessage.success('Comment added')
  commentContent.value = ''
  comments.value = await listTaskComments(currentTask.value.id)
}

async function removeComment(comment: TaskComment) {
  await deleteTaskComment(comment.id)
  ElMessage.success('Comment deleted')
  if (currentTask.value) {
    comments.value = await listTaskComments(currentTask.value.id)
  }
}

onMounted(loadTasks)
</script>

<template>
  <section class="page">
    <div class="page-toolbar">
      <h1>Tasks</h1>
      <div class="toolbar-actions">
        <el-input-number v-model="projectIdFilter" :min="1" controls-position="right" placeholder="Project ID" />
        <el-button @click="loadTasks">Search</el-button>
        <el-button type="primary" @click="openCreateDialog">New Task</el-button>
      </div>
    </div>

    <el-table v-loading="loading" :data="tasks" border>
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="title" label="Title" min-width="180" />
      <el-table-column prop="projectId" label="Project ID" width="120" />
      <el-table-column prop="taskType" label="Type" width="120" />
      <el-table-column prop="status" label="Status" width="140" />
      <el-table-column prop="priority" label="Priority" width="100" />
      <el-table-column prop="assigneeId" label="Assignee ID" width="120" />
      <el-table-column prop="dueDate" label="Due Date" width="140" />
      <el-table-column label="Actions" width="220" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEditDialog(row)">Edit</el-button>
          <el-button size="small" @click="openCommentDialog(row)">Comments</el-button>
          <el-button size="small" type="danger" @click="removeTask(row)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="editingId ? 'Edit Task' : 'New Task'" width="640px">
      <el-form label-width="112px">
        <el-form-item label="Project ID" required>
          <el-input-number v-model="form.projectId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Title" required>
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="Type">
          <el-select v-model="form.taskType">
            <el-option v-for="item in taskTypes" :key="item" :label="item" :value="item as TaskType" />
          </el-select>
        </el-form-item>
        <el-form-item label="Status">
          <el-select v-model="form.status">
            <el-option v-for="item in taskStatuses" :key="item" :label="item" :value="item as TaskStatus" />
          </el-select>
        </el-form-item>
        <el-form-item label="Priority">
          <el-select v-model="form.priority">
            <el-option v-for="item in taskPriorities" :key="item" :label="item" :value="item as TaskPriority" />
          </el-select>
        </el-form-item>
        <el-form-item label="Assignee ID">
          <el-input-number v-model="form.assigneeId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Reporter ID">
          <el-input-number v-model="form.reporterId" :min="1" controls-position="right" />
        </el-form-item>
        <el-form-item label="Due Date">
          <el-date-picker v-model="form.dueDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="Description">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button type="primary" @click="submitTask">Save</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="commentDialogVisible" title="Task Comments" width="680px">
      <div class="comment-title">{{ currentTask?.title }}</div>
      <el-empty v-if="comments.length === 0" description="No comments yet" />
      <div v-else class="comment-list">
        <div v-for="comment in comments" :key="comment.id" class="comment-item">
          <div class="comment-meta">User {{ comment.authorId }} - {{ comment.createdAt }}</div>
          <div class="comment-content">{{ comment.content }}</div>
          <el-button link type="danger" @click="removeComment(comment)">Delete</el-button>
        </div>
      </div>
      <el-input v-model="commentContent" type="textarea" :rows="3" placeholder="Write a comment" />
      <template #footer>
        <el-button @click="commentDialogVisible = false">Close</el-button>
        <el-button type="primary" @click="submitComment">Add Comment</el-button>
      </template>
    </el-dialog>
  </section>
</template>