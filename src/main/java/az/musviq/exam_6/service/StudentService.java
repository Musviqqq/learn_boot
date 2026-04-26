package az.musviq.exam_6.service;

import az.musviq.exam_6.dto.request.CriteriaStudentRequest;
import az.musviq.exam_6.entity.StudentEntity;
import az.musviq.exam_6.repository.StudentRepository;
import az.musviq.exam_6.spesification.StudentCriteria;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public List<StudentEntity> getStudentByAge(CriteriaStudentRequest request) {
        var specs= Specification.allOf(
                StudentCriteria.ageGreaterThan(request.getStudentAge())
        );
        return studentRepository.findAll((Sort) specs);
    }

    public List<StudentEntity> findAll(){
        return studentRepository.findAll();
    }
}
