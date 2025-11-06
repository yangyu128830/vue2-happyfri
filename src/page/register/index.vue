<template>
	<div class="register-container">
		<div class="register-box">
			<h2 class="register-title">注册</h2>
			<form class="register-form" @submit.prevent="register">
				<div class="form-group">
					<label for="username">用户名</label>
					<input type="text" id="username" v-model="registerForm.username" placeholder="请输入用户名" required>
				</div>
				<div class="form-group">
					<label for="password">密码</label>
					<input type="password" id="password" v-model="registerForm.password" placeholder="请输入密码" required>
				</div>
				<div class="form-group">
					<label for="nickname">昵称</label>
					<input type="text" id="nickname" v-model="registerForm.nickname" placeholder="请输入昵称">
				</div>
				<div class="form-group">
					<label for="email">邮箱</label>
					<input type="email" id="email" v-model="registerForm.email" placeholder="请输入邮箱">
				</div>
				<div class="form-group">
					<label for="phone">手机号</label>
					<input type="tel" id="phone" v-model="registerForm.phone" placeholder="请输入手机号">
				</div>
				<button type="submit" class="register-btn">注册</button>
			</form>
			<div class="login-link">
				<span>已有账号？</span>
				<router-link to="/login">立即登录</router-link>
			</div>
		</div>
	</div>
</template>

<script>
export default {
	name: 'register',
	data() {
		return {
			registerForm: {
				username: '',
				password: '',
				nickname: '',
				email: '',
				phone: ''
			}
		}
	},
	methods: {
		register() {
			this.$http.post('/api/auth/register', this.registerForm)
				.then(response => {
					alert('注册成功！请登录')
					this.$router.push('/login')
				})
				.catch(error => {
					console.error('注册失败:', error)
					alert('注册失败：' + (error.response.data || '未知错误'))
				})
		}
	}
}
</script>

<style lang="less" scoped>
	.register-container {
		width: 100%;
		height: calc(100vh - 2.5rem);
		display: flex;
		align-items: center;
		justify-content: center;
		background-color: #f5f5f5;
	}
	
	.register-box {
		width: 20rem;
		padding: 2rem;
		background-color: white;
		border-radius: 8px;
		box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	}
	
	.register-title {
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
	
	.register-btn {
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
	
	.login-link {
		text-align: center;
		margin-top: 1rem;
		font-size: 0.7rem;
		color: #666;
	}
	
	.login-link a {
		color: #333;
		text-decoration: none;
		font-weight: bold;
	}
</style>