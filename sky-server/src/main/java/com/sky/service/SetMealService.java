package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

public interface SetMealService {
    List<Setmeal> getByCategoryId(Integer categoryId);

    List<DishItemVO> getBySetMealIdForDish(Long id);

    PageResult page(SetmealPageQueryDTO setmealPageQueryDTO);

    void update(SetmealDTO setmealDTO);

    SetmealVO getById(Long id);

    void startOrStop(Integer status,Long id);

    void add(SetmealDTO setmealDTO);

    void delete(List<Long> ids);
}
