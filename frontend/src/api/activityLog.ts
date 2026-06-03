import { http, unwrap } from './http'

export interface ActivityLog {
  id: number
  projectId?: number
  taskId?: number
  objectType?: string
  objectId?: number
  action?: string
  oldValue?: string
  newValue?: string
  operatorId?: number
  createdAt: string
}

export function listActivityLogs(projectId?: number) {
  return unwrap<ActivityLog[]>(http.get('/activity-logs', { params: { projectId } }))
}
