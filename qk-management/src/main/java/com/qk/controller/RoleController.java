package com.qk.controller;

import com.qk.common.Result;
import com.qk.common.PageResult;
import com.qk.entity.Role;
import com.qk.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 角色管理控制器
 */
@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 新增角色
     */
    @PostMapping
    public Result addRole(@RequestBody Role role) {
        roleService.addRole(role);
        return Result.success();
    }

    /**
     * 修改角色
     */
    @PutMapping
    public Result updateRole(@RequestBody Role role) {
        roleService.updateRole(role);
        return Result.success();
    }

    /**
     * 查询所有角色
     */
    @GetMapping("/list")
    public Result listAllRoles() {
        return Result.success(roleService.listAllRoles());
    }

    /**
     * 根据ID查询角色
     */
    @GetMapping("/{id}")
    public Result getRoleById(@PathVariable("id") Integer id) {
        Role role = roleService.getRoleById(id);
        return Result.success(role);
    }

    /**
     * 条件分页查询角色
     */
    @GetMapping
    public Result listRoles(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String label,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Role> pageResult = roleService.listRoles(name, label, page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/{id}")
    public Result deleteRole(@PathVariable("id") Integer id) {
        roleService.deleteRole(id);
        return Result.success();
    }
}
