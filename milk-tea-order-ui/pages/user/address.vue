<template>
	<view class="container">
		<view class="address-list" v-if="addressList.length > 0">
			<view class="address-item" v-for="(item, index) in addressList" :key="index">
				<view class="info" @tap="selectAddress(item)">
					<view class="user-info">
						<text class="name">{{item.name}}</text>
						<text class="phone">{{item.phone}}</text>
						<text class="tag" v-if="item.isDefault">默认</text>
					</view>
					<view class="address">{{item.province}}{{item.city}}{{item.district}}{{item.detail}}</view>
				</view>
				<view class="actions">
					<view class="action-item" @tap="setDefault(item)" v-if="!item.isDefault">
						<text class="iconfont icon-check"></text>
						<text>设为默认</text>
					</view>
					<view class="action-item" @tap="editAddress(item)">
						<text class="iconfont icon-edit"></text>
						<text>编辑</text>
					</view>
					<view class="action-item" @tap="deleteAddress(item)">
						<text class="iconfont icon-delete"></text>
						<text>删除</text>
					</view>
				</view>
			</view>
		</view>
		
		<view class="empty" v-else>
			<image src="/static/empty-address.png" mode="aspectFit"></image>
			<text>暂无收货地址</text>
		</view>
		
		<view class="add-btn" @tap="addAddress">
			<text class="iconfont icon-add"></text>
			<text>新增收货地址</text>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				addressList: [
					{
						id: 1,
						name: '张三',
						phone: '13800138000',
						province: '广东省',
						city: '深圳市',
						district: '南山区',
						detail: '科技园南区8栋101',
						isDefault: true
					},
					{
						id: 2,
						name: '李四',
						phone: '13800138001',
						province: '广东省',
						city: '深圳市',
						district: '福田区',
						detail: '福田中心区1栋202',
						isDefault: false
					}
				]
			}
		},
		methods: {
			// 选择地址
			selectAddress(address) {
				// 如果是从订单页面进入，选择后返回
				const pages = getCurrentPages();
				const prevPage = pages[pages.length - 2];
				if (prevPage && prevPage.route.includes('order')) {
					uni.$emit('selectAddress', address);
					uni.navigateBack();
				}
			},
			
			// 设为默认地址
			setDefault(address) {
				this.addressList.forEach(item => {
					item.isDefault = item.id === address.id;
				});
				uni.showToast({
					title: '设置成功',
					icon: 'success'
				});
			},
			
			// 编辑地址
			editAddress(address) {
				uni.navigateTo({
					url: `/pages/user/address-edit?id=${address.id}`
				});
			},
			
			// 删除地址
			deleteAddress(address) {
				uni.showModal({
					title: '提示',
					content: '确定要删除该地址吗？',
					success: (res) => {
						if (res.confirm) {
							const index = this.addressList.findIndex(item => item.id === address.id);
							if (index > -1) {
								this.addressList.splice(index, 1);
								uni.showToast({
									title: '删除成功',
									icon: 'success'
								});
							}
						}
					}
				});
			},
			
			// 新增地址
			addAddress() {
				uni.navigateTo({
					url: '/pages/user/address-edit'
				});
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
	
	.address-list {
		padding: 20rpx;
	}
	
	.address-item {
		background-color: #fff;
		border-radius: 12rpx;
		padding: 30rpx;
		margin-bottom: 20rpx;
	}
	
	.user-info {
		margin-bottom: 20rpx;
	}
	
	.name {
		font-size: 32rpx;
		color: #333;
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
	
	.address {
		font-size: 28rpx;
		color: #666;
		line-height: 1.5;
	}
	
	.actions {
		display: flex;
		justify-content: flex-end;
		margin-top: 30rpx;
		padding-top: 20rpx;
		border-top: 1rpx solid #eee;
	}
	
	.action-item {
		display: flex;
		align-items: center;
		margin-left: 40rpx;
		font-size: 28rpx;
		color: #666;
	}
	
	.action-item .iconfont {
		font-size: 32rpx;
		margin-right: 8rpx;
	}
	
	.empty {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding-top: 200rpx;
	}
	
	.empty image {
		width: 200rpx;
		height: 200rpx;
		margin-bottom: 20rpx;
	}
	
	.empty text {
		font-size: 28rpx;
		color: #999;
	}
	
	.add-btn {
		position: fixed;
		left: 0;
		right: 0;
		bottom: 0;
		height: 100rpx;
		background-color: #FF6B81;
		color: #fff;
		font-size: 32rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}
	
	.add-btn .iconfont {
		font-size: 36rpx;
		margin-right: 10rpx;
	}
</style> 