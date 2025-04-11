package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.Cart;
import org.practice.milkteaorderbackend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Result<Boolean> addToCart(@RequestBody Cart cart) {
        boolean result = cartService.addToCart(cart);
        return result ? Result.success(true) : Result.error("添加购物车失败");
    }

    @PutMapping("/update")
    public Result<Boolean> updateCart(@RequestBody Cart cart) {
        boolean result = cartService.updateCart(cart);
        return result ? Result.success(true) : Result.error("更新购物车失败");
    }

    @DeleteMapping("/delete")
    public Result<Boolean> deleteFromCart(@RequestParam Long id) {
        boolean result = cartService.deleteFromCart(id);
        return result ? Result.success(true) : Result.error("删除购物车失败");
    }

    @GetMapping("/detail")
    public Result<Cart> getCartDetail(@RequestParam Long id) {
        Cart cart = cartService.getCartDetail(id);
        return cart != null ? Result.success(cart) : Result.error("购物车项不存在");
    }

    @GetMapping("/list")
    public Result<List<Cart>> getUserCartList(@RequestParam Long userId) {
        List<Cart> cartList = cartService.getUserCartList(userId);
        return Result.success(cartList);
    }

    @DeleteMapping("/clear")
    public Result<Boolean> clearUserCart(@RequestParam Long userId) {
        boolean result = cartService.clearUserCart(userId);
        return result ? Result.success(true) : Result.error("清空购物车失败");
    }
} 