package com.sky.service;

import com.sky.entity.Setmeal;
import com.sky.vo.DishItemVO;

import java.util.List;

public interface SetMealService {
    List<Setmeal> getByCategoryId(Integer categoryId);

    List<DishItemVO> getBySetMealIdForDish(Long id);
}
