<template>
	<view class="container">
		<view class="forgot-box">
			<view class="title">重置密码</view>
			
			<view class="input-group">
				<view class="input-item">
					<text class="label">手机号</text>
					<input 
						type="number" 
						v-model="phone" 
						placeholder="请输入手机号"
						maxlength="11"
					/>
				</view>
				<view class="input-item">
					<text class="label">新密码</text>
					<input 
						:type="showPassword ? 'text' : 'password'" 
						v-model="password" 
						placeholder="请输入新密码"
					/>
					<text class="eye-icon" @tap="togglePasswordVisibility">
						<text class="iconfont" :class="showPassword ? 'icon-eye' : 'icon-eye-close'"></text>
					</text>
				</view>
				<view class="input-item">
					<text class="label">确认密码</text>
					<input 
						:type="showConfirmPassword ? 'text' : 'password'" 
						v-model="confirmPassword" 
						placeholder="请再次输入新密码"
					/>
					<text class="eye-icon" @tap="toggleConfirmPasswordVisibility">
						<text class="iconfont" :class="showConfirmPassword ? 'icon-eye' : 'icon-eye-close'"></text>
					</text>
				</view>
			</view>
			
			<button class="submit-btn" @tap="resetPassword">确认重置</button>
			
			<view class="login-link">
				<text class="link" @tap="goToLogin">返回登录</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				phone: '',
				password: '',
				confirmPassword: '',
				showPassword: false,
				showConfirmPassword: false
			}
		},
		methods: {
			// 切换密码显示/隐藏
			togglePasswordVisibility() {
				this.showPassword = !this.showPassword;
			},
			
			// 切换确认密码显示/隐藏
			toggleConfirmPasswordVisibility() {
				this.showConfirmPassword = !this.showConfirmPassword;
			},
			
			// 跳转到登录页面
			goToLogin() {
				uni.navigateBack();
			},
			
			// 重置密码
			resetPassword() {
				// 表单验证
				if (!this.phone) {
					uni.showToast({
						title: '请输入手机号',
						icon: 'none'
					});
					return;
				}
				if (!/^1[3-9]\d{9}$/.test(this.phone)) {
					uni.showToast({
						title: '手机号格式不正确',
						icon: 'none'
					});
					return;
				}
				if (!this.password) {
					uni.showToast({
						title: '请输入新密码',
						icon: 'none'
					});
					return;
				}
				if (this.password.length < 6) {
					uni.showToast({
						title: '密码长度不能少于6位',
						icon: 'none'
					});
					return;
				}
				if (!this.confirmPassword) {
					uni.showToast({
						title: '请确认新密码',
						icon: 'none'
					});
					return;
				}
				if (this.password !== this.confirmPassword) {
					uni.showToast({
						title: '两次输入的密码不一致',
						icon: 'none'
					});
					return;
				}
				
				// 这里应该调用实际的重置密码接口
				uni.showLoading({
					title: '重置中...'
				});
				
				// 模拟重置成功
				setTimeout(() => {
					uni.hideLoading();
					uni.showToast({
						title: '密码重置成功',
						icon: 'success',
						success: () => {
							setTimeout(() => {
								uni.navigateBack();
							}, 1500);
						}
					});
				}, 1000);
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
	
	.forgot-box {
		padding-top: 60rpx;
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
		width: 160rpx;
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
	
	.submit-btn {
		width: 100%;
		height: 80rpx;
		line-height: 80rpx;
		background-color: #FF6B81;
		color: #fff;
		font-size: 32rpx;
		border-radius: 40rpx;
		margin: 40rpx 0;
	}
	
	.login-link {
		text-align: center;
		font-size: 28rpx;
		color: #666;
	}
	
	.link {
		color: #FF6B81;
	}
</style> 