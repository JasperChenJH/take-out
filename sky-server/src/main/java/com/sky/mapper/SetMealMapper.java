package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SetMealMapper {
    @Select("select count(*) from setmeal where category_id = #{id};")
    int count(Long id);
    @Select("select * from setmeal where category_id = #{categoryId} and status = 1")
    List<Setmeal> getByCategoryId(Integer categoryId);
    @Select("select s.copies,d.* from setmeal_dish s left join dish d on s.dish_id = d.id where s.setmeal_id = #{id}")
    List<DishItemVO> getBySetMealIdForDish(Long id);

    Page<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);
    @Select("select * from setmeal where id = #{id}")
    Setmeal getById(Long id);
    @Select("select * from setmeal_dish where setmeal_id = #{setMealId}")
    List<SetmealDish> getBySetMealIdForSetmealDishes(Long setMealId);

    void update(Setmeal setmeal);
    @Delete("delete from setmeal_dish  where setmeal_id = #{setMealId}")
    void deleteSetmealDishesBySetMealId(Long setMealId);
    @Options(useGeneratedKeys = true, keyProperty = "id")  // 自动回填生成的 ID 到 setmeal.id
    @Insert("insert into setmeal (category_id, name, price, description, image, create_time, update_time, create_user, update_user)" +
            " VALUES(#{categoryId},#{name},#{price},#{description},#{image},#{createTime},#{updateTime},#{createUser},#{updateUser})")
    void insert(Setmeal setmeal);

    void deleteBeach(List<Long> ids);
}
