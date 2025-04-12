package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

@Mapper
public interface UserMapper {
    @Select("select * from user where openid = #{openid}")
    User getByOpenId(String openid);

    /**
     * 插入用户并返回主键值(因为token需要id生成jwt令牌)
     * @param user
     */
    void insert(User user);
    @Select("select * from user where id = #{userId}")
    User getById(Long userId);
}
