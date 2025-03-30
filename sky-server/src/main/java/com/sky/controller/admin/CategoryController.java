package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminCategoryController")
@RequestMapping("/admin/category")
@Slf4j
@Api(tags = "菜品分类相关接口")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    /**
     * 分页查询菜品分类
     * @param categoryPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "分页查询菜品分类")
    public Result<PageResult> page(CategoryPageQueryDTO categoryPageQueryDTO){
        log.info("分页查询菜品分类");
        PageResult result =  categoryService.pageQuery(categoryPageQueryDTO);
        return Result.success(result);
    }

    /**
     * 新增菜品
     * @param categoryDTO
     * @return
     */
    @ApiOperation(value = "新增菜品或种类")
    @PostMapping
    public Result save(@RequestBody CategoryDTO categoryDTO){
        categoryService.insert(categoryDTO);
        return Result.success();

    }
    @ApiOperation(value = "启用禁用状态")
    @PostMapping("/status/{status}")
    public Result startOrStop(@PathVariable Integer status,Long id){
        log.info("启用禁用员工账号{},{}",status,id);
        categoryService.startOrStop(status,id);
        return Result.success();
    }

    /**
     * 修改分类
     * @param categoryDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "套餐修改")
    public Result update(@RequestBody CategoryDTO categoryDTO){
        log.info("修改套餐分类{}",categoryDTO);
        categoryService.update(categoryDTO);
        return Result.success();

    }

    /**
     * 删除分类
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "删除分类")
    public Result delete(Long id){
        log.info("删除分类根据id{}",id);
        categoryService.delete(id);
        return Result.success();
    }
    /**
     * 根据分类查询查询套餐或菜品
     */
    @GetMapping("/list")
    @ApiOperation(value = "根据类型查询分类")
    public Result<List<Category>> getByType(Integer type){
        log.info("根据类型查询分类{}",type);
        List<Category> categoryList = categoryService.getByType(type);
        return Result.success(categoryList);
    }

}
