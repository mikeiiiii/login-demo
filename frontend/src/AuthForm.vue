<script setup>
import { computed, nextTick, ref } from 'vue'

const form = ref(null)
const account = ref('')
const password = ref('')
const passwordVisible = ref(false)
const submitted = ref(false)
const submitMessage = ref('')

const accountInvalid = computed(() => submitted.value && !account.value.trim())
const passwordInvalid = computed(() => submitted.value && !password.value)

async function submitForm() {
  submitted.value = true
  submitMessage.value = ''

  if (accountInvalid.value || passwordInvalid.value) {
    await nextTick()
    form.value?.querySelector('input[aria-invalid="true"]')?.focus()
    return
  }

  submitMessage.value = '登录表单校验通过。'
}
</script>

<template>
  <form ref="form" class="auth-form" novalidate @submit.prevent="submitForm" @input="submitMessage = ''">
    <div class="field">
      <label for="account">账号</label>
      <input
        id="account"
        v-model="account"
        name="username"
        type="text"
        autocomplete="username"
        autocapitalize="none"
        spellcheck="false"
        placeholder="请输入账号"
        required
        :aria-invalid="accountInvalid || undefined"
        :aria-describedby="accountInvalid ? 'account-error' : undefined"
      >
      <p v-if="accountInvalid" id="account-error" class="field-error">请输入账号。</p>
    </div>

    <div class="field">
      <label for="password">密码</label>
      <div class="password-control">
        <input
          id="password"
          v-model="password"
          name="password"
          :type="passwordVisible ? 'text' : 'password'"
          autocomplete="current-password"
          autocapitalize="none"
          spellcheck="false"
          placeholder="请输入密码"
          required
          :aria-invalid="passwordInvalid || undefined"
          :aria-describedby="passwordInvalid ? 'password-error' : undefined"
        >
        <button
          class="visibility-button"
          type="button"
          aria-controls="password"
          :aria-label="passwordVisible ? '隐藏密码' : '显示密码'"
          @click="passwordVisible = !passwordVisible"
        >
          {{ passwordVisible ? '隐藏' : '显示' }}
        </button>
      </div>
      <p v-if="passwordInvalid" id="password-error" class="field-error">请输入密码。</p>
    </div>

    <div class="form-actions">
      <button class="submit-button" type="submit">登录</button>
      <p class="submit-feedback" role="status">{{ submitMessage }}</p>
    </div>
  </form>
</template>
