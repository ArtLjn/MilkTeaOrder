<template>
	<view class="container">
		<!-- 收货地址 -->
		<view class="address-section" @tap="toggleAddressSelect">
			<view v-if="selectedAddress" class="address-info">
				<view class="user-info">
					<text class="name">{{selectedAddress.name}}</text>
					<text class="phone">{{selectedAddress.phone}}</text>
					<text v-if="selectedAddress.isDefault" class="tag">默认</text>
				</view>
				<view class="address-detail">
					{{selectedAddress.province}}{{selectedAddress.city}}{{selectedAddress.district}}{{selectedAddress.detail}}
				</view>
			</view>
			<view v-else class="no-address">
				<text>请选择收货地址</text>
				<text class="iconfont icon-right"></text>
			</view>
		</view>
		
		<!-- 商品信息 -->
		<view class="product-section">
			<view class="section-title">商品信息</view>
			<view class="product-list">
				<view class="product-item" v-for="(item, index) in orderItems" :key="index">
					<image :src="item.product.image" mode="aspectFill" class="product-image"></image>
					<view class="product-info">
						<view class="product-name">{{item.product.name}}</view>
						<view class="product-specs">
							<text>{{item.specs.temperature}} / {{item.specs.sugar}} / {{item.specs.sizeName}}</text>
						</view>
						<view class="product-price">
							<text>¥{{item.specs.price}}</text>
							<text class="quantity">x{{item.quantity}}</text>
						</view>
					</view>
				</view>
			</view>
		</view>
		
		<!-- 订单备注 -->
		<view class="remark-section">
			<view class="section-title">订单备注</view>
			<input type="text" v-model="remark" placeholder="请输入备注信息" class="remark-input" />
		</view>
		
		<!-- 底部结算栏 -->
		<view class="bottom-bar">
			<view class="total-info">
				<text>合计：</text>
				<text class="total-price">¥{{totalPrice}}</text>
			</view>
			<button class="submit-btn" @tap="submitOrder">提交订单</button>
		</view>
		
		<!-- 地址选择下拉框 -->
		<view class="address-select" v-if="showAddressSelect">
			<view class="address-select-mask" @tap="toggleAddressSelect"></view>
			<view class="address-select-content">
				<view class="address-select-header">
					<view class="address-select-title">选择收货地址</view>
					<view class="address-select-close" @tap="toggleAddressSelect">
						<text class="iconfont icon-close"></text>
					</view>
				</view>
				<scroll-view scroll-y class="address-select-list">
					<view 
						v-for="(item, index) in addressList" 
						:key="index"
						class="address-select-item"
						:class="{'selected': selectedAddress && selectedAddress.id === item.id}"
						@tap="selectAddress(item)"
					>
						<view class="address-select-item-info">
							<view class="user-info">
								<text class="name">{{item.name}}</text>
								<text class="phone">{{item.phone}}</text>
								<text v-if="item.isDefault" class="tag">默认</text>
							</view>
							<view class="address-detail">
								{{item.province}}{{item.city}}{{item.district}}{{item.detail}}
							</view>
						</view>
						<view class="address-select-item-check" v-if="selectedAddress && selectedAddress.id === item.id">
							<text class="iconfont icon-check"></text>
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
		
		<!-- 支付弹窗 -->
		<view class="payment-popup" v-if="showPayment">
			<view class="payment-mask" @tap="closePayment"></view>
			<view class="payment-content">
				<view class="payment-header">
					<text class="payment-title">微信支付</text>
					<text class="payment-close" @tap="closePayment">×</text>
				</view>
				<view class="payment-body">
					<view class="payment-amount">
						<text class="amount-label">支付金额</text>
						<text class="amount-value">¥{{totalPrice}}</text>
					</view>
					<view class="qrcode-container">
						<image src="/static/images/qrcode.png" mode="aspectFit" class="qrcode-image"></image>
						<text class="qrcode-tip">请使用微信扫码支付</text>
					</view>
					<view class="payment-tips">
						<text class="tip-item">支付完成后，请勿关闭页面</text>
						<text class="tip-item">系统将自动跳转</text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				selectedAddress: null,
				orderItems: [],
				remark: '',
				addressList: [],
				showAddressSelect: false,
				showPayment: false,
				orderId: null
			}
		},
		computed: {
			totalPrice() {
				return this.orderItems.reduce((total, item) => {
					return total + (item.specs.price * item.quantity);
				}, 0).toFixed(2);
			}
		},
		methods: {
			async fetchAddressList() {
				try {
					const userId = uni.getStorageSync('user').id;
					if (!userId) {
						uni.showToast({
							title: '请先登录',
							icon: 'none'
						});
						return;
					}

					const response = await uni.request({
						url: '/api/addresses/list?userId=' + userId,
						method: 'GET'
					});

					if (response.statusCode === 200 && response.data.code === 200) {
						this.addressList = response.data.data.map(item => ({
							id: item.id,
							userId: item.user_id,
							name: item.name,
							phone: item.phone,
							province: item.province,
							city: item.city,
							district: item.district,
							detail: item.detail,
							isDefault: item.is_default
						}));
						
						const defaultAddress = this.addressList.find(item => item.isDefault === true);
						if (defaultAddress) {
							this.selectedAddress = defaultAddress;
						}
					}
				} catch (error) {
					console.error('获取地址列表失败:', error);
				}
			},
			toggleAddressSelect() {
				this.showAddressSelect = !this.showAddressSelect;
			},
			selectAddress(address) {
				this.selectedAddress = address;
				this.showAddressSelect = false;
			},
			async submitOrder() {
				if (!this.selectedAddress) {
					uni.showToast({
						title: '请选择收货地址',
						icon: 'none'
					});
					return;
				}

				try {
					const userId = uni.getStorageSync('user').id;
					
					// 1. 先创建订单
					const orderData = {
						userId: userId,
						userName: this.selectedAddress.name,
						userPhone: this.selectedAddress.phone,
						address: `${this.selectedAddress.province}${this.selectedAddress.city}${this.selectedAddress.district}${this.selectedAddress.detail}`,
						totalAmount: this.totalPrice,
						remark: this.remark
					};

					const orderResponse = await uni.request({
						url: '/api/orders',
						method: 'POST',
						data: orderData
					});

					if (orderResponse.statusCode !== 200 || orderResponse.data.code !== 200) {
						uni.showToast({
							title: orderResponse.data.message || '创建订单失败',
							icon: 'none'
						});
						return;
					}

					const orderId = orderResponse.data.data;

					// 2. 保存订单项
					const orderItems = this.orderItems.map(item => ({
						orderId: orderId,
						productId: item.product.id,
						productName: item.product.name,
						price: item.specs.price,
						quantity: item.quantity,
						temperature: item.specs.temperature,
						sweetness: item.specs.sugar,
						cupSize: item.specs.sizeName
					}));

					const itemsResponse = await uni.request({
						url: '/api/order-items/batch',
						method: 'POST',
						data: orderItems
					});

					if (itemsResponse.statusCode === 200 && itemsResponse.data.code === 200) {
						// 3. 清空购物车
						try {
							const cartResponse = await uni.request({
								url: '/api/cart/clear?userId=' + userId,
								method: 'DELETE',
							});

							if (cartResponse.statusCode !== 200 || cartResponse.data.code !== 200) {
								console.error('清空购物车失败:', cartResponse.data.message);
							}
						} catch (error) {
							console.error('清空购物车失败:', error);
						}

						uni.showToast({
							title: '提交成功',
							icon: 'success'
						});
						// 跳转到订单列表页面
						setTimeout(() => {
							uni.navigateTo({
								url: '/pages/order/order?status=pending'
							});
						}, 1500);
					} else {
						uni.showToast({
							title: itemsResponse.data.message || '保存订单项失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('提交订单失败:', error);
					uni.showToast({
						title: '提交失败',
						icon: 'none'
					});
				}
			},
			closePayment() {
				this.showPayment = false;
				// 跳转到订单详情页
				if (this.orderId) {
					uni.navigateTo({
						url: '/pages/order/detail?id=' + this.orderId
					});
				}
			},
			async checkPaymentStatus() {
				if (!this.orderId) return;
				
				try {
					const response = await uni.request({
						url: '/api/order/status?id=' + this.orderId,
						method: 'GET'
					});
					
					if (response.statusCode === 200 && response.data.code === 200) {
						const status = response.data.data;
						if (status === 2) { // 假设2是支付成功状态
							uni.showToast({
								title: '支付成功',
								icon: 'success'
							});
							this.closePayment();
						} else if (status === 3) { // 假设3是支付失败状态
							uni.showToast({
								title: '支付失败',
								icon: 'none'
							});
							this.closePayment();
						} else {
							// 继续轮询
							setTimeout(() => {
								this.checkPaymentStatus();
							}, 2000);
						}
					}
				} catch (error) {
					console.error('检查支付状态失败:', error);
				}
			}
		},
		onLoad(options) {
			if (options.orderInfo) {
				const orderInfo = JSON.parse(decodeURIComponent(options.orderInfo));
				// 判断是单个商品还是购物车商品
				if (Array.isArray(orderInfo)) {
					// 购物车商品
					this.orderItems = orderInfo;
				} else {
					// 单个商品
					this.orderItems = [orderInfo];
				}
			}
			this.fetchAddressList();
		},
		onShow() {
			const selectedAddress = uni.getStorageSync('selectedAddress');
			if (selectedAddress) {
				this.selectedAddress = selectedAddress;
				uni.removeStorageSync('selectedAddress');
			} else if (!this.selectedAddress && this.addressList.length > 0) {
				const defaultAddress = this.addressList.find(item => item.isDefault === true);
				if (defaultAddress) {
					this.selectedAddress = defaultAddress;
				}
			}
		}
	}
</script>

<style>
	.container {
		min-height: 100vh;
		background-color: #f5f5f5;
		padding-bottom: 120rpx;
	}
	
	.address-section {
		background-color: #fff;
		padding: 30rpx;
		margin-bottom: 20rpx;
		position: sticky;
		top: 0;
		z-index: 1;
	}
	
	.address-info {
		.user-info {
			display: flex;
			align-items: center;
			margin-bottom: 10rpx;
			
			.name {
				font-size: 32rpx;
				font-weight: bold;
				margin-right: 20rpx;
			}
			
			.phone {
				font-size: 28rpx;
				color: #666;
			}
			
			.tag {
				display: inline-block;
				font-size: 24rpx;
				color: #FF6B81;
				border: 1rpx solid #FF6B81;
				padding: 4rpx 12rpx;
				border-radius: 4rpx;
				margin-left: 20rpx;
			}
		}
		
		.address-detail {
			font-size: 28rpx;
			color: #333;
			line-height: 1.5;
		}
	}
	
	.no-address {
		display: flex;
		justify-content: space-between;
		align-items: center;
		color: #999;
		font-size: 28rpx;
	}
	
	.product-section {
		background-color: #fff;
		padding: 30rpx;
		margin-bottom: 20rpx;
	}
	
	.section-title {
		font-size: 32rpx;
		font-weight: bold;
		margin-bottom: 20rpx;
	}
	
	.product-list {
		background-color: #fff;
	}
	
	.product-item {
		display: flex;
		padding: 20rpx;
		border-bottom: 1rpx solid #f5f5f5;
	}
	
	.product-item:last-child {
		border-bottom: none;
	}
	
	.product-image {
		width: 160rpx;
		height: 160rpx;
		border-radius: 8rpx;
		margin-right: 20rpx;
	}
	
	.product-info {
		flex: 1;
		
		.product-name {
			font-size: 32rpx;
			font-weight: bold;
			margin-bottom: 10rpx;
		}
		
		.product-specs {
			font-size: 26rpx;
			color: #666;
			margin-bottom: 10rpx;
		}
		
		.product-price {
			display: flex;
			justify-content: space-between;
			align-items: center;
			
			text {
				color: #FF6B81;
				font-size: 32rpx;
				font-weight: bold;
			}
			
			.quantity {
				color: #666;
				font-size: 28rpx;
			}
		}
	}
	
	.remark-section {
		background-color: #fff;
		padding: 30rpx;
	}
	
	.remark-input {
		background-color: #f5f5f5;
		padding: 20rpx;
		border-radius: 8rpx;
		font-size: 28rpx;
	}
	
	.bottom-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		height: 100rpx;
		background-color: #fff;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 30rpx;
		box-shadow: 0 -2rpx 10rpx rgba(0,0,0,0.1);
	}
	
	.total-info {
		font-size: 28rpx;
		
		.total-price {
			color: #FF6B81;
			font-size: 36rpx;
			font-weight: bold;
			margin-left: 10rpx;
		}
	}
	
	.submit-btn {
		background-color: #FF6B81;
		color: #fff;
		border-radius: 40rpx;
		padding: 0 40rpx;
		height: 70rpx;
		line-height: 70rpx;
		font-size: 28rpx;
		font-weight: bold;
	}
	
	.address-select {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		z-index: 999;
	}
	
	.address-select-mask {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-color: rgba(0, 0, 0, 0.5);
		backdrop-filter: blur(4px);
	}
	
	.address-select-content {
		position: absolute;
		left: 0;
		right: 0;
		bottom: 0;
		background-color: #fff;
		border-radius: 24rpx 24rpx 0 0;
		padding: 0;
		max-height: 70vh;
		box-shadow: 0 -4rpx 20rpx rgba(0, 0, 0, 0.1);
		animation: slideUp 0.3s ease-out;
	}
	
	@keyframes slideUp {
		from {
			transform: translateY(100%);
		}
		to {
			transform: translateY(0);
		}
	}
	
	.address-select-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 30rpx;
		border-bottom: 1rpx solid #f5f5f5;
	}
	
	.address-select-title {
		font-size: 32rpx;
		font-weight: bold;
		color: #333;
	}
	
	.address-select-close {
		width: 40rpx;
		height: 40rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #999;
	}
	
	.address-select-list {
		max-height: calc(70vh - 100rpx);
		padding: 0 30rpx;
	}
	
	.address-select-item {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 30rpx 0;
		border-bottom: 1rpx solid #f5f5f5;
		transition: all 0.3s;
	}
	
	.address-select-item:last-child {
		border-bottom: none;
	}
	
	.address-select-item.selected {
		background-color: #fff;
	}
	
	.address-select-item-info {
		flex: 1;
		margin-right: 20rpx;
	}
	
	.address-select-item .user-info {
		display: flex;
		align-items: center;
		margin-bottom: 10rpx;
	}
	
	.address-select-item .name {
		font-size: 30rpx;
		font-weight: bold;
		color: #333;
		margin-right: 20rpx;
	}
	
	.address-select-item .phone {
		font-size: 28rpx;
		color: #666;
	}
	
	.address-select-item .tag {
		display: inline-block;
		font-size: 22rpx;
		color: #FF6B81;
		background-color: rgba(255, 107, 129, 0.1);
		padding: 4rpx 12rpx;
		border-radius: 4rpx;
		margin-left: 20rpx;
	}
	
	.address-select-item .address-detail {
		font-size: 26rpx;
		color: #666;
		line-height: 1.5;
	}
	
	.address-select-item-check {
		width: 40rpx;
		height: 40rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #FF6B81;
		font-size: 36rpx;
	}
	
	.payment-popup {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		z-index: 1000;
	}
	
	.payment-mask {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-color: rgba(0, 0, 0, 0.5);
	}
	
	.payment-content {
		position: absolute;
		left: 50%;
		top: 50%;
		transform: translate(-50%, -50%);
		width: 600rpx;
		background-color: #fff;
		border-radius: 20rpx;
		overflow: hidden;
		animation: popup 0.3s ease-out;
	}
	
	@keyframes popup {
		from {
			transform: translate(-50%, -50%) scale(0.8);
			opacity: 0;
		}
		to {
			transform: translate(-50%, -50%) scale(1);
			opacity: 1;
		}
	}
	
	.payment-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 30rpx;
		border-bottom: 1rpx solid #f5f5f5;
	}
	
	.payment-title {
		font-size: 32rpx;
		font-weight: bold;
		color: #333;
	}
	
	.payment-close {
		font-size: 40rpx;
		color: #999;
		padding: 10rpx;
	}
	
	.payment-body {
		padding: 40rpx;
	}
	
	.payment-amount {
		text-align: center;
		margin-bottom: 40rpx;
	}
	
	.amount-label {
		font-size: 28rpx;
		color: #666;
		display: block;
		margin-bottom: 10rpx;
	}
	
	.amount-value {
		font-size: 48rpx;
		color: #FF6B81;
		font-weight: bold;
	}
	
	.qrcode-container {
		display: flex;
		flex-direction: column;
		align-items: center;
		margin-bottom: 40rpx;
	}
	
	.qrcode-image {
		width: 400rpx;
		height: 400rpx;
		margin-bottom: 20rpx;
	}
	
	.qrcode-tip {
		font-size: 28rpx;
		color: #666;
	}
	
	.payment-tips {
		text-align: center;
	}
	
	.tip-item {
		display: block;
		font-size: 24rpx;
		color: #999;
		margin-bottom: 10rpx;
	}
</style> 