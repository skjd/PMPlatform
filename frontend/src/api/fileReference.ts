import { http, unwrap } from './http'

export interface FileReference {
  id: number
  projectId: number
  taskId?: number
  fileName: string
  fileType?: string
  filePath: string
  version?: string
  description?: string
}

export type FileReferencePayload = Omit<FileReference, 'id'>

export function listFileReferences(projectId?: number) {
  return unwrap<FileReference[]>(http.get('/file-references', { params: { projectId } }))
}

export function createFileReference(payload: FileReferencePayload) {
  return unwrap<FileReference>(http.post('/file-references', payload))
}

export function updateFileReference(id: number, payload: FileReferencePayload) {
  return unwrap<FileReference>(http.put(`/file-references/${id}`, payload))
}

export function deleteFileReference(id: number) {
  return unwrap<void>(http.delete(`/file-references/${id}`))
}
