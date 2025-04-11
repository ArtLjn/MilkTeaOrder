<template>
	<view class="container">
		<!-- 商品图片 -->
		<swiper class="product-image" circular :indicator-dots="true" :autoplay="true" :interval="3000" :duration="1000">
			<swiper-item>
				<image :src="product.image" mode="aspectFill"></image>
			</swiper-item>
		</swiper>
		
		<!-- 商品信息 -->
		<view class="product-info">
			<view class="product-name">{{product.name}}</view>
			<view class="product-price">¥{{product.price}}</view>
			<view class="product-desc">{{product.description}}</view>
		</view>
		
		<!-- 规格选择 -->
		<view class="specs-section">
			<view class="section-title">规格选择</view>
			
			<!-- 温度选择 -->
			<view class="specs-group">
				<view class="specs-title">温度</view>
				<view class="specs-options">
					<view 
						class="specs-item" 
						:class="{ active: selectedSpecs.temperature === item }"
						v-for="item in temperatureOptions" 
						:key="item"
						@tap="selectTemperature(item)"
					>
						{{item}}
					</view>
				</view>
			</view>
			
			<!-- 糖度选择 -->
			<view class="specs-group">
				<view class="specs-title">糖度</view>
				<view class="specs-options">
					<view 
						class="specs-item" 
						:class="{ active: selectedSpecs.sugar === item }"
						v-for="item in sugarOptions" 
						:key="item"
						@tap="selectSugar(item)"
					>
						{{item}}
					</view>
				</view>
			</view>
			
			<!-- 规格选择 -->
			<view class="specs-group">
				<view class="specs-title">规格</view>
				<view class="specs-options">
					<view 
						class="specs-item" 
						:class="{ active: selectedSpecs.size === item.id }"
						v-for="item in sizeOptions" 
						:key="item.id"
						@tap="selectSize(item)"
					>
						{{item.name}}
						<text class="size-price">¥{{item.price}}</text>
					</view>
				</view>
			</view>
		</view>
		
		<!-- 数量选择 -->
		<view class="quantity-section">
			<view class="section-title">购买数量</view>
			<view class="quantity-control">
				<text class="minus" @tap="decreaseQuantity">-</text>
				<input type="number" v-model="quantity" class="quantity-input" />
				<text class="plus" @tap="increaseQuantity">+</text>
			</view>
		</view>
		
		<!-- 底部操作栏 -->
		<view class="bottom-bar">
			<view class="total-price">
				<text>合计：</text>
				<text class="price">¥{{totalPrice}}</text>
			</view>
			<view class="action-buttons">
				<button class="add-cart" @tap="addToCart">加入购物车</button>
				<button class="buy-now" @tap="buyNow">立即购买</button>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				product: {
					id: '',
					name: '',
					price: 0,
					image: '',
					description: ''
				},
				temperatureOptions: ['常温', '热', '去冰', '少冰', '多冰'],
				sugarOptions: ['无糖', '微糖', '半糖', '七分糖', '全糖'],
				sizeOptions: [],
				selectedSpecs: {
					temperature: '常温',
					sugar: '全糖',
					size: null
				},
				quantity: 1
			}
		},
		computed: {
			totalPrice() {
				const selectedSize = this.sizeOptions.find(item => item.id === this.selectedSpecs.size);
				const price = selectedSize ? selectedSize.price : 0;
				return (price * this.quantity).toFixed(2);
			}
		},
		methods: {
			async fetchProductDetail() {
				try {
					const productId = this.$route.query.id;
					const response = await uni.request({
						url: '/api/product/getProductById?id=' + productId,
						method: 'GET',
					});
					
					if (response.statusCode === 200 && response.data.code === 200) {
						this.product = response.data.data;
					} else {
						uni.showToast({
							title: '获取商品详情失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('获取商品详情失败:', error);
					uni.showToast({
						title: '获取商品详情失败',
						icon: 'none'
					});
				}
			},
			selectTemperature(temp) {
				this.selectedSpecs.temperature = temp;
			},
			selectSugar(sugar) {
				this.selectedSpecs.sugar = sugar;
			},
			selectSize(size) {
				this.selectedSpecs.size = size.id;
			},
			decreaseQuantity() {
				if (this.quantity > 1) {
					this.quantity--;
				}
			},
			increaseQuantity() {
				this.quantity++;
			},
			async querySpecs() {
				try {
					const response = await uni.request({
						url: '/api/product-spec/list?productId=' + this.$route.query.id,
						method: 'GET',
					});
					
					if (response.statusCode === 200 && response.data.code === 200) {
						this.sizeOptions = response.data.data || [];
						// 默认选择第一个规格
						if (this.sizeOptions.length > 0) {
							this.selectedSpecs.size = this.sizeOptions[0].id;
						}
					} else {
						uni.showToast({
							title: '获取规格失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('获取规格失败:', error);
					uni.showToast({
						title: '获取规格失败',
						icon: 'none'
					});
				}
			},
			addToCart() {
				if (!this.selectedSpecs.size) {
					uni.showToast({
						title: '请选择规格',
						icon: 'none'
					});
					return;
				}
				
				const cartData = {
					userId: uni.getStorageSync('user').id, // 从本地存储获取用户ID
					productId: this.product.id,
					specId: this.selectedSpecs.size,
					quantity: this.quantity,
					temperature: this.selectedSpecs.temperature,
					sweetness: this.selectedSpecs.sugar
				};
				
				uni.request({
					url: '/api/cart/add',
					method: 'POST',
					data: cartData,
					success: (res) => {
						if (res.statusCode === 200 && res.data.code === 200) {
							uni.showToast({
								title: '已加入购物车',
								icon: 'success'
							});
						} else {
							uni.showToast({
								title: res.data.message || '加入购物车失败',
								icon: 'none'
							});
						}
					},
					fail: (err) => {
						console.error('加入购物车失败:', err);
						uni.showToast({
							title: '加入购物车失败',
							icon: 'none'
						});
					}
				});
			},
			buyNow() {
				if (!this.selectedSpecs.size) {
					uni.showToast({
						title: '请选择规格',
						icon: 'none'
					});
					return;
				}
				
				const selectedSize = this.sizeOptions.find(item => item.id === this.selectedSpecs.size);
				const orderInfo = {
					product: {
						id: this.product.id,
						name: this.product.name,
						image: this.product.image
					},
					specs: {
						size: this.selectedSpecs.size,
						sizeName: selectedSize.name,
						price: selectedSize.price,
						temperature: this.selectedSpecs.temperature,
						sugar: this.selectedSpecs.sugar
					},
					quantity: this.quantity
				};
				
				uni.navigateTo({
					url: '/pages/order/confirm?orderInfo=' + encodeURIComponent(JSON.stringify(orderInfo))
				});
			}
		},
		onLoad() {
			this.fetchProductDetail();
			this.querySpecs();
		}
	}
</script>

<style>
	.container {
		padding-bottom: 100rpx;
	}
	
	.product-image {
		width: 100%;
		height: 500rpx;
	}
	
	.product-image image {
		width: 100%;
		height: 100%;
	}
	
	.product-info {
		padding: 30rpx;
		background-color: #fff;
	}
	
	.product-name {
		font-size: 36rpx;
		font-weight: bold;
		margin-bottom: 20rpx;
	}
	
	.product-price {
		font-size: 40rpx;
		color: #FF6B81;
		font-weight: bold;
		margin-bottom: 20rpx;
	}
	
	.product-desc {
		font-size: 28rpx;
		color: #666;
		line-height: 1.5;
	}
	
	.specs-section {
		margin-top: 20rpx;
		padding: 30rpx;
		background-color: #fff;
	}
	
	.section-title {
		font-size: 32rpx;
		font-weight: bold;
		margin-bottom: 30rpx;
	}
	
	.specs-group {
		margin-bottom: 30rpx;
	}
	
	.specs-title {
		font-size: 28rpx;
		color: #333;
		margin-bottom: 20rpx;
	}
	
	.specs-options {
		display: flex;
		flex-wrap: wrap;
		gap: 20rpx;
	}
	
	.specs-item {
		padding: 10rpx 30rpx;
		border: 2rpx solid #ddd;
		border-radius: 30rpx;
		font-size: 26rpx;
		color: #333;
	}
	
	.specs-item.active {
		background-color: #FF6B81;
		color: #fff;
		border-color: #FF6B81;
	}
	
	.specs-item.active .size-price {
		color: #fff;
	}
	
	.size-price {
		margin-left: 10rpx;
		color: #FF6B81;
	}
	
	.quantity-section {
		margin-top: 20rpx;
		padding: 30rpx;
		background-color: #fff;
	}
	
	.quantity-control {
		display: flex;
		align-items: center;
		width: 200rpx;
	}
	
	.minus, .plus {
		width: 60rpx;
		height: 60rpx;
		line-height: 60rpx;
		text-align: center;
		background-color: #f5f5f5;
		border-radius: 30rpx;
	}
	
	.quantity-input {
		flex: 1;
		text-align: center;
		margin: 0 20rpx;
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
		padding: 0 30rpx;
		box-shadow: 0 -2rpx 10rpx rgba(0,0,0,0.1);
	}
	
	.total-price {
		flex: 1;
		font-size: 28rpx;
	}
	
	.price {
		color: #FF6B81;
		font-weight: bold;
		font-size: 36rpx;
	}
	
	.action-buttons {
		display: flex;
		gap: 20rpx;
	}
	
	.add-cart, .buy-now {
		width: 200rpx;
		height: 70rpx;
		line-height: 70rpx;
		text-align: center;
		border-radius: 35rpx;
		font-size: 28rpx;
	}
	
	.add-cart {
		background-color: #FFE4E8;
		color: #FF6B81;
	}
	
	.buy-now {
		background-color: #FF6B81;
		color: #fff;
	}
</style> 