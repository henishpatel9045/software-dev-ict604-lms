package com.edutech.course.repo;

import com.edutech.course.model.Course;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CourseRepository {
    private final Map<String, Course> store = new ConcurrentHashMap<>();

    public Course save(Course course) {
        store.put(course.getId(), course);
        return course;
    }

    public Optional<Course> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }

    public void deleteById(String id) {
        store.remove(id);
    }

    public void clear() {
        store.clear();
    }
}
