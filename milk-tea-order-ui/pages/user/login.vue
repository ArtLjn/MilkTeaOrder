<template>
	<view class="container">
		<view class="login-box">
			<image class="logo" src="/static/logo.png" mode="aspectFit"></image>
			<view class="title">欢迎登录</view>
			
			<view class="input-group">
				<view class="input-item">
					<text class="label">手机号</text>
					<input 
						type="number" 
						v-model="loginForm.phone" 
						placeholder="请输入手机号"
						maxlength="11"
					/>
				</view>
				<view class="input-item">
					<text class="label">密码</text>
					<input 
						:type="showPassword ? 'text' : 'password'" 
						v-model="loginForm.password" 
						placeholder="请输入密码"
					/>
					<text class="eye-icon" @tap="togglePasswordVisibility">
						<text class="iconfont" :class="showPassword ? 'icon-eye' : 'icon-eye-close'"></text>
					</text>
				</view>
			</view>
			
			<view class="action-links">
				<text class="link" @tap="goToRegister">注册账号</text>
				<text class="link" @tap="goToForgotPassword">忘记密码</text>
			</view>
			
			<button class="login-btn" @tap="handleLogin">登录</button>
			
			<view class="agreement">
				登录即代表同意
				<text class="link" @tap="showAgreement('user')">《用户协议》</text>
				和
				<text class="link" @tap="showAgreement('privacy')">《隐私政策》</text>
			</view>
		</view>
	</view>
</template>

<script>

  export default {
		data() {
			return {
				loginForm:{
					"phone":"12345678901",
					"password":"123456"
				},
				showPassword: false
			}
		},
		methods: {
			// 切换密码显示/隐藏
			togglePasswordVisibility() {
				this.showPassword = !this.showPassword;
			},
			
			// 跳转到注册页面
			goToRegister() {
				uni.navigateTo({
					url: '/pages/user/register'
				});
			},
			
			// 跳转到忘记密码页面
			goToForgotPassword() {
				uni.navigateTo({
					url: '/pages/user/forgot-password'
				});
			},
			
			// 登录
			handleLogin() {
				uni.request({
					url: '/api/user/login',
					method: 'POST',
					data: this.loginForm,
					success: (res) => {
						if (res.data.code === 200) {
							uni.setStorageSync('user', res.data.data);
							uni.showToast({
								title: '登录成功',
								icon: 'success'
							});
							uni.switchTab({
								url: '/pages/index/index'
							});
						} else {
							uni.showToast({
								title: res.data.msg,
								icon:'none'
							});
						}
					}
				})
			},
			
			// 显示协议
			showAgreement(type) {
				uni.showToast({
					title: type === 'user' ? '用户协议' : '隐私政策',
					icon: 'none'
				});
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #fff;
		padding: 40rpx;
	}
	
	.login-box {
		padding-top: 60rpx;
	}
	
	.logo {
		width: 160rpx;
		height: 160rpx;
		margin: 0 auto 40rpx;
		display: block;
	}
	
	.title {
		font-size: 40rpx;
		font-weight: bold;
		color: #333;
		text-align: center;
		margin-bottom: 60rpx;
	}
	
	.input-group {
		margin-bottom: 40rpx;
	}
	
	.input-item {
		display: flex;
		align-items: center;
		padding: 20rpx 0;
		border-bottom: 1rpx solid #eee;
		margin-bottom: 30rpx;
	}
	
	.label {
		width: 120rpx;
		font-size: 28rpx;
		color: #333;
	}
	
	input {
		flex: 1;
		font-size: 28rpx;
	}
	
	.eye-icon {
		padding: 0 20rpx;
	}
	
	.eye-icon .iconfont {
		font-size: 40rpx;
		color: #999;
	}
	
	.action-links {
		display: flex;
		justify-content: space-between;
		margin-bottom: 40rpx;
	}
	
	.login-btn {
		width: 100%;
		height: 80rpx;
		line-height: 80rpx;
		background-color: #FF6B81;
		color: #fff;
		font-size: 32rpx;
		border-radius: 40rpx;
		margin: 40rpx 0;
	}
	
	.agreement {
		text-align: center;
		font-size: 24rpx;
		color: #999;
	}
	
	.link {
		color: #FF6B81;
	}
</style> 