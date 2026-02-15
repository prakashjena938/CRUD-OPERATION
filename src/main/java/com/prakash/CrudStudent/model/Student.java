package com.prakash.CrudStudent.model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "crud", uniqueConstraints = {@UniqueConstraint(columnNames = {"roll"}), @UniqueConstraint(columnNames = {"mobilenumber"})}
)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true)
    private String roll;

    private String name;
    private String department;
    private String section;
    private String bloodgroup;

    @Column(unique = true)
    private String mobilenumber;

    private int addmissionyear;
    private int passoutyear;
}
