<template>
    <div :class="{'has-logo':showLogo}" :style="{ backgroundColor: getMenuBackground() }">
        <logo v-if="showLogo" :collapse="isCollapse" />
        <el-scrollbar :class="settings.sideTheme" wrap-class="scrollbar-wrapper">
            <el-menu
                :default-active="activeMenu"
                :collapse="isCollapse"
                :background-color="getMenuBackground()"
                :text-color="getMenuTextColor()"
                :unique-opened="true"
                :active-text-color="settings.theme"
                :collapse-transition="false"
                mode="vertical"
            >
                <sidebar-item
                    v-for="(route, index) in sidebarRouters"
                    :key="route.path  + index"
                    :item="route"
                    :base-path="route.path"
                />
            </el-menu>
        </el-scrollbar>
    </div>
</template>

<script>
import { mapGetters, mapState } from "vuex";
import Logo from "./Logo";
import SidebarItem from "./SidebarItem";
import variables from "@/assets/styles/variables.scss";

export default {
    components: { SidebarItem, Logo },
    computed: {
        ...mapState(["settings"]),
        ...mapGetters(["sidebarRouters", "sidebar"]),
        activeMenu() {
            const route = this.$route;
            const { meta, path } = route;
            // if set path, the sidebar will highlight the path you set
            if (meta.activeMenu) {
                return meta.activeMenu;
            }
            return path;
        },
        showLogo() {
            return this.$store.state.settings.sidebarLogo;
        },
        variables() {
            return variables;
        },
        isCollapse() {
            return !this.sidebar.opened;
        }
    },
    methods: {
        getMenuBackground() {
            const theme = this.settings.sideTheme;
            if (theme === 'theme-dark') {
                return this.variables.menuBackground;
            } else if (theme === 'theme-light') {
                return this.variables.menuLightBackground;
            } else if (theme === 'theme-blue') {
                return this.variables.menuBlueBackground;
            }
            return this.variables.menuBackground;
        },
        getMenuTextColor() {
            const theme = this.settings.sideTheme;
            if (theme === 'theme-dark') {
                return this.variables.menuColor;
            } else if (theme === 'theme-light') {
                return this.variables.menuLightColor;
            } else if (theme === 'theme-blue') {
                return this.variables.menuBlueColor;
            }
            return this.variables.menuColor;
        }
    }
};
</script>
