package com.qk.service;

import com.qk.common.PageResult;
import com.qk.dto.UserDto;
import com.qk.entity.User;

import java.util.List;

/**
 * 用户管理Service接口
 */
public interface UserService {

    /**
     * 条件分页查询用户列表
     */
    PageResult<User> getUsers(UserDto userDto);

    /**
     * 新增用户
     */
    void addUser(User user);

    /**
     * 修改用户
     */
    void updateUser(User user);

    /**
     * 根据ID查询用户
     */
    User getUserById(Integer id);

    /**
     * 查询全部用户
     */
    List<User> listAllUsers();

    /**
     * 根据角色标识查询用户
     */
    List<User> listUsersByRoleLabel(String roleLabel);

    /**
     * 根据部门ID查询用户
     */
    List<User> listUsersByDeptId(Integer deptId);

    /**
     * 批量删除用户
     */
    void deleteUsers(List<Integer> ids);
}
