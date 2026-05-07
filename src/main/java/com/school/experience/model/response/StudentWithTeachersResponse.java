package com.school.experience.model.response;

import com.school.experience.model.entity.StudentEntity;
import com.school.experience.model.entity.TeacherEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class StudentWithTeachersResponse {

    private StudentEntity student;
    private List<TeacherEntity> teachers;
}
