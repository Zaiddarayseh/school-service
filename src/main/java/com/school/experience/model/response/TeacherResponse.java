package com.school.experience.model.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherResponse {

    private String teacherName;
    private String teacherId;
    private String teacherEmail;
    private Integer teacherAge;
    private String teacherMessage;
    private String teacherDepartment;
}
