<template>
	<view class="container">
		<!-- 用户信息卡片 -->
		<view class="user-card">
			<view class="user-info" @tap="goToLogin" v-if="!isLoggedIn">
				<image class="avatar" src="/static/default-avatar.png"></image>
				<text class="login-text">点击登录</text>
			</view>
			<view class="user-info" v-else>
				<image class="avatar" :src="userInfo.avatar || '/static/default-avatar.png'"></image>
				<view class="info-right">
					<text class="nickname">{{userInfo.nickname}}</text>
					<text class="phone">{{userInfo.phone}}</text>
				</view>
			</view>
		</view>
		
		<!-- 订单管理 -->
		<view class="section-card">
			<view class="section-header">
				<text class="section-title">我的订单</text>
				<view class="more" @tap="goToOrders">
					<text>全部订单</text>
					<text class="arrow">></text>
				</view>
			</view>
			<view class="order-types">
				<view class="type-item" v-for="(item, index) in orderTypes" :key="index" @tap="goToOrders(item.status)">
					<image :src="item.icon" mode="aspectFit"></image>
					<text>{{item.name}}</text>
				</view>
			</view>
		</view>
		
		<!-- 功能列表 -->
		<view class="menu-list">
			<view class="menu-item" @tap="goToAddress">
				<view class="menu-item-left">
					<image src="/static/icons/address.png" mode="aspectFit"></image>
					<text>收货地址</text>
				</view>
				<text class="arrow">></text>
			</view>
			<view class="menu-item" @tap="goToFavorites">
				<view class="menu-item-left">
					<image src="/static/icons/favorite.png" mode="aspectFit"></image>
					<text>我的收藏</text>
				</view>
				<text class="arrow">></text>
			</view>
			<view class="menu-item" @tap="goToSettings">
				<view class="menu-item-left">
					<image src="/static/icons/settings.png" mode="aspectFit"></image>
					<text>设置</text>
				</view>
				<text class="arrow">></text>
			</view>
			<view class="menu-item" @click="handleLogout" v-if="isLoggedIn">
				<view class="menu-item-left">
					<image src="/static/icons/logout.png" mode="aspectFit"></image>
					<text>退出登录</text>
				</view>
				<text class="arrow">></text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				isLoggedIn: false,
				userInfo: {
					nickname: '',
					phone: '',
					avatar: ''
				},
				orderTypes: [
					{ name: '待付款', icon: '/static/icons/pending.png', status: 'pending' },
					{ name: '制作中', icon: '/static/icons/processing.png', status: 'processing' },
					{ name: '已完成', icon: '/static/icons/completed.png', status: 'completed' },
					{ name: '退款/售后', icon: '/static/icons/refund.png', status: 'refund' }
				]
			}
		},
		onShow() {
			// 检查登录状态
			this.checkLoginStatus();
		},
		methods: {
			checkLoginStatus() {
				// 这里应该调用实际的登录状态检查
				const user = uni.getStorageSync('user');
				if (user) {
					this.isLoggedIn = true;
					// 获取用户信息
					this.getUserInfo();
				} else {
					this.isLoggedIn = false;
				}
			},
			getUserInfo() {
				// 这里应该调用实际的用户信息获取接口
				const user = uni.getStorageSync('user');
				this.userInfo = {
					nickname: user.nickname || '用户' + user.id,
					phone: user.phone || '未绑定',
					avatar: user.avatar || '/static/icons/default-avatar.png'
				};
			},
			goToLogin() {
				uni.navigateTo({
					url: '/pages/user/login'
				});
			},
			goToOrders(status = 'all') {
				uni.navigateTo({
					url: '/pages/order/order?status=' + status
				});
			},
			goToAddress() {
				if (!this.isLoggedIn) {
					this.goToLogin();
					return;
				}
				uni.navigateTo({
					url: '/pages/user/address'
				});
			},
			goToFavorites() {
				if (!this.isLoggedIn) {
					this.goToLogin();
					return;
				}
				uni.showToast({
					title: '功能开发中',
					icon: 'none'
				});
			},
			goToSettings() {
				if (!this.isLoggedIn) {
					this.goToLogin();
					return;
				}
				uni.showToast({
					title: '功能开发中',
					icon: 'none'
				});
			},
			handleLogout() {
				uni.showModal({
					title: '提示',
					content: '确定要退出登录吗？',
					success: (res) => {
						if (res.confirm) {
							// 清除本地存储的token
							uni.removeStorageSync('user');
							// 重置登录状态
							this.isLoggedIn = false;
							// 重置用户信息
							this.userInfo = {
								nickname: '',
								phone: '',
								avatar: ''
							};
							// 跳转到登录页
							uni.reLaunch({
								url: '/pages/user/login'
							});
						}
					}
				});
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding-bottom: 20rpx;
	}
	
	.user-card {
		background-color: #FF6B81;
		padding: 40rpx 30rpx;
		color: #fff;
	}
	
	.user-info {
		display: flex;
		align-items: center;
	}
	
	.avatar {
		width: 120rpx;
		height: 120rpx;
		border-radius: 50%;
		border: 4rpx solid rgba(255,255,255,0.3);
	}
	
	.login-text {
		margin-left: 30rpx;
		font-size: 32rpx;
	}
	
	.info-right {
		margin-left: 30rpx;
	}
	
	.nickname {
		font-size: 32rpx;
		font-weight: bold;
		margin-bottom: 10rpx;
		display: block;
	}
	
	.phone {
		font-size: 24rpx;
		opacity: 0.8;
	}
	
	.section-card {
		background-color: #fff;
		margin: 20rpx;
		border-radius: 12rpx;
		padding: 20rpx;
	}
	
	.section-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		margin-bottom: 30rpx;
	}
	
	.section-title {
		font-size: 32rpx;
		font-weight: bold;
		color: #333;
	}
	
	.more {
		font-size: 24rpx;
		color: #999;
	}
	
	.arrow {
		margin-left: 10rpx;
	}
	
	.order-types {
		display: flex;
		justify-content: space-between;
	}
	
	.type-item {
		display: flex;
		flex-direction: column;
		align-items: center;
	}
	
	.type-item image {
		width: 60rpx;
		height: 60rpx;
		margin-bottom: 10rpx;
	}
	
	.type-item text {
		font-size: 24rpx;
		color: #666;
	}
	
	.menu-list {
		background-color: #fff;
		margin: 20rpx;
		border-radius: 12rpx;
	}
	
	.menu-item {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 30rpx 20rpx;
		border-bottom: 1rpx solid #f5f5f5;
	}
	
	.menu-item:last-child {
		border-bottom: none;
	}
	
	.menu-item-left {
		display: flex;
		align-items: center;
	}
	
	.menu-item-left image {
		width: 40rpx;
		height: 40rpx;
		margin-right: 20rpx;
	}
	
	.menu-item-left text {
		font-size: 28rpx;
		color: #333;
	}
</style> 