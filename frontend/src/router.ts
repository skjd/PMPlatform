import { createRouter, createWebHistory } from 'vue-router'

import HomeView from './views/HomeView.vue'
import ProjectList from './views/project/ProjectList.vue'
import TaskList from './views/task/TaskList.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: HomeView },
    { path: '/projects', component: ProjectList },
    { path: '/tasks', component: TaskList },
  ],
})

export default router
