package com.sky.controller.user;

import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.SetMealService;
import com.sky.vo.DishItemVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/user/setmeal")
@RestController
@Api(tags = "套餐相关接口")
@Slf4j
public class SetMealController {
    @Autowired
    SetMealService setMealService;
    @GetMapping("/list")
    @ApiOperation(value = "根据分类id查询套餐")
    @Cacheable(cacheNames = "setmealCache",key = "#categoryId")
    public Result<List<Setmeal>> getByCategoryId(Integer categoryId){
        log.info("根据分类id查询套餐{}",categoryId);
        List<Setmeal> setMealList =  setMealService.getByCategoryId(categoryId);
        return Result.success(setMealList);
    }

    /**
     * 根据套餐id查询包含的菜品
     * @param id
     * @return
     */
    @GetMapping("/dish/{id}")
    @ApiOperation("根据套餐id查询包含的菜品")
   public Result<List<DishItemVO>>getBySetMealId(@PathVariable Long id){
        log.info("根据套餐id查询包含的菜品{}",id);
        List<DishItemVO> dishItemVOList = setMealService.getBySetMealIdForDish(id);
        return Result.success(dishItemVOList);
   }

}
