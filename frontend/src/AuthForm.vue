<script setup>
import { computed, nextTick, ref } from 'vue'

const props = defineProps({
  registering: Boolean,
})
const emit = defineEmits(['login'])

const form = ref(null)
const account = ref('')
const password = ref('')
const confirmation = ref('')
const passwordVisible = ref(false)
const submitted = ref(false)
const submitMessage = ref('')

const accountInvalid = computed(() => submitted.value && !account.value.trim())
const passwordInvalid = computed(() => submitted.value && !password.value)
const confirmationError = computed(() => {
  if (!props.registering || !submitted.value) return ''
  if (!confirmation.value) return '请再次输入密码。'
  if (confirmation.value !== password.value) return '两次输入的密码不一致。'
  return ''
})
const action = computed(() => props.registering ? '注册' : '登录')

async function submitForm() {
  submitted.value = true
  submitMessage.value = ''

  if (accountInvalid.value || passwordInvalid.value || confirmationError.value) {
    await nextTick()
    form.value?.querySelector('input[aria-invalid="true"]')?.focus()
    return
  }

  if (props.registering) {
    submitMessage.value = '表单校验通过。注册服务尚未接入。'
  } else {
    emit('login', account.value.trim())
  }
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
          :autocomplete="registering ? 'new-password' : 'current-password'"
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

    <div v-if="registering" class="field">
      <label for="password-confirmation">确认密码</label>
      <input
        id="password-confirmation"
        v-model="confirmation"
        name="password-confirmation"
        type="password"
        autocomplete="new-password"
        placeholder="请再次输入密码"
        required
        :aria-invalid="Boolean(confirmationError) || undefined"
        :aria-describedby="confirmationError ? 'confirmation-error' : undefined"
      >
      <p v-if="confirmationError" id="confirmation-error" class="field-error">{{ confirmationError }}</p>
    </div>

    <div class="form-actions">
      <button class="submit-button" type="submit">{{ action }}</button>
      <p class="submit-feedback" role="status">{{ submitMessage }}</p>
    </div>
  </form>
</template>
