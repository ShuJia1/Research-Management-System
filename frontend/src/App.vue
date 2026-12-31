
<script setup>
import { ref } from 'vue'

const projectName = ref('科研实验管理系统')
const count = ref(0)

function addCount() {
  count.value++
}
</script>

<template>
  <router-view />
</template>

<style scoped>
* {
  box-sizing: border-box;
}

html,
body,
#app {
  margin: 0;
  padding: 0;
  width: 100%;
  height: 100%;
  font-family: Arial, sans-serif;
}
body {
  overflow: hidden;
}
</style>
