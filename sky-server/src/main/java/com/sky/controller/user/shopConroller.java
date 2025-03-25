package com.sky.controller.user;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.*;
// 设置当前类的名称 防止与admin中的 shopConroller bean 冲突
@RestController("userShopConroller")
@RequestMapping("/user/shop")
@Slf4j
@Api(tags = "店铺相关接口")
public class shopConroller {
    private static final String KEY = "SHOP_STATUS";
    @Autowired
    RedisTemplate redisTemplate;

    /**
     * 返回当前店铺状态
     * @return
     */
    @ApiOperation(value = "返回当前店铺状态")
    @GetMapping("/status")
    public Result<Integer> getStatus(){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Integer status = (Integer) valueOperations.get(KEY);
        log.info("当前店铺状态为{}......",status==1?"营业中":"打烊中");
        return Result.success(status);
    }



}
