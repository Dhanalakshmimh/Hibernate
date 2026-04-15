package com.hibernate.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.Exception.StudentException;
import com.hibernate.dto.StudentDto;
import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;

public class StudentServiceImpl implements StudentService {
	
	public static StudentServiceImpl studentServiceImpl = new StudentServiceImpl();

	private StudentServiceImpl() {

	}

	public static StudentServiceImpl getInstance() {
		return studentServiceImpl;
	}

	SessionFactory sessionFactory = HibernateUtil.getSession();

	@Override
	public void createStudent(StudentDto dto) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try {
			if (dto.getId() != null) {
				throw new StudentException("It is create mode");
			}
			Student student = new Student();
			student.setName(dto.getName());
			student.setEmail(dto.getEmail());
			student.setContactNo(dto.getContactNo());
			session.persist(student);
			transaction.commit();
			System.out.println("Student created sucessfully");
		} catch (StudentException e) {
			throw e;
		} finally {
			session.close();
		}
	}

	@Override
	public List<StudentDto> getAllStudents() {
		Session session = sessionFactory.openSession();
		try {
			List<Student> arrayList = session.createQuery("From Student", Student.class).list();
			return arrayList.stream().map(std -> {
				StudentDto dto = new StudentDto();
				dto.setId(std.getId());
				dto.setName(std.getName());
				dto.setEmail(std.getEmail());
				dto.setContactNo(std.getContactNo());
				return dto;
			}).toList();
		} finally {
			session.close();
		}
	}

	@Override
	public StudentDto getStudentById(Integer id) {
		Session session = sessionFactory.openSession();
		try {
			Student student = session.get(Student.class, id);
			if (student == null) {
				throw new StudentException("Student not found with id: " + id);
			}
			StudentDto dto = new StudentDto();
			dto.setId(student.getId());
			dto.setName(student.getName());
			dto.setEmail(student.getEmail());
			dto.setContactNo(student.getContactNo());
			return dto;
		} catch (StudentException e) {
			throw e;
		} finally {
			session.close();
		}
	}
	
	
	public StudentDto deleteStudentById(Integer id) {
		Session session = sessionFactory.openSession();
		try {
			Student student = session.get(Student.class, id);
			if (student == null) {
				throw new StudentException("Student not found with id: " + id);
			}
			StudentDto dto = new StudentDto();
			dto.setId(student.getId());
			dto.setName(student.getName());
			dto.setEmail(student.getEmail());
			dto.setContactNo(student.getContactNo());
			return dto;
		} catch (StudentException e) {
			throw e;
		} finally {
			session.close();

		}
	}
	
	
	@Override
	public String deleteStudentById1(Integer id) {
		
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try {
			Student student = session.get(Student.class, id);
			if (student == null) {
				throw new StudentException("Student not found with id: " + id);
			}
			session.remove(student);
			transaction.commit();
		} catch (StudentException e) {
			throw e;
		} finally {
			session.close();
		}
		return "Student deleted successfully";
		
	
	}

	
	
	}


	


