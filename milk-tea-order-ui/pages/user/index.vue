<template>
	<view class="container">
		<view class="user-info">
			<image class="avatar" src="/static/default-avatar.png" mode="aspectFill"></image>
			<text class="nickname">{{userInfo.nickname || '未登录'}}</text>
		</view>
		
		<view class="menu-list">
			<view class="menu-item" @click="handleLogout">
				<text class="menu-text">退出登录</text>
				<text class="arrow">></text>
			</view>
		</view>
	</view>
</template>

<script>
import { getUserInfo, logout } from '@/api/user'

export default {
	data() {
		return {
			userInfo: {}
		}
	},
	onShow() {
		this.getUserInfo()
	},
	methods: {
		async getUserInfo() {
			try {
				const res = await getUserInfo()
				this.userInfo = res.data
			} catch (error) {
				console.error('获取用户信息失败：', error)
			}
		},
		async handleLogout() {
			uni.showModal({
				title: '提示',
				content: '确定要退出登录吗？',
				success: async (res) => {
					if (res.confirm) {
						try {
							await logout()
							// 清除本地存储的token
							uni.removeStorageSync('token')
							// 跳转到登录页
							uni.reLaunch({
								url: '/pages/login/login'
							})
						} catch (error) {
							console.error('退出登录失败：', error)
						}
					}
				}
			})
		}
	}
}
</script>

<style lang="scss">
.container {
	padding: 20rpx;
	
	.user-info {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 40rpx 0;
		
		.avatar {
			width: 150rpx;
			height: 150rpx;
			border-radius: 75rpx;
			margin-bottom: 20rpx;
		}
		
		.nickname {
			font-size: 32rpx;
			color: #333;
		}
	}
	
	.menu-list {
		margin-top: 40rpx;
		background-color: #fff;
		border-radius: 12rpx;
		
		.menu-item {
			display: flex;
			justify-content: space-between;
			align-items: center;
			padding: 30rpx 20rpx;
			border-bottom: 1rpx solid #eee;
			
			&:last-child {
				border-bottom: none;
			}
			
			.menu-text {
				font-size: 28rpx;
				color: #333;
			}
			
			.arrow {
				color: #999;
				font-size: 28rpx;
			}
		}
	}
}
</style> 