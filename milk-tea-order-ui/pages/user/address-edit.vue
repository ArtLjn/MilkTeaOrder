<template>
	<view class="container">
		<view class="form">
			<view class="form-item">
				<text class="label">收货人</text>
				<input type="text" v-model="form.name" placeholder="请输入收货人姓名" />
			</view>
			<view class="form-item">
				<text class="label">手机号码</text>
				<input type="number" v-model="form.phone" placeholder="请输入手机号码" maxlength="11" />
			</view>
			<view class="form-item">
				<text class="label">所在地区</text>
				<picker mode="region" @change="handleRegionChange" :value="[form.province, form.city, form.district]">
					<view class="picker">
						<text v-if="form.province">{{form.province}} {{form.city}} {{form.district}}</text>
						<text v-else class="placeholder">请选择所在地区</text>
						<text class="iconfont icon-right"></text>
					</view>
				</picker>
			</view>
			<view class="form-item">
				<text class="label">详细地址</text>
				<textarea v-model="form.detail" placeholder="请输入详细地址，如街道、楼牌号等" />
			</view>
			<view class="form-item">
				<text class="label">设为默认</text>
				<switch :checked="form.isDefault" @change="handleDefaultChange" color="#FF6B81" />
			</view>
		</view>
		
		<view class="submit-btn" @tap="submitForm">保存</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				id: null,
				form: {
					name: '',
					phone: '',
					province: '',
					city: '',
					district: '',
					detail: '',
					isDefault: false
				}
			}
		},
		onLoad(options) {
			if (options.id) {
				this.id = options.id;
				// 获取地址详情
				this.getAddressDetail();
			}
		},
		methods: {
			// 获取地址详情
			getAddressDetail() {
				// 这里模拟从服务器获取数据
				const address = {
					id: this.id,
					name: '张三',
					phone: '13800138000',
					province: '广东省',
					city: '深圳市',
					district: '南山区',
					detail: '科技园南区8栋101',
					isDefault: true
				};
				this.form = { ...address };
			},
			
			// 地区选择改变
			handleRegionChange(e) {
				const [province, city, district] = e.detail.value;
				this.form.province = province;
				this.form.city = city;
				this.form.district = district;
			},
			
			// 默认地址改变
			handleDefaultChange(e) {
				this.form.isDefault = e.detail.value;
			},
			
			// 提交表单
			submitForm() {
				// 表单验证
				if (!this.form.name) {
					uni.showToast({
						title: '请输入收货人姓名',
						icon: 'none'
					});
					return;
				}
				if (!this.form.phone) {
					uni.showToast({
						title: '请输入手机号码',
						icon: 'none'
					});
					return;
				}
				if (!/^1\d{10}$/.test(this.form.phone)) {
					uni.showToast({
						title: '手机号码格式不正确',
						icon: 'none'
					});
					return;
				}
				if (!this.form.province) {
					uni.showToast({
						title: '请选择所在地区',
						icon: 'none'
					});
					return;
				}
				if (!this.form.detail) {
					uni.showToast({
						title: '请输入详细地址',
						icon: 'none'
					});
					return;
				}
				
				// 提交数据
				uni.showLoading({
					title: '保存中...'
				});
				
				// 模拟保存
				setTimeout(() => {
					uni.hideLoading();
					uni.showToast({
						title: '保存成功',
						icon: 'success'
					});
					setTimeout(() => {
						uni.navigateBack();
					}, 1500);
				}, 1000);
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
	
	.form {
		background-color: #fff;
		padding: 0 30rpx;
		margin-top: 20rpx;
	}
	
	.form-item {
		display: flex;
		align-items: center;
		min-height: 100rpx;
		border-bottom: 1rpx solid #eee;
	}
	
	.form-item:last-child {
		border-bottom: none;
	}
	
	.label {
		width: 160rpx;
		font-size: 28rpx;
		color: #333;
	}
	
	input {
		flex: 1;
		height: 100rpx;
		font-size: 28rpx;
	}
	
	.picker {
		flex: 1;
		height: 100rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		font-size: 28rpx;
	}
	
	.placeholder {
		color: #999;
	}
	
	textarea {
		flex: 1;
		height: 160rpx;
		font-size: 28rpx;
		padding: 20rpx 0;
	}
	
	.submit-btn {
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
</style> 