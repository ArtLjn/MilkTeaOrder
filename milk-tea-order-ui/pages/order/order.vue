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
							<image :src="item.image" mode="aspectFill"></image>
							<view class="product-info">
								<text class="product-name">{{item.name}}</text>
								<text class="product-specs">{{item.specs}}</text>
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
							<text class="total-price">合计：¥{{getTotalPrice(order.items)}}</text>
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
				orders: [
					{
						id: 1,
						orderNo: 'MT202403100001',
						status: 'pending',
						items: [
							{
								name: '珍珠奶茶',
								specs: '常温 / 标准糖 / 大杯',
								price: '12',
								quantity: 1,
								image: '/static/products/pearl-milk-tea.jpg'
							},
							{
								name: '水果茶',
								specs: '加冰 / 七分糖 / 中杯',
								price: '15',
								quantity: 2,
								image: '/static/products/fruit-tea.jpg'
							}
						]
					},
					{
						id: 2,
						orderNo: 'MT202403100002',
						status: 'completed',
						items: [
							{
								name: '芝士奶盖',
								specs: '常温 / 五分糖 / 大杯',
								price: '18',
								quantity: 1,
								image: '/static/products/cheese-tea.jpg'
							}
						]
					}
				]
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
		methods: {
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
			getTotalQuantity(items) {
				return items.reduce((total, item) => total + item.quantity, 0);
			},
			getTotalPrice(items) {
				return items.reduce((total, item) => {
					return total + (parseFloat(item.price) * item.quantity);
				}, 0).toFixed(2);
			},
			cancelOrder(orderId) {
				uni.showModal({
					title: '提示',
					content: '确定要取消这个订单吗？',
					success: (res) => {
						if (res.confirm) {
							// 取消订单逻辑
							uni.showToast({
								title: '订单已取消',
								icon: 'success'
							});
						}
					}
				});
			},
			payOrder(orderId) {
				uni.navigateTo({
					url: '/pages/payment/payment?orderId=' + orderId
				});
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
	}
	
	.order-tabs {
		display: flex;
		background-color: #fff;
		padding: 20rpx 0;
		position: sticky;
		top: 0;
		z-index: 1;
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
		padding: 20rpx;
	}
	
	.order-item {
		background-color: #fff;
		border-radius: 12rpx;
		margin-bottom: 20rpx;
		overflow: hidden;
	}
	
	.order-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 20rpx;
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
		padding: 20rpx;
	}
	
	.product-list {
		margin-bottom: 20rpx;
	}
	
	.product-item {
		display: flex;
		margin-bottom: 20rpx;
	}
	
	.product-item image {
		width: 120rpx;
		height: 120rpx;
		border-radius: 8rpx;
		margin-right: 20rpx;
	}
	
	.product-info {
		flex: 1;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
	}
	
	.product-name {
		font-size: 28rpx;
		color: #333;
	}
	
	.product-specs {
		font-size: 24rpx;
		color: #999;
	}
	
	.product-bottom {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	
	.product-price {
		font-size: 28rpx;
		color: #FF6B81;
	}
	
	.product-quantity {
		font-size: 24rpx;
		color: #999;
	}
	
	.order-footer {
		border-top: 1rpx solid #f5f5f5;
		padding-top: 20rpx;
	}
	
	.total-info {
		display: flex;
		justify-content: flex-end;
		align-items: center;
		margin-bottom: 20rpx;
	}
	
	.total-info text {
		font-size: 24rpx;
		color: #666;
		margin-left: 20rpx;
	}
	
	.total-price {
		color: #FF6B81 !important;
		font-weight: bold;
	}
	
	.order-actions {
		display: flex;
		justify-content: flex-end;
	}
	
	.action-btn {
		margin-left: 20rpx;
		font-size: 24rpx;
		padding: 10rpx 30rpx;
		border-radius: 30rpx;
		background-color: #f5f5f5;
		color: #666;
	}
	
	.action-btn.primary {
		background-color: #FF6B81;
		color: #fff;
	}
</style> 