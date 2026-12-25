package com.example.demo.modules.employee;

import com.example.demo.modules.department.Department;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "surname", nullable = false)
    private String surname;

    @Column(name = "lastname")
    private String lastname;

    @Column(name = "status", columnDefinition = "bit default 1")
    private boolean status;

    @Column(name = "date", updatable = false)
    private String date;

    @ManyToOne
    @JoinColumn(name = "id_department", nullable = false)
    private Department department;

    public Employee() {
    }

    public Employee(String name, String surname, String lastname, boolean status, String date) {
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.status = status;
        this.date = date;
    }

    public Employee(long id, String name, String surname, String lastname, boolean status, String date) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.status = status;
        this.date = date;
    }

    public Employee(String name, String surname, String lastname, boolean status, String date, Department department) {
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.status = status;
        this.date = date;
        this.department = department;
    }

    public Employee(long id, String name, String surname, String lastname, boolean status, String date, Department department) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.status = status;
        this.date = date;
        this.department = department;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
