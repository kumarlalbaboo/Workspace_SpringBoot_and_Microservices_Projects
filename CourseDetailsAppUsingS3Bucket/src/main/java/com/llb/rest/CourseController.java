package com.llb.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.llb.entity.Course;
import com.llb.repo.CourseRepository;
import com.llb.service.CourseS3Service;

@RestController
public class CourseController {

	@Autowired
	private CourseS3Service courseS3Service;

	@Autowired
	private CourseRepository courseRepository;

	@PostMapping("/addCourseDetails")
	public Course createCourse(@RequestParam String name, @RequestParam String duration, @RequestParam Double price,
			@RequestParam MultipartFile image) throws Exception {
		
		String imageUrl = courseS3Service.uploadFile(image);

		Course course = new Course();
		course.setCourseName(name);
		course.setCourseDuration(duration);
		course.setCoursePrice(price);
		course.setCourseImageUrl(imageUrl);

		return courseRepository.save(course);
	}

}
