package com.hospital.dao;

import java.util.List;

/**
 * 基础DAO接口
 * 定义通用的CRUD操作
 */
public interface BaseDAO<T> {
    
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
}