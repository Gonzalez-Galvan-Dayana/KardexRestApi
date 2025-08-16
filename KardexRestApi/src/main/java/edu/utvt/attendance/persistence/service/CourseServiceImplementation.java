package edu.utvt.attendance.persistence.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.utvt.attendance.persistence.entities.Course;
import edu.utvt.attendance.persistence.repositories.CourseRepository;

@Service
public class CourseServiceImplementation implements CourseService {
	
    @Autowired
	private CourseRepository courseRepository; 

	@Override
	public Course save(Course course) {
		return this.courseRepository.save(course);
	}

	@Override
	public Course update(Long id, Course course) {
		
		Optional<Course> optionalCourse = null;
		
		optionalCourse = this.courseRepository.findById(id);
		
		if (optionalCourse.isPresent()) {
			
			optionalCourse.get().setName(course.getName());
			optionalCourse.get().setFourMonthPeriod(course.getFourMonthPeriod());
			optionalCourse.get().setCareer(course.getCareer());
			this.courseRepository.save(optionalCourse.get());
		}

		return optionalCourse.orElseThrow();
	}

	@Override
	public List<Course> findByCareerId(Long careerId) {
		return this.courseRepository.findByCareerId(careerId);
	}

	@Override
	public Optional<Course> findById(Long id) {
		return this.courseRepository.findById(id);
	}

	@Override
	public void deleteById(Long id) {
		this.courseRepository.deleteById(id);
	}

}
