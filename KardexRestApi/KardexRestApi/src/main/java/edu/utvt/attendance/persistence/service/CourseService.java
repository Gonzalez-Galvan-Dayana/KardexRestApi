package edu.utvt.attendance.persistence.service;

import java.util.List;
import java.util.Optional;

import edu.utvt.attendance.persistence.entities.Course;

public interface CourseService {
	
	public Course save(Course course);

	public Course update(Long id, Course course);

	public List<Course> findByCareerId(Long careerId);

	public Optional<Course> findById(Long id);

	public void deleteById(Long id);

}
