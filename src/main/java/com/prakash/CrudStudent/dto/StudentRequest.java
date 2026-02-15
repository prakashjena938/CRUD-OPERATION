package com.prakash.CrudStudent.dto;

import lombok.Data;

@Data
public class StudentRequest {

    private String name;
    private String department;
    private String section;
    private String bloodgroup;
    private String mobilenumber;
    private int addmissionyear;
    private int passoutyear;
}
