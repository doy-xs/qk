package com.qk.service;

import com.qk.entity.Dept;
import com.qk.common.PageResult;

import java.util.List;

public interface DeptService  {
    void addDept(Dept dept);
    
    /**
     * 条件分页查询部门
     *
     * @param name     部门名称
     * @param status   状态
     * @param page     页码
     * @param pageSize 每页记录数
     * @return 分页查询结果
     */
    PageResult<Dept> listDepts(String name, Integer status, Integer page, Integer pageSize);
    
    Dept getDeptById(Integer id);
    
    void updateDept(Dept dept);
    
    void deleteDept(Integer id);

    /**
     * 查询所有部门
     *
     * @return 部门列表
     */
    List<Dept> listAllDepts();
}