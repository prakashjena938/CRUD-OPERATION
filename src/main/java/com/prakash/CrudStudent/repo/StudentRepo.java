package com.prakash.CrudStudent.repo;

import com.prakash.CrudStudent.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StudentRepo extends JpaRepository<Student,Integer> {

    public long countByDepartmentAndAddmissionyear(String department , int addmissionyear);


}
