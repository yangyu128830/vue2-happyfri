<template>
  <div class="register-container">
    <div class="register-box">
      <h2 class="title">注册</h2>
      <div class="form-group">
        <input type="text" v-model="username" placeholder="请输入用户名" class="input" />
      </div>
      <div class="form-group">
        <input type="password" v-model="password" placeholder="请输入密码" class="input" />
      </div>
      <div class="form-group">
        <input type="password" v-model="confirmPassword" placeholder="请确认密码" class="input" />
      </div>
      <div class="form-group">
        <div class="code-wrap">
          <input type="text" v-model="code" placeholder="请输入验证码" class="input code-input" />
          <div class="code-img" @click="refreshCode">{{ verificationCode }}</div>
        </div>
      </div>
      <div class="form-group">
        <button @click="register" class="btn register-btn">注册</button>
      </div>
      <div class="link-group">
        <span>已有账号？</span>
        <a @click="goToLogin" class="login-link">立即登录</a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'register',
  data() {
    return {
      username: '',
      password: '',
      confirmPassword: '',
      code: '',
      verificationCode: ''
    }
  },
  created() {
    this.refreshCode()
  },
  methods: {
    refreshCode() {
      // 生成随机验证码
      const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'
      let code = ''
      for (let i = 0; i < 4; i++) {
        code += chars.charAt(Math.floor(Math.random() * chars.length))
      }
      this.verificationCode = code
    },
    register() {
      if (!this.username || !this.password || !this.confirmPassword || !this.code) {
        alert('请填写完整信息')
        return
      }
      if (this.password !== this.confirmPassword) {
        alert('两次输入的密码不一致')
        return
      }
      if (this.code.toLowerCase() !== this.verificationCode.toLowerCase()) {
        alert('验证码错误')
        this.refreshCode()
        return
      }
      // 调用注册接口
      this.$http('POST', '/api/register', {
        username: this.username,
        password: this.password
      }).then(res => {
        if (res.code === 200) {
          alert('注册成功，请登录')
          this.$router.push('/login')
        } else {
          alert(res.message)
          this.refreshCode()
        }
      }).catch(err => {
        console.error('注册失败', err)
        alert('注册失败，请稍后重试')
      })
    },
    goToLogin() {
      this.$router.push('/login')
    }
  }
}
</script>

<style lang="less" scoped>
.register-container {
  width: 100%;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  justify-content: center;
  align-items: center;
}

.register-box {
  background: #fff;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 400px;
}

.title {
  text-align: center;
  color: #333;
  margin-bottom: 30px;
  font-size: 24px;
  font-weight: 600;
}

.form-group {
  margin-bottom: 20px;
}

.input {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  transition: border-color 0.3s;
  &:focus {
    outline: none;
    border-color: #667eea;
  }
}

.code-wrap {
  display: flex;
  gap: 10px;
}

.code-input {
  flex: 1;
}

.code-img {
  width: 120px;
  height: 44px;
  background: #f0f0f0;
  border: 1px solid #ddd;
  border-radius: 4px;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  color: #667eea;
  cursor: pointer;
  user-select: none;
  transition: all 0.3s;
  &:hover {
    background: #e0e0e0;
  }
}

.btn {
  width: 100%;
  padding: 12px;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: background-color 0.3s;
}

.register-btn {
  background: #667eea;
  color: #fff;
  &:hover {
    background: #5568d3;
  }
}

.link-group {
  text-align: center;
  margin-top: 20px;
  color: #666;
  font-size: 14px;
}

.login-link {
  color: #667eea;
  text-decoration: none;
  margin-left: 5px;
  &:hover {
    text-decoration: underline;
  }
}
</style>