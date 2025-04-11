package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.Address;
import java.util.List;

public interface AddressService {
    /**
     * 获取用户的所有地址
     */
    List<Address> getUserAddresses(int userId);

    /**
     * 获取地址详情
     */
    Address getAddressById(int id);

    /**
     * 添加新地址
     */
    Address addAddress(Address address);

    /**
     * 更新地址
     */
    Address updateAddress(Address address);

    /**
     * 删除地址
     */
    void deleteAddress(int id);

    /**
     * 设置默认地址
     */
    Address setDefaultAddress(int userId, int addressId);

    /**
     * 获取用户的默认地址
     */
    Address getDefaultAddress(int userId);
} 