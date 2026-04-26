package az.musviq.exam_6.controller;

import az.musviq.exam_6.dto.request.CriteriaStudentRequest;
import az.musviq.exam_6.entity.StudentEntity;
import az.musviq.exam_6.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/criteria")
    public List<StudentEntity> getStudentsCriteria( CriteriaStudentRequest request) {
        return studentService.getStudentByAge(request);
    }

    @GetMapping
    public List<StudentEntity> getAllStudents(){
        return studentService.findAll();
    }
}
