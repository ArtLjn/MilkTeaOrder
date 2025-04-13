package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.Address;
import org.practice.milkteaorderbackend.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/list")
    public Result<List<Address>> getUserAddresses(@RequestParam("userId") int userId) {
        List<Address> addresses = addressService.getUserAddresses(userId);
        return Result.success(addresses);
    }

    @GetMapping("/detail")
    public Result<Address> getAddress(@RequestParam("id") int id) {
        Address address = addressService.getAddressById(id);
        if (address != null) {
            return Result.success(address);
        }
        return Result.error("地址不存在");
    }

    @PostMapping("/add")
    public Result<Address> addAddress(@RequestBody Address address) {
        try {
            Address savedAddress = addressService.addAddress(address);
            return Result.success(savedAddress);
        } catch (Exception e) {
            return Result.error("添加地址失败：" + e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result<Address> updateAddress(@RequestParam("id") int id, @RequestBody Address address) {
        try {
            address.setId(id);
            Address updatedAddress = addressService.updateAddress(address);
            if (updatedAddress != null) {
                return Result.success(updatedAddress);
            }
            return Result.error("地址不存在");
        } catch (Exception e) {
            return Result.error("更新地址失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    public Result<Void> deleteAddress(@RequestParam("id") int id) {
        try {
            addressService.deleteAddress(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error("删除地址失败：" + e.getMessage());
        }
    }

    @PutMapping("/setDefault")
    public Result<Address> setDefaultAddress(
            @RequestParam("userId") int userId,
            @RequestParam("addressId") int addressId) {
        try {
            Address address = addressService.setDefaultAddress(userId, addressId);
            if (address != null) {
                return Result.success(address);
            }
            return Result.error("设置默认地址失败：地址不存在或不属于该用户");
        } catch (Exception e) {
            return Result.error("设置默认地址失败：" + e.getMessage());
        }
    }

    @GetMapping("/default")
    public Result<Address> getDefaultAddress(@RequestParam("userId") int userId) {
        Address address = addressService.getDefaultAddress(userId);
        if (address != null) {
            return Result.success(address);
        }
        return Result.error("未找到默认地址");
    }
} 