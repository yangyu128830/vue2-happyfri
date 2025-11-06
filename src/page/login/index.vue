<template>
  <div class="login-container">
    <div class="login-box">
      <h2 class="title">登录</h2>
      <div class="form-group">
        <input type="text" v-model="username" placeholder="请输入用户名" class="input" />
      </div>
      <div class="form-group">
        <input type="password" v-model="password" placeholder="请输入密码" class="input" />
      </div>
      <div class="form-group">
        <div class="code-wrap">
          <input type="text" v-model="code" placeholder="请输入验证码" class="input code-input" />
          <div class="code-img" @click="refreshCode">{{ verificationCode }}</div>
        </div>
      </div>
      <div class="form-group">
        <button @click="login" class="btn login-btn">登录</button>
      </div>
      <div class="link-group">
        <span>还没有账号？</span>
        <a @click="goToRegister" class="register-link">立即注册</a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'login',
  data() {
    return {
      username: '',
      password: '',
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
    login() {
      if (!this.username || !this.password || !this.code) {
        alert('请填写完整信息')
        return
      }
      if (this.code.toLowerCase() !== this.verificationCode.toLowerCase()) {
        alert('验证码错误')
        this.refreshCode()
        return
      }
      // 调用登录接口
      this.$http('POST', '/api/login', {
        username: this.username,
        password: this.password
      }).then(res => {
        if (res.code === 200) {
          // 保存token到localStorage
          localStorage.setItem('token', res.data.token)
          localStorage.setItem('username', res.data.username)
          // 跳转到首页
          this.$router.push('/')
        } else {
          alert(res.message)
          this.refreshCode()
        }
      }).catch(err => {
        console.error('登录失败', err)
        alert('登录失败，请稍后重试')
      })
    },
    goToRegister() {
      this.$router.push('/register')
    }
  }
}
</script>

<style lang="less" scoped>
.login-container {
  width: 100%;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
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

.login-btn {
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

.register-link {
  color: #667eea;
  text-decoration: none;
  margin-left: 5px;
  &:hover {
    text-decoration: underline;
  }
}
</style>