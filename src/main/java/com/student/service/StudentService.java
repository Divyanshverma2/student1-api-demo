package com.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.model.Student;
import com.student.repository.StudentRepository;

@Service
public class StudentService {

@Autowired
public StudentRepository studentRepository;
public Student saveData(Student st) {
    return studentRepository.save(st);
}

public Optional<Student> getDataById(Long id) {
    return studentRepository.findById(id);
}

public List<Student> getDataAll() {
    return studentRepository.findAll();
}

public String deleteData(Long id) {
	 studentRepository.deleteById(id);
	 return "Delete successfully ";
	
}


}