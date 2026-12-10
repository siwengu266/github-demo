package com.example.waimai.controller;

import com.example.waimai.common.Result;
import com.example.waimai.entity.Merchant;
import com.example.waimai.entity.Product;
import com.example.waimai.repository.MerchantRepository;
import com.example.waimai.repository.ProductRepository;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchant")
public class MerchantController {

    @Resource
    private MerchantRepository merchantRepo;

    @Resource
    private ProductRepository productRepo;

    // 获取商家列表
    @GetMapping("/list")
    public Result<List<Merchant>> list() {
        return Result.ok(merchantRepo.findAll());
    }

    // 获取某个商家的餐品
    @GetMapping("/{mid}/products")
    public Result<List<Product>> getProducts(@PathVariable String mid) {
        return Result.ok(productRepo.findByMid(mid));
    }
}