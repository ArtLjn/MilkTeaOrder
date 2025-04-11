<template>
	<view class="cart-page">
	  <!-- 导航栏 -->
	  <view class="nav-bar">
		<view class="back-btn" @tap="goBack">
		  <text class="iconfont icon-back"></text>
		</view>
		<text class="title">购物车</text>
	  </view>
  
	  <!-- 空状态 -->
	  <view v-if="cartItems.length === 0" class="empty-state">
		<image src="/static/empty-cart.png" class="empty-image" />
		<text class="empty-text">购物车空空如也</text>
		<button class="empty-btn" @tap="goToMenu">去点单</button>
	  </view>
  
	  <!-- 购物车内容 -->
	  <view v-else class="cart-content">
		<scroll-view scroll-y class="cart-scroll">
		  <view class="cart-item" v-for="(item, index) in cartItems" :key="item.id">
			<image :src="item.image" class="item-img" />
			<view class="item-info">
			  <view class="item-title">{{ item.name }}</view>
			  <view class="item-specs">{{ item.specs }}</view>
			  <view class="item-footer">
				<text class="item-price">¥{{ item.price }}</text>
				<view class="quantity-box">
				  <text class="btn" @tap="decrease(index)">-</text>
				  <text class="qty">{{ item.quantity }}</text>
				  <text class="btn" @tap="increase(index)">+</text>
				</view>
			  </view>
			</view>
			<text class="delete" @tap="remove(index)">×</text>
		  </view>
		</scroll-view>
	  </view>
  
	  <!-- 固定底部结算栏 -->
	  <view class="checkout-bar">
		<view class="total">
		  <text>合计：</text>
		  <text class="price">¥{{ totalPrice }}</text>
		</view>
		<button class="checkout-btn" @tap="checkout">去结算</button>
	  </view>
	</view>
  </template>
  
  <script>
  export default {
	data() {
	  return {
		cartItems: [
		  {
			id: 1,
			name: '芝士奶茶',
			specs: '热 / 无糖 / 大杯',
			price: 16,
			quantity: 2,
			image: '/static/products/milk-tea.jpg'
		  },
		  {
			id: 2,
			name: '杨枝甘露',
			specs: '冷 / 少糖 / 中杯',
			price: 18,
			quantity: 1,
			image: '/static/products/mango.jpg'
		  }
		]
	  }
	},
	computed: {
	  totalPrice() {
		return this.cartItems.reduce((sum, item) => sum + item.price * item.quantity, 0).toFixed(2)
	  }
	},
	methods: {
	  goBack() {
		uni.navigateBack()
	  },
	  goToMenu() {
		uni.switchTab({ url: '/pages/menu/menu' })
	  },
	  increase(index) {
		this.cartItems[index].quantity++
	  },
	  decrease(index) {
		if (this.cartItems[index].quantity > 1) {
		  this.cartItems[index].quantity--
		} else {
		  this.remove(index)
		}
	  },
	  remove(index) {
		uni.showModal({
		  title: '删除商品',
		  content: '确定要删除该商品吗？',
		  success: res => {
			if (res.confirm) {
			  this.cartItems.splice(index, 1)
			}
		  }
		})
	  },
	  checkout() {
		uni.navigateTo({ url: '/pages/order/confirm' })
	  }
	}
  }
  </script>
  
  <style scoped>
  .cart-page {
	position: relative;
	height: 100vh;
	display: flex;
	flex-direction: column;
	background: #f9f9f9;
  }
  
  /* 导航栏 */
  .nav-bar {
	height: 88rpx;
	background: #fff;
	display: flex;
	align-items: center;
	padding: 0 30rpx;
	position: relative;
	box-shadow: 0 2rpx 6rpx rgba(0, 0, 0, 0.05);
  }
  
  .back-btn {
	width: 60rpx;
	height: 60rpx;
	display: flex;
	align-items: center;
	justify-content: center;
  }
  
  .back-btn .iconfont {
	font-size: 36rpx;
	color: #333;
  }
  
  .title {
	flex: 1;
	text-align: center;
	font-size: 32rpx;
	font-weight: bold;
	color: #333;
  }
  
  /* 空状态 */
  .empty-state {
	flex: 1;
	display: flex;
	flex-direction: column;
	justify-content: center;
	align-items: center;
  }
  .empty-image {
	width: 200rpx;
	height: 200rpx;
	margin-bottom: 30rpx;
  }
  .empty-text {
	color: #888;
	font-size: 28rpx;
	margin-bottom: 20rpx;
  }
  .empty-btn {
	background-color: #ff6b81;
	color: #fff;
	padding: 20rpx 60rpx;
	font-size: 28rpx;
	border-radius: 40rpx;
  }
  
  /* 内容列表 */
  .cart-content {
	flex: 1;
	overflow: hidden;
  }
  .cart-scroll {
	height: 100%;
	padding: 20rpx;
	box-sizing: border-box;
  }
  .cart-item {
	background: #fff;
	display: flex;
	border-radius: 16rpx;
	padding: 20rpx;
	margin-bottom: 20rpx;
	position: relative;
	box-shadow: 0 2rpx 6rpx rgba(0, 0, 0, 0.05);
  }
  .item-img {
	width: 140rpx;
	height: 140rpx;
	border-radius: 8rpx;
	margin-right: 20rpx;
  }
  .item-info {
	flex: 1;
	display: flex;
	flex-direction: column;
	justify-content: space-between;
  }
  .item-title {
	font-size: 30rpx;
	font-weight: bold;
	color: #333;
  }
  .item-specs {
	font-size: 24rpx;
	color: #888;
	margin: 10rpx 0;
  }
  .item-footer {
	display: flex;
	justify-content: space-between;
	align-items: center;
  }
  .item-price {
	color: #ff6b81;
	font-size: 30rpx;
	font-weight: bold;
  }
  .quantity-box {
	display: flex;
	align-items: center;
  }
  .btn {
	width: 40rpx;
	height: 40rpx;
	text-align: center;
	line-height: 40rpx;
	border-radius: 50%;
	background: #eee;
	font-size: 28rpx;
  }
  .qty {
	padding: 0 20rpx;
	font-size: 28rpx;
  }
  .delete {
	position: absolute;
	top: 10rpx;
	right: 10rpx;
	font-size: 36rpx;
	color: #ccc;
  }
  
  /* 结算栏 */
  .checkout-bar {
	position: fixed;
	bottom: 0;
	left: 0;
	right: 0;
	background: #fff;
	padding: 20rpx 30rpx calc(env(safe-area-inset-bottom) + 20rpx);
	box-shadow: 0 -2rpx 10rpx rgba(0, 0, 0, 0.05);
	display: flex;
	align-items: center;
	justify-content: space-between;
	z-index: 999;
  }
  .total {
	font-size: 28rpx;
  }
  .price {
	color: #ff6b81;
	font-size: 36rpx;
	font-weight: bold;
  }
  .checkout-btn {
	background: linear-gradient(135deg, #ff6b81, #ff8e53);
	color: #fff;
	font-size: 28rpx;
	padding: 20rpx 60rpx;
	border-radius: 40rpx;
	box-shadow: 0 4rpx 12rpx rgba(255, 107, 129, 0.3);
  }
  </style>
  