package com.school.experience.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class TeacherEntity {

    private String teacherName;
    private String teacherId;
    private String teacherEmail;
    private Integer teacherAge;
    private String teacherMessage;
}
