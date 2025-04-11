<template>
	<view class="container">
		<view class="form-card">
			<view class="form-item">
				<text class="label">头像</text>
				<view class="avatar-upload" @tap="chooseAvatar">
					<image :src="formData.avatar || '/static/default-avatar.png'" mode="aspectFill"></image>
					<text class="upload-text">点击更换</text>
				</view>
			</view>
			
			<view class="form-item">
				<text class="label">昵称</text>
				<input type="text" v-model="formData.nickname" placeholder="请输入昵称" />
			</view>
			
			<view class="form-item">
				<text class="label">性别</text>
				<view class="gender-select">
					<view 
						class="gender-option" 
						:class="{ active: formData.gender === 1 }"
						@tap="formData.gender = 1"
					>
						<text>男</text>
					</view>
					<view 
						class="gender-option" 
						:class="{ active: formData.gender === 2 }"
						@tap="formData.gender = 2"
					>
						<text>女</text>
					</view>
				</view>
			</view>
			
			<view class="form-item">
				<text class="label">手机号</text>
				<input type="number" v-model="formData.phone" placeholder="请输入手机号" />
			</view>
			
			<button class="submit-btn" @tap="handleSubmit">保存修改</button>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				formData: {
					avatar: '',
					nickname: '',
					phone: '',
					gender: 1,
					id:''
				}
			}
		},
		onLoad() {
			this.getUserInfo()
		},
		methods: {
			getUserInfo() {
				const user = uni.getStorageSync('user')
				if (user) {
					this.formData = {
						avatar: user.avatar || '',
						nickname: user.nickname || '',
						phone: user.phone || '',
						gender: user.gender || 1,
						id: user.id
					}
				}
			},
			async chooseAvatar() {
				try {
					const res = await uni.chooseImage({
						count: 1,
						sizeType: ['compressed'],
						sourceType: ['album', 'camera']
					});
					
					if (!res || !res.tempFilePaths || !res.tempFilePaths.length) {
						uni.showToast({
							title: '选择图片失败',
							icon: 'none'
						})
						return
					}
					
					// 上传图片
					const uploadRes = await uni.uploadFile({
						url: '/api/files/upload',
						filePath: res.tempFilePaths[0],
						name: 'file'
					})
					
					if (uploadRes.statusCode === 200) {
						const data = JSON.parse(uploadRes.data)
						if (data.code === 200) {
							this.formData.avatar = data.data.fileDownloadUri
						} else {
							throw new Error(data.message)
						}
					} else {
						throw new Error('上传失败')
					}
				} catch (error) {
					uni.showToast({
						title: error.message || '上传失败',
						icon: 'none'
					})
				}
			},
			async handleSubmit() {
				if (!this.formData.nickname) {
					uni.showToast({
						title: '请输入昵称',
						icon: 'none'
					})
					return
				}
				
				if (!this.formData.phone) {
					uni.showToast({
						title: '请输入手机号',
						icon: 'none'
					})
					return
				}
				
				this.formData.id = uni.getStorageSync('user').id

				try {
					const response = await uni.request({
						url: '/api/user/update',
						method: 'PUT',
						data: this.formData
					})
					
					if (response.statusCode === 200 && response.data.code === 200) {
						// 更新本地存储的用户信息
						const user = uni.getStorageSync('user')
						uni.setStorageSync('user', {
							...user,
							...this.formData
						})
						
						uni.showToast({
							title: '修改成功',
							icon: 'success'
						})
						
						// 返回上一页
						setTimeout(() => {
							uni.navigateBack()
						}, 1500)
					} else {
						throw new Error(response.data.message || '修改失败')
					}
				} catch (error) {
					uni.showToast({
						title: error.message || '修改失败',
						icon: 'none'
					})
				}
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding: 20rpx;
	}
	
	.form-card {
		background-color: #fff;
		border-radius: 12rpx;
		padding: 30rpx;
	}
	
	.form-item {
		margin-bottom: 30rpx;
	}
	
	.label {
		font-size: 28rpx;
		color: #333;
		margin-bottom: 20rpx;
		display: block;
	}
	
	.avatar-upload {
		width: 160rpx;
		height: 160rpx;
		position: relative;
	}
	
	.avatar-upload image {
		width: 100%;
		height: 100%;
		border-radius: 50%;
	}
	
	.upload-text {
		position: absolute;
		bottom: 0;
		left: 0;
		right: 0;
		background-color: rgba(0, 0, 0, 0.5);
		color: #fff;
		font-size: 24rpx;
		text-align: center;
		padding: 10rpx 0;
		border-bottom-left-radius: 80rpx;
		border-bottom-right-radius: 80rpx;
	}
	
	input {
		height: 80rpx;
		background-color: #f5f5f5;
		border-radius: 8rpx;
		padding: 0 20rpx;
		font-size: 28rpx;
	}
	
	.submit-btn {
		margin-top: 60rpx;
		background-color: #FF6B81;
		color: #fff;
		border: none;
		height: 88rpx;
		line-height: 88rpx;
		border-radius: 44rpx;
		font-size: 32rpx;
	}
	
	.submit-btn:active {
		opacity: 0.8;
	}
	
	.gender-select {
		display: flex;
		gap: 20rpx;
	}
	
	.gender-option {
		flex: 1;
		height: 80rpx;
		background-color: #f5f5f5;
		border-radius: 8rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 28rpx;
		color: #666;
	}
	
	.gender-option.active {
		background-color: #FF6B81;
		color: #fff;
	}
</style> 