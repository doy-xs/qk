package com.qk.service;

import com.qk.common.PageResult;
import com.qk.entity.Role;

import java.util.List;

public interface RoleService {

    void addRole(Role role);

    PageResult<Role> listRoles(String name, String label, Integer page, Integer pageSize);

    Role getRoleById(Integer id);

    void updateRole(Role role);

    void deleteRole(Integer id);

    List<Role> listAllRoles();
}
