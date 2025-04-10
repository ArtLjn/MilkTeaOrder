<template>
	<view class="container">
		<!-- 购物车为空时显示 -->
		<view class="empty-cart" v-if="cartItems.length === 0">
			<image src="/static/empty-cart.png" mode="aspectFit"></image>
			<text>购物车是空的</text>
			<button class="go-shopping" @tap="goToMenu">去喝一杯</button>
		</view>
		
		<!-- 购物车列表 -->
		<view class="cart-list" v-else>
			<view class="cart-item" v-for="(item, index) in cartItems" :key="index">
				<image :src="item.image" mode="aspectFill"></image>
				<view class="item-info">
					<text class="item-name">{{item.name}}</text>
					<text class="item-specs">{{item.specs}}</text>
					<view class="item-bottom">
						<text class="item-price">¥{{item.price}}</text>
						<view class="quantity-control">
							<text class="minus" @tap="decreaseQuantity(index)">-</text>
							<text class="quantity">{{item.quantity}}</text>
							<text class="plus" @tap="increaseQuantity(index)">+</text>
						</view>
					</view>
				</view>
				<text class="delete-btn" @tap="removeItem(index)">×</text>
			</view>
		</view>
		
		<!-- 底部结算栏 -->
		<view class="checkout-bar" v-if="cartItems.length > 0">
			<view class="total-info">
				<text>合计：</text>
				<text class="total-price">¥{{totalPrice}}</text>
			</view>
			<button class="checkout-btn" @tap="checkout">去结算</button>
		</view>
		<br>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				cartItems: [
					{
						id: 1,
						name: '珍珠奶茶',
						specs: '常温 / 标准糖 / 大杯',
						price: '12',
						quantity: 1,
						image: '/static/products/pearl-milk-tea.jpg'
					},
					{
						id: 2,
						name: '水果茶',
						specs: '加冰 / 七分糖 / 中杯',
						price: '15',
						quantity: 2,
						image: '/static/products/fruit-tea.jpg'
					}
				]
			}
		},
		computed: {
			totalPrice() {
				return this.cartItems.reduce((total, item) => {
					return total + (parseFloat(item.price) * item.quantity);
				}, 0).toFixed(2);
			}
		},
		methods: {
			goToMenu() {
				uni.switchTab({
					url: '/pages/menu/menu'
				});
			},
			increaseQuantity(index) {
				this.cartItems[index].quantity++;
			},
			decreaseQuantity(index) {
				if (this.cartItems[index].quantity > 1) {
					this.cartItems[index].quantity--;
				} else {
					this.removeItem(index);
				}
			},
			removeItem(index) {
				uni.showModal({
					title: '提示',
					content: '确定要删除这个商品吗？',
					success: (res) => {
						if (res.confirm) {
							this.cartItems.splice(index, 1);
						}
					}
				});
			},
			checkout() {
				uni.navigateTo({
					url: '/pages/order/confirm'
				});
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding-bottom: 100rpx;
	}
	
	.empty-cart {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding-top: 200rpx;
	}
	
	.empty-cart image {
		width: 200rpx;
		height: 200rpx;
		margin-bottom: 30rpx;
	}
	
	.empty-cart text {
		color: #999;
		font-size: 28rpx;
		margin-bottom: 30rpx;
	}
	
	.go-shopping {
		background-color: #FF6B81;
		color: #fff;
		font-size: 28rpx;
		padding: 20rpx 60rpx;
		border-radius: 30rpx;
	}
	
	.cart-list {
		padding: 20rpx;
	}
	
	.cart-item {
		display: flex;
		background-color: #fff;
		padding: 20rpx;
		margin-bottom: 20rpx;
		border-radius: 12rpx;
		position: relative;
	}
	
	.cart-item image {
		width: 160rpx;
		height: 160rpx;
		border-radius: 8rpx;
		margin-right: 20rpx;
	}
	
	.item-info {
		flex: 1;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
	}
	
	.item-name {
		font-size: 32rpx;
		font-weight: bold;
		color: #333;
	}
	
	.item-specs {
		font-size: 24rpx;
		color: #999;
		margin: 10rpx 0;
	}
	
	.item-bottom {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	
	.item-price {
		font-size: 32rpx;
		color: #FF6B81;
		font-weight: bold;
	}
	
	.quantity-control {
		display: flex;
		align-items: center;
	}
	
	.minus, .plus {
		width: 50rpx;
		height: 50rpx;
		background-color: #f5f5f5;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 32rpx;
	}
	
	.quantity {
		margin: 0 20rpx;
		font-size: 28rpx;
	}
	
	.delete-btn {
		position: absolute;
		top: 20rpx;
		right: 20rpx;
		font-size: 40rpx;
		color: #999;
	}
	
	.checkout-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		height: 100rpx;
		background-color: #fff;
		display: flex;
		align-items: center;
		padding: 0 30rpx;
		box-shadow: 0 -2rpx 10rpx rgba(0,0,0,0.05);
	}
	
	.total-info {
		flex: 1;
		font-size: 28rpx;
	}
	
	.total-price {
		color: #FF6B81;
		font-size: 36rpx;
		font-weight: bold;
	}
	
	.checkout-btn {
		background-color: #FF6B81;
		color: #fff;
		font-size: 28rpx;
		padding: 20rpx 60rpx;
		border-radius: 30rpx;
		margin-left: 30rpx;
	}
</style> 