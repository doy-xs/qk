package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.UserDto;
import com.qk.entity.User;
import com.qk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 */
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 条件分页查询用户列表
     */
    @GetMapping
    public Result getUsers(UserDto userDto) {
        PageResult<User> userPage = userService.getUsers(userDto);
        return Result.success(userPage);
    }

    /**
     * 新增用户
     */
    @PostMapping
    public Result addUser(@RequestBody User user) {
        userService.addUser(user);
        return Result.success();
    }

    /**
     * 修改用户
     */
    @PutMapping
    public Result updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return Result.success();
    }

    /**
     * 查询全部用户
     */
    @GetMapping("/list")
    public Result listAllUsers() {
        return Result.success(userService.listAllUsers());
    }

    /**
     * 根据角色标识查询用户
     */
    @GetMapping("/role/{roleLabel}")
    public Result listUsersByRoleLabel(@PathVariable("roleLabel") String roleLabel) {
        return Result.success(userService.listUsersByRoleLabel(roleLabel));
    }

    /**
     * 根据部门ID查询用户
     */
    @GetMapping("/dept/{deptId}")
    public Result listUsersByDeptId(@PathVariable("deptId") Integer deptId) {
        return Result.success(userService.listUsersByDeptId(deptId));
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public Result getUserById(@PathVariable("id") Integer id) {
        return Result.success(userService.getUserById(id));
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/{ids}")
    public Result deleteUsers(@PathVariable("ids") List<Integer> ids) {
        userService.deleteUsers(ids);
        return Result.success();
    }
}
