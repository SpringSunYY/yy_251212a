<template>
  <div id="app">
    <router-view />
    <theme-picker />
    <global-audio-player />
  </div>
</template>

<script>
import ThemePicker from "@/components/ThemePicker";
import GlobalAudioPlayer from "@/components/GlobalAudioPlayer";

export default {
  name: "App",
  components: { ThemePicker, GlobalAudioPlayer },
  metaInfo() {
    return {
      title: this.$store.state.settings.dynamicTitle && this.$store.state.settings.title,
      titleTemplate: title => {
        return title ? `${title} - ${process.env.VUE_APP_TITLE}` : process.env.VUE_APP_TITLE
      }
    }
  }
};
</script>
<style scoped>
#app .theme-picker {
  display: none;
}
</style>
