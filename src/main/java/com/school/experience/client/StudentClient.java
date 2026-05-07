package com.school.experience.client;

import com.school.experience.model.entity.StudentEntity;
import com.school.experience.model.entity.TeacherEntity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@FeignClient(name = "student-service", url = "${config.student-service.url}")
public interface StudentClient {

    @GetMapping("/student/{idd}")
    StudentEntity getStudentById(@PathVariable("idd") String id);

    @PutMapping("/student/removeTeacherId/{id}")
    void removeTeacherId(@PathVariable("id") String id);

    @GetMapping("/student/studentsWithTeacherId/{id}")
    List<StudentEntity> StudentsWithTeacherId(@PathVariable("id") String id);
}
