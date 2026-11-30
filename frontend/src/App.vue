<script setup>
import { computed, onMounted, onUnmounted, ref, watch } from 'vue'
import AuthForm from './AuthForm.vue'
import WorkspaceHome from './WorkspaceHome.vue'

const registerHash = '#/register'
const loginHash = '#/login'
const homeHash = '#/home'
const demoAccountKey = 'qishan-demo-account'

function readDemoAccount() {
  try {
    return window.sessionStorage.getItem(demoAccountKey) ?? ''
  } catch {
    return ''
  }
}

const demoAccount = ref(readDemoAccount())
const currentHash = ref(window.location.hash)
const registering = computed(() => currentHash.value === registerHash)
const heading = ref(null)
const pageTitle = computed(() => {
  if (demoAccount.value) return '首页'
  return registering.value ? '注册' : '登录'
})

function syncPage() {
  const requestedHash = window.location.hash
  let nextHash = requestedHash
  if (demoAccount.value) {
    nextHash = homeHash
  } else if (requestedHash === homeHash) {
    nextHash = loginHash
  }

  currentHash.value = nextHash
  if (requestedHash !== nextHash) window.location.replace(nextHash)
}

function setDemoAccount(account) {
  demoAccount.value = account
  try {
    if (account) {
      window.sessionStorage.setItem(demoAccountKey, account)
    } else {
      window.sessionStorage.removeItem(demoAccountKey)
    }
  } catch {
    // The demo can still use in-memory state when storage is unavailable.
  }
  syncPage()
}

syncPage()
onMounted(() => window.addEventListener('hashchange', syncPage))
onUnmounted(() => window.removeEventListener('hashchange', syncPage))

watch(pageTitle, (title, previousTitle) => {
  document.title = `${title} · 栖山工作台`
  if (!previousTitle) return

  const pageHeading = demoAccount.value ? document.getElementById('workspace-heading') : heading.value
  pageHeading?.focus()
}, { immediate: true, flush: 'post' })
</script>

<template>
  <WorkspaceHome v-if="demoAccount" :account="demoAccount" @logout="setDemoAccount('')" />

  <main v-else class="login-page">
    <div class="login-layout">
      <div class="brand">
        <span class="brand-mark" aria-hidden="true">
          <span></span>
          <span></span>
          <span></span>
          <span></span>
        </span>
        <span>栖山工作台</span>
      </div>

      <section class="auth-panel" aria-labelledby="auth-heading">
        <h1 id="auth-heading" ref="heading" tabindex="-1">{{ pageTitle }}</h1>
        <AuthForm :key="pageTitle" :registering="registering" @login="setDemoAccount" />
        <p v-if="registering" class="form-navigation">
          已有账号？<a :href="loginHash">返回登录</a>
        </p>
        <p v-else class="form-navigation">
          还没有账号？<a :href="registerHash">立即注册</a>
        </p>
      </section>

      <p v-if="!registering" class="page-status">
        演示登录：填写任意账号和密码即可进入首页。
      </p>
    </div>
  </main>
</template>

<style>
:root {
  color-scheme: light;
  font-family: "Inter", "PingFang SC", "Microsoft YaHei", system-ui, sans-serif;
  background: #f5f7fb;
  color: #182235;
}

* {
  box-sizing: border-box;
}

body {
  margin: 0;
}

button,
input {
  font: inherit;
}

button {
  cursor: pointer;
}

.login-page {
  position: relative;
  display: grid;
  place-items: center;
  min-height: 100vh;
  min-height: 100svh;
  padding: 32px 20px;
}

.login-page::before {
  position: absolute;
  inset: 0;
  background-image:
    linear-gradient(#c7d2e6 1px, transparent 1px),
    linear-gradient(90deg, #c7d2e6 1px, transparent 1px);
  background-position: center;
  background-size: 32px 32px;
  content: "";
  mask-image: radial-gradient(ellipse 430px 370px at center, #0006, transparent);
  pointer-events: none;
}

.login-layout {
  position: relative;
  inline-size: min(100%, 400px);
}

.brand {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  margin-block-end: 24px;
  font-size: 16px;
  font-weight: 650;
}

.brand-mark {
  display: grid;
  grid-template-columns: repeat(2, 7px);
  grid-auto-rows: 7px;
  place-content: center;
  gap: 3px;
  inline-size: 34px;
  block-size: 34px;
  border-radius: 9px;
  background: #223674;
}

.brand-mark span {
  border-radius: 2px;
  background: #f5f7ff;
}

.brand-mark span:nth-child(2) {
  background: #8da5fa;
}

.auth-panel {
  padding: 32px;
  border: 1px solid #dce2ed;
  border-radius: 16px;
  background: #fff;
  box-shadow: 0 14px 36px #1d315d0d, 0 2px 6px #1d315d08;
}

.auth-panel h1 {
  margin: 0 0 26px;
  font-size: 26px;
  font-weight: 700;
  line-height: 1.25;
}

.auth-form,
.field {
  display: grid;
}

.auth-form {
  gap: 18px;
}

.field {
  gap: 8px;
}

.field label {
  font-size: 14px;
  font-weight: 600;
  line-height: 20px;
}

.field input {
  --input-focus: #3557c7;

  inline-size: 100%;
  min-inline-size: 0;
  min-block-size: 46px;
  padding: 10px 12px;
  border: 1px solid #cdd6e6;
  border-radius: 8px;
  background: #fff;
  color: inherit;
  font-size: 16px;
}

.field input::placeholder {
  color: #69758b;
  font-size: 14px;
  opacity: 1;
}

.field input[aria-invalid="true"] {
  --input-focus: #a32d32;

  border-color: var(--input-focus);
}

.field input:focus {
  border-color: var(--input-focus);
  outline: 2px solid var(--input-focus);
  outline-offset: 1px;
}

.password-control {
  position: relative;
}

.password-control input {
  padding-inline-end: 60px;
}

.password-control input::-ms-reveal {
  display: none;
}

.visibility-button {
  position: absolute;
  inset: 1px 1px 1px auto;
  min-inline-size: 48px;
  padding-inline: 6px;
  border: 0;
  border-radius: 6px;
  background: transparent;
  color: #43536f;
  font-size: 13px;
  font-weight: 600;
}

.visibility-button:hover {
  background: #eef2fa;
  color: #263e93;
}

.form-actions {
  margin-block-start: 6px;
}

.submit-button {
  inline-size: 100%;
  min-block-size: 46px;
  padding: 10px 14px;
  border: 0;
  border-radius: 8px;
  background: #3557c7;
  color: #fff;
  font-size: 15px;
  font-weight: 650;
}

.submit-button:hover:not(:disabled) {
  background: #2949b4;
}

.submit-button:disabled {
  cursor: wait;
  opacity: 0.7;
}

.visibility-button:focus-visible,
.submit-button:focus-visible {
  outline: 2px solid #3557c7;
  outline-offset: 2px;
}

.field-error,
.submit-feedback,
.page-status {
  font-size: 13px;
  line-height: 1.5;
}

.field-error,
.submit-feedback {
  margin: 0;
}

.field-error {
  color: #a32d32;
}

.submit-feedback:not(:empty) {
  margin-block-start: 12px;
  padding: 10px 12px;
  border: 1px solid #d8e2fc;
  border-radius: 8px;
  background: #f1f5ff;
  color: #314878;
}

.page-status {
  margin: 18px 0 0;
  color: #626f85;
  text-align: center;
}

.form-navigation {
  margin: 20px 0 0;
  color: #626f85;
  font-size: 14px;
  line-height: 1.5;
  text-align: center;
}

.form-navigation a {
  color: #3557c7;
  font-weight: 600;
  text-underline-offset: 3px;
}

@media (max-width: 420px) {
  .auth-panel {
    padding: 26px 22px;
  }
}
</style>
