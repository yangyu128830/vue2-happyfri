<template>
	<div>
    	<!-- 顶部菜单 -->
    	<header class="top-menu">
    		<div class="menu-container">
    			<router-link to="/" class="menu-item">首页</router-link>
    			<router-link to="/login" class="menu-item">登录</router-link>
    			<router-link to="/register" class="menu-item">注册</router-link>
    			<router-link to="/profile" class="menu-item">个人中心</router-link>
    		</div>
    	</header>
    	<router-view></router-view>
    </div>
</template>

<script>
  	export default {
    
  	}
</script>

<style lang="less">
  	.top-menu {
  		height: 2.5rem;
  		background-color: #333;
  		color: white;
  		display: flex;
  		align-items: center;
  		justify-content: center;
  		box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
  	}
  	.menu-container {
  		width: 80%;
  		display: flex;
  		justify-content: space-around;
  	}
  	.menu-item {
  		color: white;
  		text-decoration: none;
  		font-size: 0.8rem;
  		padding: 0.5rem 1rem;
  		border-radius: 4px;
  		transition: background-color 0.3s;
  		&:hover {
  			background-color: #555;
  		}
  	}
</style>
