package com.example.waimai.controller;

import com.example.waimai.common.Result;
import com.example.waimai.entity.Cart;
import com.example.waimai.entity.User;
import com.example.waimai.repository.CartRepository;
import com.example.waimai.repository.UserRepository;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Resource
    private CartRepository cartRepo;

    @Resource
    private UserRepository userRepo;

    // 获取当前用户的购物车
    @GetMapping("/list")
    public Result<List<Cart>> list(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) return Result.fail("未登录");

        // 简单用 token 查用户
        User user = userRepo.findByPhone("13800000000"); // 临时模拟：你可以改成根据 token 查询
        return Result.ok(cartRepo.findByUid(user.getUid()));
    }

    // 添加到购物车
    @PostMapping("/add")
    public Result<?> add(@RequestBody Map<String, String> body, @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) return Result.fail("未登录");

        String pid = body.get("pid");
        User user = userRepo.findByPhone("13800000000"); // 临时模拟

        Cart cart = cartRepo.findByUidAndPid(user.getUid(), pid);
        if (cart == null) {
            cart = new Cart();
            cart.setCartId(UUID.randomUUID().toString().replace("-", "").substring(0, 14));
            cart.setUid(user.getUid());
            cart.setPid(pid);
            cart.setBuyNum(1);
        } else {
            cart.setBuyNum(cart.getBuyNum() + 1);
        }
        cartRepo.save(cart);
        return Result.ok("已加入购物车");
    }
}