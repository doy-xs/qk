package com.qk.controller;


import com.qk.common.Result;
import com.qk.entity.Dept;
import com.qk.common.PageResult;
import com.qk.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 部门管理控制器
 */
@RestController
@RequestMapping("/depts")
public class DeptController {
    
    @Autowired
    private DeptService deptService;
    
    /**
     * 新增部门
     */
    @PostMapping
    public Result addDept(@RequestBody Dept dept) {
        deptService.addDept(dept);
        return Result.success();
    }
    
    /**
     * 修改部门
     *
     * @param dept 部门信息
     * @return 统一响应结果
     */
    @PutMapping
    public Result updateDept(@RequestBody Dept dept) {
        deptService.updateDept(dept);
        return Result.success();
    }
    
    /**
     * 根据ID查询部门
     *
     * @param id 部门ID
     * @return 查询结果
     */
    @GetMapping("/{id}")
    public Result getDeptById(@PathVariable("id") Integer id) {
   
        Dept dept = deptService.getDeptById(id);
        return Result.success(dept);
    }
    
    /**
     * 条件分页查询部门
     *
     * @param name     部门名称
     * @param status   状态
     * @param page     页码
     * @param pageSize 每页记录数
     * @return 分页查询结果
     */
    @GetMapping
    public Result listDepts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Dept> pageResult = deptService.listDepts(name, status, page, pageSize);
        return Result.success(pageResult);
    }
    
    /**
     * 删除部门
     *
     * @param id 部门ID
     * @return 统一响应结果
     */
    @DeleteMapping("/{id}")
    public Result deleteDept(@PathVariable("id") Integer id) {
        
        deptService.deleteDept(id);
        return Result.success();
    }
    
    /**
     * 查询所有部门
     *
     * @return 部门列表
     */
    @GetMapping("/list")
    public Result listAllDepts() {
        
        return Result.success(deptService.listAllDepts());
    }
}