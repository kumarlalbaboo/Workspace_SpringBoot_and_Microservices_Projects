package com.llb.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.llb.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
