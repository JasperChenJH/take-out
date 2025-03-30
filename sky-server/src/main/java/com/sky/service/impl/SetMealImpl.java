package com.sky.service.impl;

import com.sky.entity.Setmeal;
import com.sky.mapper.SetMealMapper;
import com.sky.service.SetMealService;
import com.sky.vo.DishItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SetMealImpl implements SetMealService {
    @Autowired
    SetMealMapper setMealMapper;
    @Override
    public List<Setmeal> getByCategoryId(Integer categoryId) {
        List<Setmeal> list = setMealMapper.getByCategoryId(categoryId);
        return list;
    }

    @Override
    public List<DishItemVO> getBySetMealIdForDish(Long id) {
        List<DishItemVO> dishItemVOList = setMealMapper.getBySetMealIdForDish(id);
        return dishItemVOList;
    }
}
