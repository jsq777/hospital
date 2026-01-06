package com.hospital.entity;

/**
 * 工作岗位实体类（对应E-R图中的岗位）
 */
public class Position {
    private Integer id;
    private String positionCode; // 岗位编号
    private String positionName; // 岗位名称（如主任医师、主治医师）
    private Integer departmentId; // 所属部门ID

    // Getter和Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getPositionCode() { return positionCode; }
    public void setPositionCode(String positionCode) { this.positionCode = positionCode; }
    public String getPositionName() { return positionName; }
    public void setPositionName(String positionName) { this.positionName = positionName; }
    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }
}