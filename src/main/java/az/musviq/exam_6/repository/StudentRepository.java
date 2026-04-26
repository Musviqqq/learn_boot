package az.musviq.exam_6.repository;

import az.musviq.exam_6.entity.StudentEntity;
import liquibase.license.LicenseService;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    @Query(name="StudentEntity.findbyName")
    List<StudentEntity> findbyName(@Param("name") String name);



    @EntityGraph(attributePaths = "courses")
    List<StudentEntity> findAll();
}
