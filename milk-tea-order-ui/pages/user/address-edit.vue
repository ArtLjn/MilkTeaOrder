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
				<picker mode="multiSelector" @change="handleRegionChange" @columnchange="handleColumnChange" :value="regionIndex" :range="regionColumns">
					<view class="picker">
						<text v-if="form.province && form.city && form.district">{{form.province}} {{form.city}} {{form.district}}</text>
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
	import { city } from '@/util/city.js'
	
	export default {
		data() {
			return {
				id: null,
				region: [],
				regionIndex: [0, 0, 0],
				regionColumns: [[], [], []],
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
				this.getAddressDetail();
			}
			// 初始化地区选择器数据
			this.region = city;
			this.initRegionData();
		},
		methods: {
			// 初始化地区数据
			initRegionData() {
				try {
					// 第一列：省份
					this.regionColumns[0] = this.region.map(item => item.name);
					
					// 第二列：城市
					if (this.region[0] && this.region[0].city) {
						this.regionColumns[1] = this.region[0].city.map(item => item.name);
					}
					
					// 第三列：区县
					if (this.region[0] && this.region[0].city && this.region[0].city[0]) {
						this.regionColumns[2] = this.region[0].city[0].area || [];
					}
				} catch (error) {
					console.error('初始化地区数据失败:', error);
					uni.showToast({
						title: '地区数据加载失败',
						icon: 'none'
					});
				}
			},
			
			// 列改变时触发
			handleColumnChange(e) {
				try {
					const { column, value } = e.detail;
					
					if (column === 0) {
						// 省份改变，更新城市列表
						this.regionIndex[0] = value;
						this.regionIndex[1] = 0;
						this.regionIndex[2] = 0;
						
						if (this.region[value] && this.region[value].city) {
							this.regionColumns[1] = this.region[value].city.map(item => item.name);
							this.regionColumns[2] = this.region[value].city[0].area || [];
						}
					} else if (column === 1) {
						// 城市改变，更新区县列表
						this.regionIndex[1] = value;
						this.regionIndex[2] = 0;
						
						if (this.region[this.regionIndex[0]] && 
							this.region[this.regionIndex[0]].city[value]) {
							this.regionColumns[2] = this.region[this.regionIndex[0]].city[value].area || [];
						}
					} else {
						// 区县改变
						this.regionIndex[2] = value;
					}
				} catch (error) {
					console.error('地区选择器列改变处理失败:', error);
					uni.showToast({
						title: '地区选择失败',
						icon: 'none'
					});
				}
			},
			
			// 地区选择改变
			handleRegionChange(e) {
				try {
					const [provinceIndex, cityIndex, districtIndex] = e.detail.value;
					
					const province = this.region[provinceIndex];
					const city = province.city[cityIndex];
					const district = city.area[districtIndex];
					
					if (province && city && district) {
						this.form.province = province.name;
						this.form.city = city.name;
						this.form.district = district;
					} else {
						throw new Error('地区数据不完整');
					}
				} catch (error) {
					console.error('地区选择处理失败:', error);
					uni.showToast({
						title: '地区选择失败',
						icon: 'none'
					});
				}
			},
			
			// 获取地址详情
			getAddressDetail() {
				uni.showLoading({
					title: '加载中...'
				});
				
				uni.request({
					url: `/api/addresses/detail?id=${this.id}`,
					method: 'GET',
					success: (res) => {
						uni.hideLoading();
						if (res.data.code === 200) {
							const address = res.data.data;
							// 将snake_case转为camelCase
							this.form = {
								name: address.name,
								phone: address.phone,
								province: address.province,
								city: address.city,
								district: address.district,
								detail: address.detail,
								isDefault: address.is_default
							};
							
							// 根据地址信息找到对应的地区索引
							const provinceIndex = this.region.findIndex(p => p.name === address.province);
							if (provinceIndex !== -1) {
								const cityIndex = this.region[provinceIndex].city.findIndex(c => c.name === address.city);
								if (cityIndex !== -1) {
									const districtIndex = this.region[provinceIndex].city[cityIndex].area.findIndex(d => d === address.district);
									if (districtIndex !== -1) {
										this.regionIndex = [provinceIndex, cityIndex, districtIndex];
										// 更新选择器数据
										this.regionColumns[1] = this.region[provinceIndex].city.map(item => item.name);
										this.regionColumns[2] = this.region[provinceIndex].city[cityIndex].area;
									}
								}
							}
						} else {
							uni.showToast({
								title: res.data.message || '获取地址详情失败',
								icon: 'none'
							});
						}
					},
					fail: () => {
						uni.hideLoading();
						uni.showToast({
							title: '网络错误，请稍后重试',
							icon: 'none'
						});
					}
				});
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
				
				// 构造请求数据
				const requestData = {
					user_id: uni.getStorageSync('user').id,
					name: this.form.name,
					phone: this.form.phone,
					province: this.form.province,
					city: this.form.city,
					district: this.form.district,
					detail: this.form.detail,
					is_default: this.form.isDefault
				};
				
				// 根据是否有id决定是新增还是更新
				const url = this.id ? `/api/addresses/update?id=${this.id}` : '/api/addresses/add';
				const method = this.id ? 'PUT' : 'POST';
				
				// 发送请求
				uni.request({
					url: url,
					method: method,
					data: requestData,
					success: (res) => {
						uni.hideLoading();
						if (res.data.code === 200) {
							uni.showToast({
								title: '保存成功',
								icon: 'success'
							});
							setTimeout(() => {
								uni.navigateBack();
							}, 1500);
						} else {
							uni.showToast({
								title: res.data.message || '保存失败',
								icon: 'none'
							});
						}
					},
					fail: () => {
						uni.hideLoading();
						uni.showToast({
							title: '网络错误，请稍后重试',
							icon: 'none'
						});
					}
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