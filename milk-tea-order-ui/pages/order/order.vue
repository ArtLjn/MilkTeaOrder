<template>
	<view class="container">
		<!-- 订单状态标签 -->
		<view class="order-tabs">
			<view 
				class="tab-item" 
				:class="{ active: currentStatus === status.value }"
				v-for="status in orderStatus" 
				:key="status.value"
				@tap="switchStatus(status.value)"
			>
				{{status.label}}
			</view>
		</view>
		
		<!-- 订单列表 -->
		<scroll-view class="order-list" scroll-y>
			<view class="order-item" v-for="order in filteredOrders" :key="order.id">
				<view class="order-header">
					<text class="order-no">订单号：{{order.orderNo}}</text>
					<text class="order-status" :class="order.status">{{getStatusText(order.status)}}</text>
				</view>
				
				<view class="order-content">
					<view class="product-list">
						<view class="product-item" v-for="(item, index) in order.items" :key="index">
							<image :src="item.productImage" mode="aspectFill"></image>
							<view class="product-info">
								<text class="product-name">{{item.productName}}</text>
								<text class="product-specs">{{formatSpecs(item)}}</text>
								<view class="product-bottom">
									<text class="product-price">¥{{item.price}}</text>
									<text class="product-quantity">x{{item.quantity}}</text>
								</view>
							</view>
						</view>
					</view>
					
					<view class="order-footer">
						<view class="total-info">
							<text>共{{getTotalQuantity(order.items)}}件商品</text>
							<text class="total-price">合计：¥{{order.totalAmount}}</text>
						</view>
						<view class="order-actions">
							<button 
								class="action-btn" 
								v-if="order.status === 'pending'"
								@tap="cancelOrder(order.id)"
							>取消订单</button>
							<button 
								class="action-btn primary" 
								v-if="order.status === 'pending'"
								@tap="payOrder(order.id)"
							>立即支付</button>
							<button 
								class="action-btn" 
								v-if="order.status === 'completed'"
								@tap="reorder(order.id)"
							>再来一单</button>
						</view>
					</view>
				</view>
			</view>
		</scroll-view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				currentStatus: 'all',
				orderStatus: [
					{ label: '全部', value: 'all' },
					{ label: '待付款', value: 'pending' },
					{ label: '制作中', value: 'processing' },
					{ label: '已完成', value: 'completed' }
				],
				orders: [],
				productImages: {
					1: '/static/products/strawberry-milk-tea.jpg',
					2: '/static/products/pearl-milk-tea.jpg',
					3: '/static/products/fruit-tea.jpg',
					4: '/static/products/blueberry-jasmine.jpg'
				}
			}
		},
		computed: {
			filteredOrders() {
				if (this.currentStatus === 'all') {
					return this.orders;
				}
				return this.orders.filter(order => order.status === this.currentStatus);
			}
		},
		onLoad(options) {
			if (options.status) {
				this.currentStatus = options.status;
			}
			this.fetchOrders();
		},
		methods: {
			async fetchOrders() {
				try {
					const userId = uni.getStorageSync('user').id;
					const response = await uni.request({
						url: '/api/orders/user',
						method: 'GET',
						data: { userId }
					});

					if (response.statusCode === 200 && response.data.code === 200) {
						this.orders = response.data.data.map(order => ({
							...order,
							orderNo: `MT${order.id.toString().padStart(8, '0')}`,
							status: this.getStatusValue(order.status)
						}));
					} else {
						uni.showToast({
							title: response.data.message || '获取订单失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('获取订单失败:', error);
					uni.showToast({
						title: '获取订单失败',
						icon: 'none'
					});
				}
			},
			getStatusValue(status) {
				const statusMap = {
					0: 'pending',
					1: 'processing',
					2: 'completed'
				};
				return statusMap[status] || 'pending';
			},
			switchStatus(status) {
				this.currentStatus = status;
			},
			getStatusText(status) {
				const statusMap = {
					'pending': '待付款',
					'processing': '制作中',
					'completed': '已完成'
				};
				return statusMap[status] || status;
			},
			getProductImage(productId) {
				return this.productImages[productId] || '/static/products/default.jpg';
			},
			formatSpecs(item) {
				return `${item.temperature} / ${item.sweetness} / ${item.cupSize}`;
			},
			getTotalQuantity(items) {
				return items.reduce((total, item) => total + item.quantity, 0);
			},
			async cancelOrder(orderId) {
				uni.showModal({
					title: '提示',
					content: '确定要取消这个订单吗？',
					success: async (res) => {
						if (res.confirm) {
							try {
								const response = await uni.request({
									url: '/api/orders/cancel?id='+orderId,
									method: 'PUT',
								});

								if (response.statusCode === 200 && response.data.code === 200) {
									uni.showToast({
										title: '订单已取消',
										icon: 'success'
									});
									this.fetchOrders();
								} else {
									uni.showToast({
										title: response.data.message || '取消订单失败',
										icon: 'none'
									});
								}
							} catch (error) {
								console.error('取消订单失败:', error);
								uni.showToast({
									title: '取消订单失败',
									icon: 'none'
								});
							}
						}
					}
				});
			},
			async payOrder(orderId) {
				try {
					const response = await uni.request({
						url: '/api/orders/pay?id=' + orderId,
						method: 'PUT'
					});

					if (response.statusCode === 200 && response.data.code === 200) {
						uni.showToast({
							title: '支付成功',
							icon: 'success'
						});
						// 刷新订单列表
						this.fetchOrders();
					} else {
						uni.showToast({
							title: response.data.message || '支付失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('支付失败:', error);
					uni.showToast({
						title: '支付失败',
						icon: 'none'
					});
				}
			},
			reorder(orderId) {
				uni.navigateTo({
					url: '/pages/menu/menu?reorder=' + orderId
				});
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding: 0 20rpx;
		box-sizing: border-box;
		width: 100%;
	}
	
	.order-tabs {
		display: flex;
		background-color: #fff;
		padding: 20rpx 0;
		position: sticky;
		top: 0;
		z-index: 1;
		margin: 0 -20rpx;
	}
	
	.tab-item {
		flex: 1;
		text-align: center;
		font-size: 28rpx;
		color: #666;
		position: relative;
	}
	
	.tab-item.active {
		color: #FF6B81;
		font-weight: bold;
	}
	
	.tab-item.active::after {
		content: '';
		position: absolute;
		bottom: -20rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 40rpx;
		height: 4rpx;
		background-color: #FF6B81;
	}
	
	.order-list {
		padding: 20rpx 0;
	}
	
	.order-item {
		background-color: #fff;
		border-radius: 24rpx;
		margin-bottom: 20rpx;
		overflow: hidden;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.05);
	}
	
	.order-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 24rpx;
		border-bottom: 1rpx solid #f5f5f5;
	}
	
	.order-no {
		font-size: 24rpx;
		color: #999;
	}
	
	.order-status {
		font-size: 24rpx;
	}
	
	.order-status.pending {
		color: #FF6B81;
	}
	
	.order-status.processing {
		color: #FFA500;
	}
	
	.order-status.completed {
		color: #4CD964;
	}
	
	.order-content {
		padding: 24rpx;
	}
	
	.product-list {
		margin-bottom: 24rpx;
	}
	
	.product-item {
		display: flex;
		margin-bottom: 24rpx;
		align-items: center;
	}
	
	.product-item:last-child {
		margin-bottom: 0;
	}
	
	.product-item image {
		width: 120rpx;
		height: 120rpx;
		border-radius: 12rpx;
		margin-right: 20rpx;
		flex-shrink: 0;
	}
	
	.product-info {
		flex: 1;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
		min-width: 0;
	}
	
	.product-name {
		font-size: 28rpx;
		color: #333;
		margin-bottom: 8rpx;
		font-weight: 500;
	}
	
	.product-specs {
		font-size: 24rpx;
		color: #999;
		margin-bottom: 12rpx;
	}
	
	.product-bottom {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	
	.product-price {
		font-size: 28rpx;
		color: #FF6B81;
		font-weight: 500;
	}
	
	.product-quantity {
		font-size: 24rpx;
		color: #999;
	}
	
	.order-footer {
		border-top: 1rpx solid #f5f5f5;
		padding-top: 24rpx;
	}
	
	.total-info {
		display: flex;
		justify-content: flex-end;
		align-items: center;
		margin-bottom: 24rpx;
	}
	
	.total-info text {
		font-size: 24rpx;
		color: #666;
		margin-left: 20rpx;
	}
	
	.total-price {
		color: #FF6B81 !important;
		font-weight: bold;
		font-size: 32rpx !important;
	}
	
	.order-actions {
		display: flex;
		justify-content: flex-end;
		gap: 20rpx;
	}
	
	.action-btn {
		font-size: 24rpx;
		padding: 12rpx 32rpx;
		border-radius: 32rpx;
		background-color: #f5f5f5;
		color: #666;
		border: none;
		line-height: 1.5;
		margin: 0;
	}
	
	.action-btn.primary {
		background-color: #FF6B81;
		color: #fff;
	}
	
	.action-btn::after {
		border: none;
	}
</style> 