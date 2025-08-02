package edu.utvt.attendance.persistence.service;

import java.util.List;
import java.util.Optional;

import edu.utvt.attendance.persistence.entities.Career;

public interface CareerService {

	public Career save(Career career);

	public Career update(Long id, Career career);

	public List<Career> findAll();

	public Optional<Career> findById(Long id);

	public void deleteById(Long id);

}
