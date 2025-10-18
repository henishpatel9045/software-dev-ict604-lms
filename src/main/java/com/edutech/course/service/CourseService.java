package com.edutech.course.service;

import com.edutech.course.model.Course;
import com.edutech.course.repo.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public Course create(Course c) {
        return repo.save(c);
    }

    public Optional<Course> getById(String id) {
        return repo.findById(id);
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Optional<Course> update(String id, Course updated) {
        return repo.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setDescription(updated.getDescription());
            existing.setInstructorId(updated.getInstructorId());
            existing.setDurationWeeks(updated.getDurationWeeks());
            return repo.save(existing);
        });
    }

    public boolean delete(String id) {
        Optional<Course> found = repo.findById(id);
        if (found.isPresent()) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
