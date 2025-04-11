package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.Address;
import org.practice.milkteaorderbackend.mapper.AddressMapper;
import org.practice.milkteaorderbackend.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressMapper addressMapper;

    @Override
    public List<Address> getUserAddresses(int userId) {
        return addressMapper.findByUserId(userId);
    }

    @Override
    public Address getAddressById(int id) {
        return addressMapper.findById(id);
    }

    @Override
    @Transactional
    public Address addAddress(Address address) {
        // 如果是设置为默认地址，需要先清除其他默认地址
        if (address.is_default()) {
            addressMapper.clearDefaultAddress(address.getUser_id());
        }
        addressMapper.insert(address);
        return address;
    }

    @Override
    @Transactional
    public Address updateAddress(Address address) {
        // 如果是设置为默认地址，需要先清除其他默认地址
        if (address.is_default()) {
            addressMapper.clearDefaultAddress(address.getUser_id());
        }
        addressMapper.update(address);
        return address;
    }

    @Override
    @Transactional
    public void deleteAddress(int id) {
        addressMapper.deleteById(id);
    }

    @Override
    @Transactional
    public Address setDefaultAddress(int userId, int addressId) {
        // 清除该用户的所有默认地址
        addressMapper.clearDefaultAddress(userId);
        
        // 设置新的默认地址
        Address address = addressMapper.findById(addressId);
        if (address != null && address.getUser_id() == userId) {
            address.set_default(true);
            addressMapper.update(address);
            return address;
        }
        return null;
    }

    @Override
    public Address getDefaultAddress(int userId) {
        return addressMapper.findDefaultAddress(userId);
    }
} 