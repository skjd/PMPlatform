import { createRouter, createWebHistory } from 'vue-router'

import HomeView from './views/HomeView.vue'
import FileReferenceList from './views/file/FileReferenceList.vue'
import DesignAssetList from './views/design/DesignAssetList.vue'
import ActivityLogList from './views/activity/ActivityLogList.vue'
import ProjectList from './views/project/ProjectList.vue'
import TaskList from './views/task/TaskList.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: HomeView },
    { path: '/projects', component: ProjectList },
    { path: '/tasks', component: TaskList },
    { path: '/file-references', component: FileReferenceList },
    { path: '/design-assets', component: DesignAssetList },
    { path: '/activity-logs', component: ActivityLogList },
  ],
})

export default router
