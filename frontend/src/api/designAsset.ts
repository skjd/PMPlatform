import { http, unwrap } from './http'

export interface DesignAsset {
  id: number
  projectId: number
  taskId?: number
  assetName: string
  assetType: string
  contentType?: string
  externalLink?: string
  localFilePath?: string
  version?: string
  description?: string
}

export type DesignAssetPayload = Omit<DesignAsset, 'id'>

export function listDesignAssets(projectId?: number) {
  return unwrap<DesignAsset[]>(http.get('/design-assets', { params: { projectId } }))
}

export function createDesignAsset(payload: DesignAssetPayload) {
  return unwrap<DesignAsset>(http.post('/design-assets', payload))
}

export function updateDesignAsset(id: number, payload: DesignAssetPayload) {
  return unwrap<DesignAsset>(http.put(`/design-assets/${id}`, payload))
}

export function deleteDesignAsset(id: number) {
  return unwrap<void>(http.delete(`/design-assets/${id}`))
}
