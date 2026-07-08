package com.qk.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.entity.Dept;
import com.qk.common.PageResult;
import com.qk.mapper.DeptMapper;
import com.qk.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept) ;
    }
    
    @Override
    public PageResult<Dept> listDepts(String name, Integer status, Integer page, Integer pageSize) {
        // 使用PageHelper进行分页查询
        PageHelper.startPage(page, pageSize);
        PageInfo<Dept> pageInfo = new PageInfo<>(deptMapper.selectByCondition(name, status));
        
        // 构建分页结果
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }
    
    @Override
    public Dept getDeptById(Integer id) {
        return deptMapper.selectById(id);
    }
    
    /**
     * 修改部门
     *
     * @param dept 部门信息
     */
    @Override
    public void updateDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
    }
    /**
     * 删除部门
     *
     * @param id 部门ID
     */
    @Override
    public void deleteDept(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    public List<Dept> listAllDepts() {
        return deptMapper.selectAll();
    }
}