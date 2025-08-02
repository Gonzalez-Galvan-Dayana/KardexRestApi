package edu.utvt.attendance.persistence.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.utvt.attendance.persistence.entities.Career;
import edu.utvt.attendance.persistence.repositories.CareerRepository;

@Service
@Transactional
public class CareerServiceImplementation implements CareerService {
	
	@Autowired
	private CareerRepository careerRepository;

	@Transactional(readOnly = false)
	@Override
	public Career save(Career career) {
		return this.careerRepository.save(career);
	}

	@Transactional(readOnly = false)
	@Override
	public Career update(Long id, Career career) {
		
		Optional<Career> optionalCareer = null;
		
		optionalCareer = this.careerRepository.findById(id);
		
		if (optionalCareer.isPresent()) {
			optionalCareer.get().setName(career.getName());
			optionalCareer.get().setDescription(career.getDescription());
			optionalCareer.get().setLength(career.getLength());
			
			this.careerRepository.save(optionalCareer.get());
		}
		
		return optionalCareer.orElseThrow();
	}

	@Override
	public List<Career> findAll() {
		return this.careerRepository.findAll();
	}

	@Override
	public Optional<Career> findById(Long id) {
		return this.careerRepository.findById(id);
	}

	@Override
	public void deleteById(Long id) {
		this.careerRepository.deleteById(id);
	}

}
