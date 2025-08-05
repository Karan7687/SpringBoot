package com.example.StudentMgmt.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.StudentMgmt.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/get")
    public List<String> getStudentsName() {
        return service.getAllStudents();
    }

    @PostMapping("/post")
    public List<String> addStudents(@RequestBody String studentname) {
        return service.addStudent(studentname);
    }

    @PutMapping("/put/{rollId}")
    public String updateUser(@PathVariable int rollId, @RequestBody String student) {
        return service.updateStudent(rollId, student);
    }

    @DeleteMapping("/delete/{rollId}")
    public String deleteUser(@PathVariable int rollId) {
        return service.deleteStudent(rollId);
    }
}
