package az.musviq.exam_6.spesification;

import az.musviq.exam_6.entity.StudentEntity;
import org.springframework.data.jpa.domain.Specification;

public class StudentCriteria {
    public static Specification<StudentEntity> ageGreaterThan(int age) {
        return (root, criteriaQuery, criteriaBuilder) ->
         criteriaBuilder.greaterThan(root.get("age"), age);
    }

    }

