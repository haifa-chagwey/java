package com.haifachagwey.school.client;

import com.haifachagwey.school.Student;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

// @FeignClient(name = "student-service", url = "${application.config.students-url}")
@FeignClient("students")
public interface StudentClient {

    @GetMapping("/api/v1/students/school/{school-id}")
    List<Student> findStudentsBySchool(@PathVariable("school-id") Integer schoolId);
}
