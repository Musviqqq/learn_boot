package az.musviq.exam_6.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "student")
@Getter
@Setter

@NamedQuery(
        name="StudentEntity.findbyName",
        query = "select s from StudentEntity s where s.name= : name"
)
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int age;

    @ManyToMany
    @JoinTable(
            name="student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name ="course_id"))
    private List<CourseEntity> courses;
}
