import { http, unwrap } from './http'

export interface Project {
  id: number
  projectCode: string
  name: string
  description?: string
  status: string
  ownerId?: number
  startDate?: string
  endDate?: string
}

export interface ProjectPayload {
  projectCode: string
  name: string
  description?: string
  status: string
  ownerId?: number
  startDate?: string
  endDate?: string
}

export function listProjects() {
  return unwrap<Project[]>(http.get('/projects'))
}

export function createProject(payload: ProjectPayload) {
  return unwrap<Project>(http.post('/projects', payload))
}

export function updateProject(id: number, payload: ProjectPayload) {
  return unwrap<Project>(http.put(`/projects/${id}`, payload))
}

export function deleteProject(id: number) {
  return unwrap<void>(http.delete(`/projects/${id}`))
}
