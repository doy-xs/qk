package com.qk.mapper;

import com.qk.entity.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper {

    @Insert("INSERT INTO role(name, label, remark, create_time, update_time) VALUES(#{name}, #{label}, #{remark}, #{createTime}, #{updateTime})")
    void insert(Role role);

    List<Role> selectByCondition(String name, String label);

    List<Role> selectAll();

    @Select("SELECT id, name, label, remark, create_time, update_time FROM role WHERE id = #{id}")
    Role selectById(Integer id);

    @Update("UPDATE role SET name = #{name}, label = #{label}, remark = #{remark}, update_time = #{updateTime} WHERE id = #{id}")
    void updateById(Role role);

    @Delete("DELETE FROM role WHERE id = #{id}")
    void deleteById(Integer id);
}
