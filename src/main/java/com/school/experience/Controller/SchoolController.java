package com.school.experience.Controller;

import com.school.experience.Service.SchoolService;
import com.school.experience.model.entity.StudentEntity;
import com.school.experience.model.entity.TeacherEntity;
import com.school.experience.model.response.StudentWithTeachersResponse;
import com.school.experience.model.response.TeacherResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/school")
//@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @GetMapping("/student/{idd}")
    public StudentEntity getStudentById(@PathVariable("idd") String id) {
        return schoolService.getStudentById(id);
    }

    @GetMapping("/teacher/{idd}")
    public TeacherEntity getTeacherById(@PathVariable("idd") String id) {
        return schoolService.getTeacherById(id);
    }

    //@PostMapping("/teacher")
    //public TeacherResponse createTeacher(@RequestBody TeacherCreateRequest teacher) {return schoolService.createTeacher(teacher);}

    @GetMapping("studentWithTeacher/{id}")
    public StudentWithTeachersResponse getStudentWithTeachers(@PathVariable String id) {return schoolService.getStudentWithTeacherById(id);}

    @DeleteMapping("Teacher/{id}")
    public  void deleteTeacher(@PathVariable("id") String id) {

        schoolService.deleteTeacherId(id);
    }

    @GetMapping("/studentsWithTeacherId/{id}")
    public List<StudentEntity> StudentsWithTeacherId(@PathVariable("id") String id) {
        return schoolService.StudentsWithTeacherId(id);
    }

}
