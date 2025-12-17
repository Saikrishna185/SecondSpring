package org.sk.app.secondspring;

import org.springframework.stereotype.Component;

@Component
public class Department {
    int deptId = 10;
    String deptName = "IT";
    String location = "2nd Floor";
    
    public Department() {
    }
    
    public Department(int deptId, String deptName, String location) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.location = location;
    }
    
    public int getDeptId() {
        return deptId;
    }
    
    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
    
    public String getDeptName() {
        return deptName;
    }
    
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    @Override
    public String toString() {
        return
                "deptId=" + deptId +
                ", deptName='" + deptName + '\'' +
                ", location='" + location;
    }
}
