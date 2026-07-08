package com.qk.mapper;

import com.qk.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Insert("INSERT INTO dept(name, status, create_time, update_time) VALUES(#{name}, #{status}, #{createTime}, #{updateTime})")
    void insert(Dept dept);

    List<Dept> selectByCondition(String name, Integer status);

    List<Dept> selectAll();
    @Select("SELECT id, name, status, create_time , update_time FROM dept WHERE id = #{id}")
    Dept selectById(Integer id);
    @Update("UPDATE dept SET name = #{name}, status = #{status}, update_time = #{updateTime} WHERE id = #{id}")
    void updateById(Dept dept);
    
    @Delete("DELETE FROM dept WHERE id = #{id}")
    void deleteById(Integer id);
}
