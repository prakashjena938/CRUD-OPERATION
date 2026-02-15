package com.prakash.CrudStudent.service;

import com.prakash.CrudStudent.dto.StudentRequest;
import com.prakash.CrudStudent.model.Student;
import com.prakash.CrudStudent.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    @Autowired
    private StudentRepo repo;


    public List<Student> all() {
        return repo.findAll();
    }



    public Student save(StudentRequest req) {

        Student student = new Student();
        student.setName(req.getName());
        student.setDepartment(req.getDepartment());
        student.setSection(req.getSection());
        student.setBloodgroup(req.getBloodgroup());
        student.setMobilenumber(req.getMobilenumber().trim());
        student.setAddmissionyear(req.getAddmissionyear());
        student.setPassoutyear(req.getPassoutyear());

        String dep = "";
        String ad = String.format("%02d", req.getAddmissionyear() % 100);

        if (req.getDepartment().equalsIgnoreCase("COMPUTER SCIENCE")) dep="CS";
        else if (req.getDepartment().equalsIgnoreCase("MECHANICAL")) dep="ME";
        else if (req.getDepartment().equalsIgnoreCase("ELECTRICAL")) dep="EE";
        else if (req.getDepartment().equalsIgnoreCase("ELECTRONICS")) dep="EC";
        else if (req.getDepartment().equalsIgnoreCase("CIVIL")) dep="CL";

        long count = repo.countByDepartmentAndAddmissionyear(
                req.getDepartment(),
                req.getAddmissionyear()
        ) + 1;

        String roll = ad + dep + String.format("%02d", count);
        student.setRoll(roll);

        try {
            return repo.save(student);
        } catch (Exception e) {
            throw new RuntimeException("Duplicate entry not allowed");
        }

    }



    public Student single(int id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
