package com.example.waimai.controller;

import com.example.waimai.common.Result;
import com.example.waimai.entity.Cart;
import com.example.waimai.entity.Order;
import com.example.waimai.entity.OrderItem;
import com.example.waimai.entity.User;
import com.example.waimai.repository.*;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Resource
    private OrderRepository orderRepo;
    @Resource
    private OrderItemRepository orderItemRepo;
    @Resource
    private CartRepository cartRepo;
    @Resource
    private ProductRepository productRepo;
    @Resource
    private UserRepository userRepo;

    // 提交订单（下单）
    @PostMapping("/submit")
    public Result<?> submit(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) return Result.fail("未登录");

        User user = userRepo.findByPhone("13800000000"); // 临时模拟
        List<Cart> carts = cartRepo.findByUid(user.getUid());
        if (carts.isEmpty()) return Result.fail("购物车是空的");

        // 创建订单
        Order order = new Order();
        order.setOid(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setUid(user.getUid());
        order.setMid("M001"); // 模拟同一家店
        order.setAddress("测试地址");
        order.setOstate("待接单");
        order.setPaystate("已支付");
        order.setOrderTime(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> items = new ArrayList<>();

        for (Cart cart : carts) {
            OrderItem item = new OrderItem();
            item.setItemId(UUID.randomUUID().toString().replace("-", "").substring(0, 14));
            item.setOid(order.getOid());
            item.setPid(cart.getPid());
            item.setNum(cart.getBuyNum());

            // 查商品价格计算总价
            var product = productRepo.findById(cart.getPid()).orElse(null);
            if (product != null) {
                item.setItemPrice(product.getPrice());
                total = total.add(product.getPrice().multiply(new BigDecimal(cart.getBuyNum())));
            }
            items.add(item);
        }

        order.setTotalAmount(total);
        orderRepo.save(order);
        orderItemRepo.saveAll(items);
        cartRepo.deleteByUid(user.getUid()); // 清空购物车

        // 模拟：3秒后商家自动出餐
        new Thread(() -> {
            try { Thread.sleep(3000); } catch (InterruptedException ignored) {}
            Order o = orderRepo.findById(order.getOid()).orElse(null);
            if (o != null && "待接单".equals(o.getOstate())) {
                o.setOstate("商家已出餐");
                orderRepo.save(o);
            }
        }).start();

        return Result.ok("下单成功");
    }

    // 获取用户的所有订单
    @GetMapping("/my")
    public Result<List<Order>> myOrders(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) return Result.fail("未登录");

        User user = userRepo.findByPhone("13800000000"); // 临时模拟
        return Result.ok(orderRepo.findByUidOrderByOrderTimeDesc(user.getUid()));
    }
    // ================= 骑手端接口 =================
    @Resource
    private com.example.waimai.repository.RiderRepository riderRepo;

    // 1. 获取可抢订单列表（状态为"商家已出餐"且没有被骑手接单）
    @GetMapping("/grab-list")
    public Result<List<Order>> grabList() {
        return Result.ok(orderRepo.findByOstateOrderByOrderTimeDesc("商家已出餐"));
    }

    // 2. 抢单
    @PostMapping("/grab/{oid}")
    public Result<?> grabOrder(@PathVariable String oid, @RequestHeader(value = "Authorization") String token) {
        // 为了演示方便，这里直接根据写死的骑手 R001 去抢
        com.example.waimai.entity.Rider rider = riderRepo.findById("R001").orElse(null);
        if (rider == null) return Result.fail("请先登录骑手账号");

        // 执行乐观锁更新（只有状态正确且rid为空才能更新成功）
        int rows = orderRepo.grabOrder(oid, rider.getRid());

        if (rows == 0) {
            return Result.fail("手慢了，订单已被其他骑手抢走！");
        }

        // 抢单成功，生成取餐码
        Order order = orderRepo.findById(oid).get();
        order.setFetchcode(String.valueOf((int)((Math.random() * 900000) + 100000))); // 生成6位随机取餐码
        orderRepo.save(order);

        return Result.ok("抢单成功！您的取餐码是：" + order.getFetchcode());
    }
    // 3. 获取骑手当前的配送订单（状态为"骑手已接单"）
    @GetMapping("/rider-orders")
    public Result<List<Order>> getRiderOrders() {
        // 简化：直接查 R001 骑手的订单
        List<Order> orders = orderRepo.findAll().stream()
                .filter(o -> "R001".equals(o.getRid()) && "骑手已接单".equals(o.getOstate()))
                .collect(java.util.stream.Collectors.toList());
        return Result.ok(orders);
    }
}