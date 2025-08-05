package com.example.StudentMgmt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    List<String> arr = new ArrayList<>();

    public List<String> getAllStudents() {
        return arr;
    }

    public List<String> addStudent(String studentname) {
        arr.add(studentname);
        return arr;
    }

    public String updateStudent(int rollId, String student) {
        if (rollId < 0 || rollId >= arr.size()) {
            return "Invalid roll ID";
        }
        arr.set(rollId, student);
        return "Student updated successfully";
    }

    public String deleteStudent(int rollId) {
        if (rollId < 0 || rollId >= arr.size()) {
            return "Invalid roll ID";
        }
        arr.remove(rollId);
        return "Student deleted successfully";
    }
}
