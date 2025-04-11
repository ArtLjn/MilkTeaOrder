package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.OrderItems;
import org.practice.milkteaorderbackend.service.OrderItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemsController {

    @Autowired
    private OrderItemsService orderItemsService;

    @PostMapping("/batch")
    public Result<String> saveOrderItems(@RequestBody List<OrderItems> items) {
        boolean success = orderItemsService.saveOrderItems(items);
        return success ? 
                Result.success("保存成功") : 
                Result.error("保存失败");
    }

    @GetMapping("/order")
    public Result<List<OrderItems>> getOrderItems(@RequestParam Long orderId) {
        List<OrderItems> items = orderItemsService.getOrderItemsByOrderId(orderId);
        return Result.success(items);
    }

    @GetMapping
    public Result<OrderItems> getOrderItem(@RequestParam Long id) {
        OrderItems item = orderItemsService.getOrderItemById(id);
        return item != null ? 
                Result.success(item) : 
                Result.error("未找到订单项");
    }

    @PutMapping
    public Result<String> updateOrderItem(@RequestParam Long id, @RequestBody OrderItems item) {
        item.setId(id);
        boolean success = orderItemsService.updateOrderItem(item);
        return success ? 
                Result.success("更新成功") : 
                Result.error("更新失败");
    }

    @DeleteMapping
    public Result<String> deleteOrderItem(@RequestParam Long id) {
        boolean success = orderItemsService.deleteOrderItem(id);
        return success ? 
                Result.success("删除成功") : 
                Result.error("删除失败");
    }
}