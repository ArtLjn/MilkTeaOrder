<template>
  <view class="cart-container">
    <!-- 购物车为空时显示 -->
    <view v-if="cartItems.length === 0" class="empty-cart">
      <image src="/static/images/empty-cart.png" mode="aspectFit" class="empty-image"></image>
      <text class="empty-text">购物车还是空的</text>
      <button class="go-shopping" @click="goToMenu">去点单</button>
    </view>

    <!-- 购物车列表 -->
    <view v-else class="cart-list">
      <view v-for="(item, index) in cartItems" :key="index" class="cart-item">
        <view class="item-left">
          <checkbox :checked="item.selected" @click.stop="toggleSelect(index)" />
          <image :src="item.product.image" mode="aspectFill" class="item-image" @click="goToDetail(item)"></image>
        </view>
        <view class="item-right" @click="goToDetail(item)">
          <view class="item-info">
            <text class="item-name">{{ item.product.name }}</text>
            <text class="item-specs">{{ item.temperature }} / {{ item.sweetness }} / {{ item.spec.name }}</text>
            <text class="item-price">¥{{ item.spec.price }}</text>
          </view>
          <view class="item-actions" @click.stop>
            <view class="quantity-control">
              <text class="minus" @click="decreaseQuantity(index)">-</text>
              <text class="quantity">{{ item.quantity }}</text>
              <text class="plus" @click="increaseQuantity(index)">+</text>
            </view>
          </view>
        </view>
      </view>
    </view>

    <!-- 底部结算栏 -->
    <view v-if="cartItems.length > 0" class="settlement-bar">
      <view class="total-info">
        <text>合计：</text>
        <text class="total-price">¥{{ totalPrice }}</text>
      </view>
	  <button class="delete-all" @click="deleteAll">清空所有</button>
      <button class="checkout-btn" @click="checkout">结算({{ selectedCount }})</button>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      cartItems: []
    }
  },
  computed: {
    totalPrice() {
      return this.cartItems
        .filter(item => item.selected)
        .reduce((total, item) => total + (item.spec.price * item.quantity), 0)
        .toFixed(2)
    },
    selectedCount() {
      return this.cartItems.filter(item => item.selected).length
    }
  },
  methods: {
    async fetchCartList() {
      try {
        const userId = uni.getStorageSync('user').id
        if (!userId) {
          uni.showToast({
            title: '请先登录',
            icon: 'none'
          })
          return
        }

        const response = await uni.request({
          url: '/api/cart/list',
          method: 'GET',
          data: {
            userId: userId
          }
        })

        if (response.statusCode === 200 && response.data.code === 200) {
          this.cartItems = response.data.data.map(item => ({
            ...item,
            selected: true
          }))
        } else {
          uni.showToast({
            title: response.data.message || '获取购物车失败',
            icon: 'none'
          })
        }
      } catch (error) {
        console.error('获取购物车失败:', error)
        uni.showToast({
          title: '获取购物车失败',
          icon: 'none'
        })
      }
    },
    async updateCartQuantity(index, newQuantity) {
      try {
        const item = this.cartItems[index]
        const response = await uni.request({
          url: '/api/cart/update',
          method: 'PUT',
          data: {
            id: item.id,
            quantity: newQuantity
          }
        })

        if (response.statusCode === 200 && response.data.code === 200) {
          item.quantity = newQuantity
        } else {
          uni.showToast({
            title: response.data.message || '更新数量失败',
            icon: 'none'
          })
        }
      } catch (error) {
        console.error('更新数量失败:', error)
        uni.showToast({
          title: '更新数量失败',
          icon: 'none'
        })
      }
    },
    toggleSelect(index) {
      this.cartItems[index].selected = !this.cartItems[index].selected
    },
    increaseQuantity(index) {
      const newQuantity = this.cartItems[index].quantity + 1
      this.updateCartQuantity(index, newQuantity)
    },
    decreaseQuantity(index) {
      if (this.cartItems[index].quantity > 1) {
        const newQuantity = this.cartItems[index].quantity - 1
        this.updateCartQuantity(index, newQuantity)
      } else {
        uni.showModal({
          title: '提示',
          content: '确定要删除该商品吗？',
          success: async (res) => {
            if (res.confirm) {
              try {
                const item = this.cartItems[index]
                const response = await uni.request({
                  url: '/api/cart/delete?id=' + item.id,
                  method: 'DELETE'
                })

                if (response.statusCode === 200 && response.data.code === 200) {
                  this.cartItems.splice(index, 1)
                  uni.showToast({
                    title: '删除成功',
                    icon: 'success'
                  })
                } else {
                  uni.showToast({
                    title: response.data.message || '删除失败',
                    icon: 'none'
                  })
                }
              } catch (error) {
                console.error('删除商品失败:', error)
                uni.showToast({
                  title: '删除失败',
                  icon: 'none'
                })
              }
            }
          }
        })
      }
    },
    goToMenu() {
      uni.switchTab({
        url: '/pages/menu/menu'
      })
    },
    checkout() {
      if (this.selectedCount === 0) {
        uni.showToast({
          title: '请选择商品',
          icon: 'none'
        })
        return
      }
      
      const selectedItems = this.cartItems.filter(item => item.selected)
      // 格式化商品信息，确保包含confirm页面需要的所有字段
      const formattedItems = selectedItems.map(item => ({
        product: {
          id: item.productId,
          name: item.product.name,
          image: item.product.image
        },
        specs: {
          size: item.specId,
          sizeName: item.spec.name,
          price: item.spec.price,
          temperature: item.temperature,
          sugar: item.sweetness
        },
        quantity: item.quantity
      }))
      
      uni.navigateTo({
        url: '/pages/order/confirm?orderInfo=' + encodeURIComponent(JSON.stringify(formattedItems))
      })
    },
    goToDetail(item) {
      const specs = {
        cartId: item.id,
        temperature: item.temperature,
        sweetness: item.sweetness,
        size: item.specId,
        quantity: item.quantity
      }
      uni.navigateTo({
        url: `/pages/product/detail?id=${item.productId}&cartId=${item.id}&specs=${encodeURIComponent(JSON.stringify(specs))}`
      })
    },
    async deleteAll() {
      try {
        const userId = uni.getStorageSync('user').id;
        if (!userId) {
          uni.showToast({
            title: '请先登录',
            icon: 'none'
          });
          return;
        }

        uni.showModal({
          title: '提示',
          content: '确定要清空购物车吗？',
          success: async (res) => {
            if (res.confirm) {
              const response = await uni.request({
                url: '/api/cart/clear?userId=' + userId,
                method: 'DELETE'
              });

              if (response.statusCode === 200 && response.data.code === 200) {
                this.cartItems = [];
                uni.showToast({
                  title: '清空成功',
                  icon: 'success'
                });
              } else {
                uni.showToast({
                  title: response.data.message || '清空失败',
                  icon: 'none'
                });
              }
            }
          }
        });
      } catch (error) {
        console.error('清空购物车失败:', error);
        uni.showToast({
          title: '清空失败',
          icon: 'none'
        });
      }
    }
  },
  onShow() {
    this.fetchCartList()
  }
}
</script>

<style lang="scss">
.cart-container {
  min-height: 100vh;
  background-color: #f8f8f8;
  padding-bottom: 120rpx;
}

.empty-cart {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding-top: 200rpx;

  .empty-image {
    width: 240rpx;
    height: 240rpx;
    margin-bottom: 40rpx;
  }

  .empty-text {
    color: #999;
    font-size: 32rpx;
    margin-bottom: 40rpx;
  }

  .go-shopping {
    background-color: #FF6B81;
    color: #fff;
    border-radius: 40rpx;
    padding: 24rpx 80rpx;
    font-size: 32rpx;
    box-shadow: 0 4rpx 12rpx rgba(255, 107, 129, 0.3);
  }
}

.cart-list {
  padding: 20rpx;
}

.cart-item {
  display: flex;
  background-color: #fff;
  border-radius: 16rpx;
  padding: 24rpx;
  margin-bottom: 24rpx;
  box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.04);

  .item-left {
    display: flex;
    align-items: center;
    margin-right: 24rpx;

    .item-image {
      width: 140rpx;
      height: 140rpx;
      border-radius: 12rpx;
      margin-left: 24rpx;
      box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.1);
      transition: opacity 0.2s;
      &:hover {
        opacity: 0.8;
      }
    }
  }

  .item-right {
    flex: 1;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    cursor: pointer;

    .item-info {
      .item-name {
        font-size: 32rpx;
        color: #333;
        margin-bottom: 12rpx;
        font-weight: 500;
      }

      .item-specs {
        font-size: 28rpx;
        color: #999;
        margin-bottom: 12rpx;
      }

      .item-price {
        font-size: 36rpx;
        color: #FF6B81;
        font-weight: bold;
      }
    }

    .item-actions {
      display: flex;
      justify-content: flex-end;

      .quantity-control {
        display: flex;
        align-items: center;
        background-color: #f5f5f5;
        border-radius: 36rpx;
        padding: 6rpx;
        box-shadow: 0 2rpx 6rpx rgba(0, 0, 0, 0.05);

        text {
          width: 60rpx;
          height: 60rpx;
          line-height: 60rpx;
          text-align: center;
          font-size: 32rpx;
        }

        .minus, .plus {
          background-color: #fff;
          border-radius: 50%;
          box-shadow: 0 2rpx 6rpx rgba(0, 0, 0, 0.1);
        }

        .quantity {
          color: #333;
          font-weight: 500;
        }
      }
    }
  }
}

.settlement-bar {
  position: fixed;
  bottom: 100rpx;
  left: 0;
  right: 0;
  height: 100rpx;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 40rpx;
  box-shadow: 0 -4rpx 16rpx rgba(0, 0, 0, 0.08);
  z-index: 100;

  .total-info {
    display: flex;
    align-items: center;
    font-size: 28rpx;
    color: #333;
    margin-right: 20rpx;

    .total-price {
      color: #FF6B81;
      font-size: 32rpx;
      font-weight: bold;
      margin-left: 8rpx;
    }
  }

  .delete-all {
    background-color: #FFE4E1;
    color: #FF6B81;
    border-radius: 26rpx;
    padding: 8rpx 20rpx;
    font-size: 28rpx;
    margin-right: 20rpx;
    box-shadow: 0 2rpx 6rpx rgba(255, 107, 129, 0.1);
    border: 1rpx solid #FF6B81;
  }

  .checkout-btn {
    background-color: #FF6B81;
    color: #fff;
    border-radius: 26rpx;
    padding: 8rpx 20rpx;
    font-size: 28rpx;
    font-weight: 500;
    box-shadow: 0 4rpx 12rpx rgba(255, 107, 129, 0.3);
    min-width: 160rpx;
    text-align: center;
  }
}
</style>
