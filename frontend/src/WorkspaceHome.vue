<script setup>
import { computed } from 'vue'

const props = defineProps({
  account: {
    type: String,
    required: true,
  },
})

defineEmits(['logout'])

const accountInitial = computed(() => Array.from(props.account)[0])
</script>

<template>
  <div class="workspace">
    <header class="workspace-bar">
      <div class="workspace-bar-inner">
        <div class="brand workspace-brand">
          <span class="brand-mark" aria-hidden="true">
            <span></span>
            <span></span>
            <span></span>
            <span></span>
          </span>
          <span>栖山工作台</span>
        </div>

        <div class="workspace-account">
          <div class="account-profile">
            <span class="account-avatar" aria-hidden="true">{{ accountInitial }}</span>
            <span class="account-name" :title="account">{{ account }}</span>
          </div>
          <button class="logout-button" type="button" @click="$emit('logout')">退出登录</button>
        </div>
      </div>
    </header>

    <main class="workspace-main" aria-labelledby="workspace-heading">
      <div class="workspace-banner">
        <h1 id="workspace-heading" tabindex="-1">工作台首页</h1>
        <p>欢迎回来，{{ account }}。</p>
      </div>

      <section aria-labelledby="session-heading">
        <h2 id="session-heading">账号与会话</h2>
        <dl class="session-summary">
          <div class="session-card">
            <dt>当前账号</dt>
            <dd class="session-account">{{ account }}</dd>
          </div>
          <div class="session-card">
            <dt>会话状态</dt>
            <dd class="session-status"><span aria-hidden="true"></span>已登录</dd>
          </div>
          <div class="session-card">
            <dt>登录方式</dt>
            <dd>前端演示</dd>
          </div>
        </dl>
      </section>
    </main>
  </div>
</template>

<style scoped>
.workspace {
  --workspace-accent: #3557c7;
  --workspace-border: #dce2ed;
  --workspace-muted: #59677f;

  min-block-size: 100vh;
  min-block-size: 100svh;
}

.workspace-bar {
  border-block-end: 1px solid var(--workspace-border);
  background: #fff;
}

.workspace-bar-inner,
.workspace-main {
  inline-size: min(100% - 48px, 1080px);
  margin-inline: auto;
}

.workspace-bar-inner,
.workspace-account,
.account-profile {
  display: flex;
  align-items: center;
}

.workspace-bar-inner {
  justify-content: space-between;
  gap: 16px;
  min-block-size: 68px;
  padding-block: 10px;
}

.workspace-brand {
  flex: none;
  margin: 0;
}

.workspace-account,
.account-profile {
  min-inline-size: 0;
}

.workspace-account {
  gap: 16px;
}

.account-profile {
  gap: 8px;
  font-size: 14px;
}

.account-avatar {
  display: grid;
  flex: none;
  place-items: center;
  inline-size: 30px;
  block-size: 30px;
  border-radius: 50%;
  background: #edf1ff;
  color: #284398;
  font-weight: 650;
}

.account-name {
  overflow: hidden;
  max-inline-size: 180px;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.logout-button {
  min-block-size: 44px;
  padding: 0 14px;
  border: 1px solid #cdd6e6;
  border-radius: 8px;
  background: #fff;
  color: #25334c;
  font-size: 14px;
  font-weight: 600;
  white-space: nowrap;
}

.logout-button:hover {
  background: #f0f4fd;
  color: #263e93;
}

.logout-button:focus-visible,
.workspace-banner h1:focus-visible {
  outline: 2px solid var(--workspace-accent);
  outline-offset: 3px;
}

.workspace-main {
  padding-block: 38px 54px;
}

.workspace-banner {
  position: relative;
  isolation: isolate;
  overflow: hidden;
  min-block-size: 162px;
  margin-block-end: 34px;
  padding: 32px;
  border: 1px solid #dce4fc;
  border-radius: 16px;
  background: linear-gradient(112deg, #f2f5ff, #e9efff);
}

.workspace-banner::before {
  position: absolute;
  z-index: -1;
  inset: 0;
  background-image:
    linear-gradient(#bdc9ed 1px, transparent 1px),
    linear-gradient(90deg, #bdc9ed 1px, transparent 1px);
  background-size: 24px 24px;
  mask-image: radial-gradient(ellipse 300px 155px at 91% 36%, #000a, transparent);
  content: "";
}

.workspace-banner h1 {
  inline-size: fit-content;
  margin: 0 0 10px;
  font-size: clamp(26px, 3vw, 34px);
  line-height: 1.25;
}

.workspace-banner p {
  margin: 0;
  color: var(--workspace-muted);
  overflow-wrap: anywhere;
}

.workspace-main h2 {
  margin: 0 0 14px;
  font-size: 18px;
  line-height: 1.5;
}

.session-summary {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
  margin: 0;
}

.session-card {
  min-inline-size: 0;
  padding: 20px;
  border: 1px solid var(--workspace-border);
  border-radius: 12px;
  background: #fff;
  box-shadow: 0 3px 8px #1d315d08;
}

.session-card dt {
  margin-block-end: 9px;
  color: var(--workspace-muted);
  font-size: 14px;
}

.session-card dd {
  margin: 0;
  font-weight: 650;
  line-height: 1.5;
}

.session-account {
  overflow-wrap: anywhere;
}

.session-status {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #176545;
}

.session-status span {
  inline-size: 7px;
  block-size: 7px;
  border-radius: 50%;
  background: #228052;
}

@media (max-width: 560px) {
  .workspace-bar-inner,
  .workspace-main {
    inline-size: calc(100% - 32px);
  }

  .workspace-account {
    gap: 10px;
  }

  .account-name {
    display: none;
  }

  .workspace-main {
    padding-block: 24px 40px;
  }

  .workspace-banner {
    min-block-size: auto;
    margin-block-end: 24px;
    padding: 24px 20px;
  }

  .session-summary {
    grid-template-columns: minmax(0, 1fr);
    gap: 10px;
  }

  .session-card {
    padding: 16px;
  }
}
</style>
