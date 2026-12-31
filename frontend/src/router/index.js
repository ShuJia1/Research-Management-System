import { createRouter, createWebHistory } from 'vue-router'

import Dashboard from '../views/Dashboard.vue'
import Dataset from '../views/Dataset.vue'
import Experiment from '../views/Experiment.vue'
import Metric from '../views/Metric.vue'
import Layout from '../components/Layout.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        component: Dashboard
      },
      {
        path: 'datasets',
        component: Dataset
      },
      {
        path: 'experiments',
        component: Experiment
      },
      {
        path: 'metrics',
        component: Metric
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
