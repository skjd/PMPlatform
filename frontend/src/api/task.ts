import { http, unwrap } from './http'

export const taskStatuses = ['TODO', 'IN_PROGRESS', 'BLOCKED', 'WAIT_VERIFY', 'DONE', 'CANCELED'] as const
export const taskTypes = ['HARDWARE', 'FIRMWARE', 'SOFTWARE', 'TEST', 'DOCUMENT', 'PRODUCTION', 'OTHER'] as const
export const taskPriorities = ['LOW', 'MEDIUM', 'HIGH', 'URGENT'] as const

export type TaskStatus = (typeof taskStatuses)[number]
export type TaskType = (typeof taskTypes)[number]
export type TaskPriority = (typeof taskPriorities)[number]

export interface Task {
  id: number
  projectId: number
  parentTaskId?: number
  title: string
  description?: string
  taskType: TaskType
  status: TaskStatus
  priority: TaskPriority
  assigneeId?: number
  reporterId?: number
  dueDate?: string
}

export interface TaskPayload {
  projectId: number
  parentTaskId?: number
  title: string
  description?: string
  taskType: TaskType
  status: TaskStatus
  priority: TaskPriority
  assigneeId?: number
  reporterId?: number
  dueDate?: string
}

export function listTasks(projectId?: number) {
  return unwrap<Task[]>(http.get('/tasks', { params: { projectId } }))
}

export function createTask(payload: TaskPayload) {
  return unwrap<Task>(http.post('/tasks', payload))
}

export function updateTask(id: number, payload: TaskPayload) {
  return unwrap<Task>(http.put(`/tasks/${id}`, payload))
}

export function deleteTask(id: number) {
  return unwrap<void>(http.delete(`/tasks/${id}`))
}
