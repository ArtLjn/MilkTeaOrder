<template>
	<view class="container">
		<view class="form-container">
			<view class="input-group">
				<text class="label">手机号</text>
				<input type="number" v-model="form.phone" placeholder="请输入手机号" maxlength="11" />
			</view>
			
			<view class="input-group">
				<text class="label">密码</text>
				<input type="password" v-model="form.password" placeholder="请输入密码" password />
			</view>
			
			<view class="input-group">
				<text class="label">确认密码</text>
				<input type="password" v-model="form.confirmPassword" placeholder="请再次输入密码" password />
			</view>
			
			<button class="submit-btn" @click="handleRegister">注册</button>
			
			<view class="links">
				<text @click="goToLogin">已有账号？去登录</text>
				<text @click="goToForgotPassword">忘记密码？</text>
			</view>
		</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			form: {
				phone: '12345678901',
				password: '123456',
				confirmPassword: '123456'
			}
		}
	},
	methods: {
		async handleRegister() {
			uni.request({
				url: '/api/user/register',
				method: 'POST',
				data: this.form,
				success: (res) => {
					if (res.data.code === 200) {
						uni.showToast({
							title: '注册成功',
							icon: 'success'
						});
						uni.navigateTo({
							url: '/pages/user/login'
						});
					} else {
						uni.showToast({
							title: res.data.msg,
							icon:'none'
						});
					}
				},
			})
		},
		goToLogin() {
			uni.navigateBack();
		},
		goToForgotPassword() {
			uni.navigateTo({
				url: '/pages/user/forgot-password'
			});
		}
	}
}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding: 40rpx;
	}
	
	.form-container {
		background-color: #fff;
		border-radius: 12rpx;
		padding: 40rpx;
		margin-top: 40rpx;
	}
	
	.input-group {
		margin-bottom: 30rpx;
	}
	
	.label {
		font-size: 28rpx;
		color: #333;
		margin-bottom: 10rpx;
		display: block;
	}
	
	input {
		width: 100%;
		height: 80rpx;
		border: 1rpx solid #ddd;
		border-radius: 8rpx;
		padding: 0 20rpx;
		font-size: 28rpx;
		background-color: #f8f8f8;
	}
	
	.submit-btn {
		width: 100%;
		height: 80rpx;
		background-color: #FF6B81;
		color: #fff;
		border-radius: 8rpx;
		font-size: 32rpx;
		margin-top: 40rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}
	
	.links {
		display: flex;
		justify-content: space-between;
		margin-top: 30rpx;
	}
	
	.links text {
		font-size: 24rpx;
		color: #666;
	}
</style> 