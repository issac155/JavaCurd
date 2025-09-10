package com.example.curd.Controller;

import com.example.curd.Model.StudentModel;
import com.example.curd.Service.StudentService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
     StudentService studentservice;

    @GetMapping("student")
    public List<StudentModel>getStudent(){
        return  studentservice.getStudent();
    }

    @GetMapping("student/{id}")
    public StudentModel getStudentById(@PathVariable("id") int rollNo){
        return studentservice.getStudentById(rollNo);
    }

    @PostMapping("addstudent")

    public String addStudent(@RequestBody StudentModel studentModel){
        studentservice.addStudent(studentModel);
        return "sucesss";
    }

    @PutMapping("updatestudent")
    public String updateStudent(@RequestBody StudentModel studentModel){
       return studentservice.updateStudent(studentModel);
    }




}
