<template>
  <div class="menu-wrapper">
    <template v-if="hasOneShowingChild(item.children, item) && (!onlyOneChild.children || onlyOneChild.noShowingChildren) && !item.alwaysShow">
      <router-link v-if="onlyOneChild.meta" :to="resolvePath(onlyOneChild.path)">
        <el-menu-item :index="resolvePath(onlyOneChild.path)">
          <i v-if="onlyOneChild.meta.icon" :class="onlyOneChild.meta.icon"></i>
          <span slot="title">{{ onlyOneChild.meta.title }}</span>
        </el-menu-item>
      </router-link>
    </template>

    <el-submenu v-else :index="resolvePath(item.path)" popper-append-to-body>
      <template slot="title">
        <i v-if="item.meta && item.meta.icon" :class="item.meta.icon"></i>
        <span slot="title">{{ item.meta.title }}</span>
      </template>
      <sidebar-item
        v-for="child in item.children"
        :key="child.path"
        :is-collapse="isCollapse"
        :item="child"
        :base-path="resolvePath(child.path)"
        class="nest-menu"
      />
    </el-submenu>
  </div>
</template>

<script>
export default {
  name: 'SidebarItem',
  props: {
    item: {
      type: Object,
      required: true
    },
    isCollapse: {
      type: Boolean,
      default: false
    },
    basePath: {
      type: String,
      default: ''
    }
  },
  data() {
    this.onlyOneChild = null
    return {}
  },
  methods: {
    hasOneShowingChild(children = [], parent) {
      if (!children) {
        children = []
      }
      const showingChildren = children.filter(item => {
        if (item.hidden) {
          return false
        } else {
          // Temp set(will be used if only has one showing child)
          this.onlyOneChild = item
          return true
        }
      })

      // When there is only one child router, the child router is displayed by default
      if (showingChildren.length === 1) {
        return true
      }

      // Show parent if there are no child router to display
      if (showingChildren.length === 0) {
        this.onlyOneChild = { ...parent, path: '', noShowingChildren: true }
        return true
      }

      return false
    },
    resolvePath(routePath) {
      if (this.isAbsolutePath(routePath)) {
        return routePath
      }
      return this.normalizePath(this.basePath + '/' + routePath)
    },
    isAbsolutePath(path) {
      return /^(https?:|mailto:|tel:)/.test(path)
    },
    normalizePath(path) {
      // 将多个斜杠替换为单个斜杠
      return path.replace(/\/+/g, '/')
    }
  }
}
</script>

<style lang="scss" scoped>
.menu-wrapper {
  .el-menu-item {
    &:hover {
      background-color: #263445 !important;
    }
  }
}

.nest-menu .el-menu-item {
  min-width: 180px !important;
  background-color: #1f2d3d !important;

  &:hover {
    background-color: #001528 !important;
  }
}
</style> 