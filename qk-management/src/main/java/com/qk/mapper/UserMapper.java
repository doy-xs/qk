package com.qk.mapper;

import com.qk.dto.UserDto;
import com.qk.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 用户数据访问接口
 */
@Mapper
public interface UserMapper {

    /**
     * 动态条件分页查询用户列表
     */
    List<User> getUsers(UserDto userDto);

    @Insert("INSERT INTO user(username, password, name, phone, email, gender, status, dept_id, role_id, image, remark, create_time, update_time) " +
            "VALUES(#{username}, #{password}, #{name}, #{phone}, #{email}, #{gender}, #{status}, #{deptId}, #{roleId}, #{image}, #{remark}, #{createTime}, #{updateTime})")
    void insert(User user);

    @Update("UPDATE user SET username = #{username}, password = #{password}, name = #{name}, phone = #{phone}, email = #{email}, " +
            "gender = #{gender}, status = #{status}, dept_id = #{deptId}, role_id = #{roleId}, " +
            "image = #{image}, remark = #{remark}, update_time = #{updateTime} WHERE id = #{id}")
    void updateById(User user);

    @Select("SELECT id, username, password, name, phone, email, gender, status, dept_id, role_id, image, remark, create_time, update_time " +
            "FROM user WHERE id = #{id}")
    User selectById(Integer id);

    List<User> selectAll();

    List<User> selectByRoleLabel(String roleLabel);

    List<User> selectByDeptId(Integer deptId);

    void deleteByIds(@Param("ids") List<Integer> ids);
}