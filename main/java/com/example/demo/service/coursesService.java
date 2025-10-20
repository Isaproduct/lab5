package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.repository.CoursesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class coursesService {

    private final CoursesRepository CoursesRepository;

    public List<Course> getAllCourse() {
        return CoursesRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return CoursesRepository.findById(id).orElse(null);
    }

    public Course saveCourse(Course course) {
        return CoursesRepository.save(course);
    }

    public void deleteCourse(Long id) {
        CoursesRepository.deleteById(id);
    }
}