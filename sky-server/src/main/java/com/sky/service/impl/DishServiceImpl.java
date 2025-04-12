package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetMealDishMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

@Service
@Slf4j
public class DishServiceImpl implements DishService {
    @Autowired
    RedisTemplate redisTemplate = new RedisTemplate<>();
    @Autowired
    DishMapper dishMapper;
    @Autowired
    DishFlavorMapper dishFlavorMapper;
    @Autowired
    SetMealDishMapper setMealDishMapper;
    @Transactional
    @Override
    /**
     * 保存菜品和口味
     */
    public void saveWithFlavor(DishDTO dishDTO) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO,dish);
        dish.setStatus(StatusConstant.DISABLE);
        dish.setUpdateTime(LocalDateTime.now());
        dish.setCreateTime(LocalDateTime.now());
        dish.setCreateUser(BaseContext.getCurrentId());
        dish.setUpdateUser(BaseContext.getCurrentId());
        dishMapper.insert(dish);
        //获取插入的菜品id
        Long id = dish.getId();

        List<DishFlavor> flavors = dishDTO.getFlavors();
        if (flavors!=null&&flavors.size()!=0){
            flavors.forEach(new Consumer<DishFlavor>() {
                @Override
                public void accept(DishFlavor dishFlavor) {
                    dishFlavor.setDishId(id);
                }
            });
            dishFlavorMapper.insertBatch(flavors);
        }
    }

    /**
     * 分页查询菜品
     * @param dishPageQueryDTO
     * @return
     */

    @Override
    public PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(),dishPageQueryDTO.getPageSize());
        Page<DishVO> page = dishMapper.pageQuery(dishPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 批量删除
     * @param ids
     */
    @Transactional
    @Override
    public void deleteBatch(List<Long> ids) {
        //1.判断当前菜品是否能够删除 是否在售卖中
        ids.forEach(id->{
            Dish dish = dishMapper.getById(id);
            Integer status = dish.getStatus();
            if(status==1){
                throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
            }
        });
        //2.当前菜品是否被套餐关联
        List<Long> list = setMealDishMapper.getSetMealIdsByDishIds(ids);
        if(!list.isEmpty()){
            throw new DeletionNotAllowedException(MessageConstant.CATEGORY_BE_RELATED_BY_SETMEAL);
        }

        //3.进行删除菜品数据
        ids.forEach(id->{
            dishMapper.deleteById(id);
            //4.删除口味数据
            dishFlavorMapper.deleteByDishId(id);
        });



    }

    @Override
    public void startOrStop(Integer status,Long id) {
        Dish dish = new Dish();
        dish.setUpdateUser(BaseContext.getCurrentId());
        dish.setUpdateTime(LocalDateTime.now());
        dish.setStatus(status);
        dish.setId(id);
        dishMapper.update(dish);
    }
    @Transactional
    @Override
    public DishVO getByid(Long id) {
        DishVO dishVO = new DishVO();
        Dish dish = new Dish();
        dish = dishFlavorMapper.getById(id);
        BeanUtils.copyProperties(dish,dishVO);
        List<DishFlavor> dishFlavors = dishFlavorMapper.getByDishId(id);
        dishVO.setFlavors(dishFlavors);
        return dishVO;
    }
    @Transactional
    @Override
    public void update(DishDTO dishDTO) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO,dish);
        dish.setUpdateUser(BaseContext.getCurrentId());
        dish.setUpdateTime(LocalDateTime.now());
        dishMapper.update(dish);
        List<DishFlavor> flavors = dishDTO.getFlavors();
        //先删除原有口味数据
        dishFlavorMapper.deleteByDishId(dishDTO.getId());
        if(!flavors.isEmpty()){
            // 如果有额外添加的数据就对数据进行添加 和 设置菜品的dishId值
            flavors.forEach(dishFlavor -> {
                dishFlavor.setDishId(dishDTO.getId());
            });
            dishFlavorMapper.insertBatch(flavors);
        }

    }
    @Transactional
    @Override
    public List<DishVO> getByCategoryId(Integer categoryId) {
        // 构造redis key 规则: dish_id
        String key = "dish_" + categoryId;
        // 先从redis中获取缓存数据 , 看是否有缓存数据
        List<DishVO> list = (List<DishVO>) redisTemplate.opsForValue().get(key);
        if(list!=null&& !list.isEmpty()){
            return list;
        }
        // 如果没有缓存数据, 查询数据库
        List<DishVO> dishVOList = dishMapper.getByCategoryId(categoryId);
        // 将查询到的数据缓存到redis中
        redisTemplate.opsForValue().set(key,dishVOList);
        return dishVOList;
    }
    @Transactional
    @Override
    public List<DishVO> getByCategoryIdForUser(Integer categoryId) {
        // 构造redis key 规则: dish_id
        String key = "dish_" + categoryId;
        // 先从redis中获取缓存数据 , 看是否有缓存数据
        List<DishVO> list = (List<DishVO>) redisTemplate.opsForValue().get(key);
        if(list!=null&& !list.isEmpty()){
            return list;
        }
        // 如果没有缓存数据, 查询数据库
        List<DishVO> dishVOList = dishMapper.getByCategoryIdForUser(categoryId);
        for (DishVO dishVO : dishVOList){
            dishVO.setFlavors(dishFlavorMapper.getByDishId(dishVO.getId()));
        }
        // 将查询到的数据缓存到redis中
        redisTemplate.opsForValue().set(key,dishVOList);
        return dishVOList;
    }
}
