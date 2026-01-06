package com.hospital.entity;

import java.time.LocalDateTime;

/**
 * 科室实体类
 */
public class Department {
    private Integer id;
    private String name;
    private String description;
    private String headDoctor;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 构造方法
    public Department() {
    }

    public Department(String name, String description, String headDoctor, String phone) {
        this.name = name;
        this.description = description;
        this.headDoctor = headDoctor;
        this.phone = phone;
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getHeadDoctor() {
        return headDoctor;
    }

    public void setHeadDoctor(String headDoctor) {
        this.headDoctor = headDoctor;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return name;
    }
}