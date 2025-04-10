<template>
	<view class="container">
		<!-- 顶部轮播图 -->
		<swiper class="banner" circular :indicator-dots="true" :autoplay="true" :interval="3000" :duration="1000">
			<swiper-item v-for="(item, index) in banners" :key="index">
				<image :src="item.image" mode="aspectFill"></image>
			</swiper-item>
		</swiper>
		
		<!-- 分类导航 -->
		<view class="category-nav">
			<view class="category-item" v-for="(item, index) in categories" :key="index" @tap="navigateToMenu(item)">
				<image :src="item.icon" mode="aspectFit"></image>
				<text>{{item.name}}</text>
			</view>
		</view>
		
		<!-- 推荐商品 -->
		<view class="recommend-section">
			<view class="section-title">热门推荐</view>
			<view class="product-list">
				<view class="product-item" v-for="(item, index) in recommendProducts" :key="index" @tap="goToDetail(item)">
					<image :src="item.image" mode="aspectFill"></image>
					<view class="product-info">
						<text class="product-name">{{item.name}}</text>
						<text class="product-price">¥{{item.price}}</text>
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
				banners: [
					{ image: '/static/banner/tea1.jpg' },
					{ image: '/static/banner/tea2.jpg' },
					{ image: '/static/banner/tea3.jpg' }
				],
				categories: [
					{ name: '人气推荐', icon: '/static/icons/hot.png' },
					{ name: '果茶系列', icon: '/static/icons/水果茶.png' },
					{ name: '奶茶系列', icon: '/static/icons/奶茶.png' },
					{ name: '特调系列', icon: '/static/icons/特调.png' }
				],
				recommendProducts: []
			}
		},
		methods: {
			navigateToMenu(category) {
				uni.navigateTo({
					url: '/pages/menu/menu?category=' + category.name
				})
			},
			goToDetail(product) {
				uni.navigateTo({
					url: '/pages/product/detail?id=' + product.id
				})
			},
			async fetchProducts() {
				try {
					const response = await uni.request({
						url: '/api/product/getAllProductsByStatus?status=1',
						method: 'GET',
					});
					
					if (response.statusCode === 200 && response.data.code === 200) {
						this.recommendProducts = response.data.list;
					} else {
						uni.showToast({
							title: '获取商品列表失败',
							icon: 'none'
						});
					}
				} catch (error) {
					console.error('获取商品列表失败:', error);
					uni.showToast({
						title: '获取商品列表失败',
						icon: 'none'
					});
				}
			}
		},
		onLoad() {
			this.fetchProducts();
		}
	}
</script>

<style>
	.container {
		padding-bottom: 20rpx;
	}
	
	.banner {
		width: 100%;
		height: 350rpx;
	}
	
	.banner image {
		width: 100%;
		height: 100%;
	}
	
	.category-nav {
		display: flex;
		justify-content: space-around;
		padding: 30rpx 20rpx;
		background-color: #ffffff;
		margin: 20rpx 0;
	}
	
	.category-item {
		display: flex;
		flex-direction: column;
		align-items: center;
	}
	
	.category-item image {
		width: 80rpx;
		height: 80rpx;
		margin-bottom: 10rpx;
	}
	
	.category-item text {
		font-size: 24rpx;
		color: #333;
	}
	
	.recommend-section {
		background-color: #ffffff;
		padding: 20rpx;
	}
	
	.section-title {
		font-size: 32rpx;
		font-weight: bold;
		margin-bottom: 20rpx;
		color: #333;
	}
	
	.product-list {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
	}
	
	.product-item {
		width: 48%;
		margin-bottom: 20rpx;
		background-color: #fff;
		border-radius: 12rpx;
		overflow: hidden;
		box-shadow: 0 2rpx 10rpx rgba(0,0,0,0.1);
	}
	
	.product-item image {
		width: 100%;
		height: 200rpx;
	}
	
	.product-info {
		padding: 16rpx;
	}
	
	.product-name {
		font-size: 28rpx;
		color: #333;
		margin-bottom: 8rpx;
	}
	
	.product-price {
		font-size: 32rpx;
		color: #FF6B81;
		font-weight: bold;
	}
</style>
