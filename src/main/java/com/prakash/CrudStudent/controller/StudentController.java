package com.prakash.CrudStudent.controller;

import com.prakash.CrudStudent.dto.StudentRequest;
import com.prakash.CrudStudent.model.Student;
import com.prakash.CrudStudent.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {


    private StudentService service;
    public StudentController(StudentService service){
        this.service = service;
    }


    @GetMapping("/all")
    public List<Student> all(){
        return service.all();
    }

    @PostMapping("/insert")
    public Student insert(@RequestBody StudentRequest req){

        return service.save(req);
    }

    @GetMapping("/{id}")
    public Student single(@PathVariable int id){
        return service.single(id);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable int id){
        service.delete(id) ;
    }



}
