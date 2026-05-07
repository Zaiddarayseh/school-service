package com.school.experience.client;

import com.school.experience.model.entity.TeacherEntity;
import com.school.experience.model.response.TeacherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "teacher-service", url = "${config.teacher-service.url}")
public interface TeacherClient {

    @GetMapping("/teacher/{idd}")
    TeacherEntity getTeacherById(@PathVariable("idd") String id);

    //TODO complete it
    //@PostMapping("teacher")
    //TeacherResponse createTeacher(@RequestBody TeacherCreateRequest teacher);

    @DeleteMapping("/teacher/{id}")
    void deleteTeacherById(@PathVariable("id") String id);


}
