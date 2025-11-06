<template>
	<div class="login-container">
		<div class="login-box">
			<h2 class="login-title">登录</h2>
			<form class="login-form" @submit.prevent="login">
				<div class="form-group">
					<label for="username">用户名</label>
					<input type="text" id="username" v-model="loginForm.username" placeholder="请输入用户名" required>
				</div>
				<div class="form-group">
					<label for="password">密码</label>
					<input type="password" id="password" v-model="loginForm.password" placeholder="请输入密码" required>
				</div>
				<button type="submit" class="login-btn">登录</button>
			</form>
			<div class="register-link">
				<span>还没有账号？</span>
				<router-link to="/register">立即注册</router-link>
			</div>
		</div>
	</div>
</template>

<script>
export default {
	name: 'login',
	data() {
		return {
			loginForm: {
				username: '',
				password: ''
			}
		}
	},
	methods: {
		login() {
			this.$http.post('/api/auth/login', this.loginForm)
				.then(response => {
					// 保存token和用户信息到localStorage
					localStorage.setItem('token', response.data.token)
					localStorage.setItem('userId', response.data.userId)
					localStorage.setItem('username', response.data.username)
					localStorage.setItem('nickname', response.data.nickname)
					// 跳转到首页
					this.$router.push('/')
					alert('登录成功！')
				})
				.catch(error => {
					console.error('登录失败:', error)
					alert('登录失败，请检查用户名和密码！')
				})
		}
	}
}
</script>

<style lang="less" scoped>
	.login-container {
		width: 100%;
		height: calc(100vh - 2.5rem);
		display: flex;
		align-items: center;
		justify-content: center;
		background-color: #f5f5f5;
	}
	
	.login-box {
		width: 20rem;
		padding: 2rem;
		background-color: white;
		border-radius: 8px;
		box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	}
	
	.login-title {
		text-align: center;
		margin-bottom: 1.5rem;
		color: #333;
	}
	
	.form-group {
		margin-bottom: 1rem;
	}
	
	.form-group label {
		display: block;
		margin-bottom: 0.5rem;
		color: #666;
		font-size: 0.8rem;
	}
	
	.form-group input {
		width: 100%;
		height: 2rem;
		padding: 0 0.5rem;
		border: 1px solid #ddd;
		border-radius: 4px;
		font-size: 0.8rem;
	}
	
	.login-btn {
		width: 100%;
		height: 2rem;
		background-color: #333;
		color: white;
		border: none;
		border-radius: 4px;
		font-size: 0.8rem;
		cursor: pointer;
		transition: background-color 0.3s;
		&:hover {
			background-color: #555;
		}
	}
	
	.register-link {
		text-align: center;
		margin-top: 1rem;
		font-size: 0.7rem;
		color: #666;
	}
	
	.register-link a {
		color: #333;
		text-decoration: none;
		font-weight: bold;
	}
</style>