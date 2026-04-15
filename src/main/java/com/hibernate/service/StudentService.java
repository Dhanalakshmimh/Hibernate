package com.hibernate.service;

import java.util.List;

import com.hibernate.dto.StudentDto;

public interface StudentService {
	
	public void createStudent(StudentDto dto);

	public List<StudentDto> getAllStudents();

	public StudentDto getStudentById(Integer id);
	
	public String deleteStudentById1(Integer id);
}
	
	
	

