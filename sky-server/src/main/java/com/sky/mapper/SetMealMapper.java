package com.sky.mapper;

import com.sky.entity.Setmeal;
import com.sky.vo.DishItemVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetMealMapper {
    @Select("select count(*) from setmeal where category_id = #{id};")
    int count(Long id);
    @Select("select * from setmeal where category_id = #{categoryId}")
    List<Setmeal> getByCategoryId(Integer categoryId);
    @Select("select s.copies,d.* from setmeal_dish s left join dish d on s.dish_id = d.id where s.setmeal_id = #{id}")
    List<DishItemVO> getBySetMealIdForDish(Long id);
}
