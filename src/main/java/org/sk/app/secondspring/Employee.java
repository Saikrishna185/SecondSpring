package org.sk.app.secondspring;

import org.springframework.stereotype.Component;

@Component
public class Employee {
    int id = 101;
    String name = "Sai";
    Department department;
    
    public Employee(Department department) {
        this.department = department;
    }
    
    public Employee() {
    }
    
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public void setDepartment(Department department) {
        this.department = department;
    }
    
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department=> " + department +
                '}';
    }
}
