package com.sky.controller.user;

import com.sky.entity.Category;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController("userCategoryController")
@RequestMapping("/user/category")
@Slf4j
@Api("分类相关接口")

public class CategoryController {

    @Autowired
    CategoryService categoryService;
    /**
     * 根据套餐或者菜品进行分类查询
     * @param type 套餐或分类 1or2
     * @return
     */
    @GetMapping("/list")
    public Result<List<Category>> getByType(Integer type){
        log.info("根据套餐或者菜品进行分类查询{}",type);
        List<Category> categories = categoryService.getByType(type);
        return Result.success(categories);
    }
}
