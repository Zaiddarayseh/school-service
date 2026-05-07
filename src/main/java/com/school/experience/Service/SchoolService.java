package com.school.experience.Service;

import com.school.experience.client.StudentClient;
import com.school.experience.client.TeacherClient;
import com.school.experience.model.entity.StudentEntity;
import com.school.experience.model.entity.TeacherEntity;
import com.school.experience.model.response.StudentWithTeachersResponse;
import com.school.experience.model.response.TeacherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SchoolService {

    private final TeacherClient teacherClient;
    private final StudentClient studentClient;

    public StudentEntity getStudentById(String id) {
        return studentClient.getStudentById(id);
    }

    public TeacherEntity getTeacherById(String id) {
        return teacherClient.getTeacherById(id);
    }

    //public TeacherResponse createTeacher(TeacherCreateRequest teacher) {return teacherClient.createTeacher(teacher);}


    public StudentWithTeachersResponse getStudentWithTeacherById(String id) {
        StudentEntity student = studentClient.getStudentById(id);

        List<TeacherEntity> teachers = new ArrayList<>();

        //TODO replace it with one call
        for (String teacherId : student.getTeacherIds()) {
            TeacherEntity teacher = teacherClient.getTeacherById(teacherId);
            teachers.add(teacher);
        }

        return StudentWithTeachersResponse.builder()
                .student(student)
                .teachers(teachers)
                .build();

    }

    public void deleteTeacherId(String id) {

        studentClient.removeTeacherId(id);
        teacherClient.deleteTeacherById(id);

    }

    public List<StudentEntity> StudentsWithTeacherId(String id) {

        return studentClient.StudentsWithTeacherId(id);
    }
}
