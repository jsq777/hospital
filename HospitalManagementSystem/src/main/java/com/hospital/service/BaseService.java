package com.hospital.service;

import java.util.List;

/**
 * 基础服务接口
 * 定义通用的业务逻辑操作
 */
public interface BaseService<T> {
    
    /**
     * 保存实体
     */
    boolean save(T entity);
    
    /**
     * 更新实体
     */
    boolean update(T entity);
    
    /**
     * 删除实体
     */
    boolean delete(Integer id);
    
    /**
     * 根据ID查询
     */
    T findById(Integer id);
    
    /**
     * 查询所有实体
     */
    List<T> findAll();
    
    /**
     * 查询总数
     */
    int count();
    
    /**
     * 验证实体数据的有效性
     */
    boolean validate(T entity);
}