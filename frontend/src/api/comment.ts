import { http, unwrap } from './http'

export interface TaskComment {
  id: number
  taskId: number
  projectId: number
  authorId: number
  content: string
  createdAt: string
}

export function listTaskComments(taskId: number) {
  return unwrap<TaskComment[]>(http.get(`/tasks/${taskId}/comments`))
}

export function createTaskComment(taskId: number, content: string) {
  return unwrap<TaskComment>(http.post(`/tasks/${taskId}/comments`, { authorId: 1, content }))
}

export function deleteTaskComment(commentId: number) {
  return unwrap<void>(http.delete(`/task-comments/${commentId}`))
}
