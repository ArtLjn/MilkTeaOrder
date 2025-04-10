<template>
	<view class="container">
		<!-- 搜索栏 -->
		<view class="search-bar">
			<input type="text" v-model="searchKey" placeholder="搜索饮品" @input="onSearch" />
		</view>
		
		<!-- 分类标签 -->
		<scroll-view class="category-tabs" scroll-x>
			<view 
				class="tab-item" 
				:class="{ active: currentCategory === item.id }"
				v-for="item in categories" 
				:key="item.id"
				@tap="switchCategory(item.id)"
			>
				{{item.name}}
			</view>
		</scroll-view>
		
		<!-- 商品列表 -->
		<scroll-view class="product-list" scroll-y>
			<view class="product-item" v-for="item in filteredProducts" :key="item.id" @tap="showProductDetail(item)">
				<image :src="item.image" mode="aspectFill"></image>
				<view class="product-info">
					<text class="product-name">{{item.name}}</text>
					<text class="product-desc">{{item.description}}</text>
					<view class="product-bottom">
						<text class="product-price">¥{{item.price}}</text>
						<view class="add-to-cart" @tap.stop="addToCart(item)">
							<text class="iconfont">+</text>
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
				searchKey: '',
				currentCategory: 0,
				categories: [
					{ id: 0, name: '全部' },
					{ id: 1, name: '人气推荐' },
					{ id: 2, name: '果茶系列' },
					{ id: 3, name: '奶茶系列' },
					{ id: 4, name: '特调系列' }
				],
				products: [
					{
						id: 1,
						name: '珍珠奶茶',
						description: '香浓奶茶搭配弹性十足的珍珠',
						price: '12',
						image: '/static/products/pearl-milk-tea.jpg',
						categoryId: 3
					},
					{
						id: 2,
						name: '水果茶',
						description: '精选新鲜水果，清爽解暑',
						price: '15',
						image: '/static/products/fruit-tea.jpg',
						categoryId: 2
					},
					{
						id: 3,
						name: '芝士奶盖',
						description: '香浓芝士搭配清爽茶底',
						price: '18',
						image: '/static/products/cheese-tea.jpg',
						categoryId: 4
					},
					{
						id: 4,
						name: '芒果冰沙',
						description: '新鲜芒果制作，冰爽可口',
						price: '16',
						image: '/static/products/mango-smoothie.jpg',
						categoryId: 2
					}
				]
			}
		},
		computed: {
			filteredProducts() {
				return this.products.filter(item => {
					const matchCategory = this.currentCategory === 0 || item.categoryId === this.currentCategory;
					const matchSearch = !this.searchKey || 
						item.name.toLowerCase().includes(this.searchKey.toLowerCase()) ||
						item.description.toLowerCase().includes(this.searchKey.toLowerCase());
					return matchCategory && matchSearch;
				});
			}
		},
		methods: {
			switchCategory(categoryId) {
				this.currentCategory = categoryId;
			},
			onSearch() {
				// 搜索功能已通过计算属性实现
			},
			showProductDetail(product) {
				uni.navigateTo({
					url: '/pages/product/detail?id=' + product.id
				});
			},
			addToCart(product) {
				// 添加到购物车的逻辑
				uni.showToast({
					title: '已添加到购物车',
					icon: 'success'
				});
			}
		}
	}
</script>

<style>
	.container {
		height: 100vh;
		display: flex;
		flex-direction: column;
	}
	
	.search-bar {
		padding: 20rpx;
		background-color: #fff;
	}
	
	.search-bar input {
		background-color: #f5f5f5;
		padding: 10rpx 20rpx;
		border-radius: 30rpx;
		font-size: 28rpx;
	}
	
	.category-tabs {
		white-space: nowrap;
		background-color: #fff;
		padding: 20rpx 0;
		border-bottom: 1rpx solid #eee;
	}
	
	.tab-item {
		display: inline-block;
		padding: 10rpx 30rpx;
		margin: 0 10rpx;
		font-size: 28rpx;
		color: #666;
	}
	
	.tab-item.active {
		color: #FF6B81;
		font-weight: bold;
	}
	
	.product-list {
		flex: 1;
		background-color: #f5f5f5;
	}
	
	.product-item {
		display: flex;
		padding: 20rpx;
		background-color: #fff;
		margin-bottom: 20rpx;
	}
	
	.product-item image {
		width: 160rpx;
		height: 160rpx;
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
		font-size: 32rpx;
		font-weight: bold;
		color: #333;
	}
	
	.product-desc {
		font-size: 24rpx;
		color: #999;
		margin: 10rpx 0;
	}
	
	.product-bottom {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	
	.product-price {
		font-size: 32rpx;
		color: #FF6B81;
		font-weight: bold;
	}
	
	.add-to-cart {
		width: 50rpx;
		height: 50rpx;
		background-color: #FF6B81;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}
	
	.add-to-cart text {
		color: #fff;
		font-size: 32rpx;
	}
</style> 