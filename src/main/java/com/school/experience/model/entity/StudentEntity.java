package com.school.experience.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class StudentEntity {

    @Field("name")
    private String studentName;
    @Field("email")
    private String studentEmail;
    @Field("age")
    private Integer studentAge;
    @Field("_id")
    private String studentId;
    @Field("message")
    private String studentMessage;
    @Field("teachersId")
    private List<String> teacherIds;
}
