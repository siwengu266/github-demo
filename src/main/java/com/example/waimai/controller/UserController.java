package com.example.waimai.controller;

import com.example.waimai.common.Result;
import com.example.waimai.entity.User;
import com.example.waimai.repository.UserRepository;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Resource
    private UserRepository userRepo;

    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        String password = body.get("password");
        String code = body.get("code");

        // 1. 模拟验证码校验
        if (!"123456".equals(code)) {
            return Result.fail("验证码错误（模拟固定 123456）");
        }

        // 2. 查询用户
        User user = userRepo.findByPhone(phone);
        if (user == null) {
            return Result.fail("用户不存在，请先注册");
        }
        if (!user.getPassword().equals(password)) {
            return Result.fail("密码错误");
        }

        // 3. 生成 Token 并返回
        String token = UUID.randomUUID().toString().replace("-", "");
        user.setToken(token);
        userRepo.save(user);

        // 把 token 和用户信息返回给前端
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("uid", user.getUid());
        data.put("uname", user.getUname());

        return Result.ok(data);
    }
    // ================= 骑手登录 =================
    @Resource
    private com.example.waimai.repository.RiderRepository riderRepo;

    @PostMapping("/rider/login")
    public Result<?> riderLogin(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        String password = body.get("password");
        String code = body.get("code");

        if (!"123456".equals(code)) return Result.fail("验证码错误");

        com.example.waimai.entity.Rider rider = riderRepo.findByPhone(phone);
        if (rider == null) return Result.fail("骑手不存在");
        if (!rider.getPassword().equals(password)) return Result.fail("密码错误");

        String token = UUID.randomUUID().toString().replace("-", "");
        rider.setToken(token);
        riderRepo.save(rider);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("rid", rider.getRid());
        data.put("uname", "骑手-" + rider.getPhone());

        return Result.ok(data);
    }
}