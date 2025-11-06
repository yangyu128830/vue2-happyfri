<template>
	<div class="profile-container">
		<div class="profile-box">
			<h2 class="profile-title">个人中心</h2>
			
			<!-- 用户基本信息 -->
			<div class="user-info">
				<h3>基本信息</h3>
				<div class="info-item">
					<label>用户名：</label>
					<span>{{ userInfo.username }}</span>
				</div>
				<div class="info-item">
					<label>昵称：</label>
					<span>{{ userInfo.nickname }}</span>
				</div>
				<div class="info-item">
					<label>邮箱：</label>
					<span>{{ userInfo.email }}</span>
				</div>
				<div class="info-item">
					<label>手机号：</label>
					<span>{{ userInfo.phone }}</span>
				</div>
			</div>
			
			<!-- 用户详细信息 -->
			<div class="user-detail">
				<h3>详细信息</h3>
				<div class="info-item">
					<label>真实姓名：</label>
					<span>{{ userDetail.realName || '未设置' }}</span>
				</div>
				<div class="info-item">
					<label>性别：</label>
					<span>{{ userDetail.gender === 1 ? '男' : userDetail.gender === 2 ? '女' : '未知' }}</span>
				</div>
				<div class="info-item">
					<label>生日：</label>
					<span>{{ userDetail.birthday || '未设置' }}</span>
				</div>
				<div class="info-item">
					<label>地址：</label>
					<span>{{ userDetail.address || '未设置' }}</span>
				</div>
			</div>
			
			<!-- 操作按钮 -->
			<div class="action-buttons">
				<button class="edit-btn" @click="showEditModal = true">编辑信息</button>
				<button class="logout-btn" @click="logout">退出登录</button>
			</div>
			
			<!-- 编辑模态框 -->
			<div class="modal" v-if="showEditModal">
				<div class="modal-content">
					<span class="close" @click="showEditModal = false">&times;</span>
					<h3>编辑个人信息</h3>
					<form class="edit-form" @submit.prevent="saveUserInfo">
						<div class="form-group">
							<label>昵称</label>
							<input type="text" v-model="editForm.nickname" placeholder="请输入昵称">
						</div>
						<div class="form-group">
							<label>邮箱</label>
							<input type="email" v-model="editForm.email" placeholder="请输入邮箱">
						</div>
						<div class="form-group">
							<label>手机号</label>
							<input type="tel" v-model="editForm.phone" placeholder="请输入手机号">
						</div>
						<div class="form-group">
							<label>真实姓名</label>
							<input type="text" v-model="editForm.realName" placeholder="请输入真实姓名">
						</div>
						<div class="form-group">
							<label>性别</label>
							<select v-model="editForm.gender">
								<option value="0">未知</option>
								<option value="1">男</option>
								<option value="2">女</option>
							</select>
						</div>
						<div class="form-group">
							<label>生日</label>
							<input type="date" v-model="editForm.birthday">
						</div>
						<div class="form-group">
							<label>地址</label>
							<input type="text" v-model="editForm.address" placeholder="请输入地址">
						</div>
						<button type="submit" class="save-btn">保存</button>
					</form>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
export default {
	name: 'profile',
	data() {
		return {
			showEditModal: false,
			userInfo: {
				username: localStorage.getItem('username') || '',
				nickname: localStorage.getItem('nickname') || '',
				email: '',
				phone: ''
			},
			userDetail: {
				realName: '',
				gender: 0,
				birthday: '',
				address: ''
			},
			editForm: {
				nickname: '',
				email: '',
				phone: '',
				realName: '',
				gender: 0,
				birthday: '',
				address: ''
			}
		}
	},
	mounted() {
		this.loadUserInfo()
		this.loadUserDetail()
	},
	methods: {
		loadUserInfo() {
			const userId = localStorage.getItem('userId')
			if (userId) {
				this.$http.get(`/api/user/${userId}`)
					.then(response => {
						this.userInfo = response.data
					})
					.catch(error => {
						console.error('加载用户信息失败:', error)
					})
			}
		},
		loadUserDetail() {
			const userId = localStorage.getItem('userId')
			if (userId) {
				this.$http.get(`/api/user/info/${userId}`)
					.then(response => {
						if (response.data) {
							this.userDetail = response.data
						}
					})
					.catch(error => {
						console.error('加载用户详细信息失败:', error)
					})
			}
		},
		saveUserInfo() {
			const userId = localStorage.getItem('userId')
			if (userId) {
				// 更新用户基本信息
				this.$http.put(`/api/user/${userId}`, {
					nickname: this.editForm.nickname,
					email: this.editForm.email,
					phone: this.editForm.phone
				})
					.then(() => {
						// 更新用户详细信息
						return this.$http.post('/api/user/info', {
							userId: userId,
							realName: this.editForm.realName,
							gender: this.editForm.gender,
							birthday: this.editForm.birthday,
							address: this.editForm.address
						})
					})
					.then(() => {
						// 重新加载数据
						this.loadUserInfo()
						this.loadUserDetail()
						this.showEditModal = false
						alert('信息更新成功！')
					})
					.catch(error => {
						console.error('保存信息失败:', error)
						alert('保存信息失败！')
					})
			}
		},
		logout() {
			// 清除localStorage
			localStorage.removeItem('token')
			localStorage.removeItem('userId')
			localStorage.removeItem('username')
			localStorage.removeItem('nickname')
			// 跳转到登录页
			this.$router.push('/login')
			alert('已退出登录！')
		}
	}
}
</script>

<style lang="less" scoped>
	.profile-container {
		width: 100%;
		height: calc(100vh - 2.5rem);
		display: flex;
		align-items: center;
		justify-content: center;
		background-color: #f5f5f5;
	}
	
	.profile-box {
		width: 25rem;
		padding: 2rem;
		background-color: white;
		border-radius: 8px;
		box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	}
	
	.profile-title {
		text-align: center;
		margin-bottom: 1.5rem;
		color: #333;
	}
	
	.user-info, .user-detail {
		margin-bottom: 1.5rem;
		padding-bottom: 1rem;
		border-bottom: 1px solid #eee;
	}
	
	.user-info h3, .user-detail h3 {
		margin-bottom: 1rem;
		color: #333;
		font-size: 0.9rem;
	}
	
	.info-item {
		margin-bottom: 0.5rem;
		font-size: 0.8rem;
		color: #666;
	}
	
	.info-item label {
		display: inline-block;
		width: 4rem;
		font-weight: bold;
	}
	
	.action-buttons {
		display: flex;
		justify-content: space-around;
	}
	
	.edit-btn, .logout-btn {
		padding: 0.5rem 1rem;
		border: none;
		border-radius: 4px;
		font-size: 0.8rem;
		cursor: pointer;
		transition: background-color 0.3s;
	}
	
	.edit-btn {
		background-color: #333;
		color: white;
		&:hover {
			background-color: #555;
		}
	}
	
	.logout-btn {
		background-color: #f44336;
		color: white;
		&:hover {
			background-color: #d32f2f;
		}
	}
	
	/* 模态框样式 */
	.modal {
		position: fixed;
		top: 0;
		left: 0;
		width: 100%;
		height: 100%;
		background-color: rgba(0, 0, 0, 0.5);
		display: flex;
		align-items: center;
		justify-content: center;
	}
	
	.modal-content {
		background-color: white;
		padding: 2rem;
		border-radius: 8px;
		width: 25rem;
		position: relative;
	}
	
	.close {
		position: absolute;
		top: 1rem;
		right: 1rem;
		font-size: 1.5rem;
		cursor: pointer;
		color: #666;
	}
	
	.edit-form .form-group {
		margin-bottom: 1rem;
	}
	
	.edit-form label {
		display: block;
		margin-bottom: 0.5rem;
		color: #666;
		font-size: 0.8rem;
	}
	
	.edit-form input, .edit-form select {
		width: 100%;
		height: 2rem;
		padding: 0 0.5rem;
		border: 1px solid #ddd;
		border-radius: 4px;
		font-size: 0.8rem;
	}
	
	.save-btn {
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
</style>